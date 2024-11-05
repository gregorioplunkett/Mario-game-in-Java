package Logica;

import javax.swing.JOptionPane;
import Datos.Ranking.JugadorRanking;
import Fabricas .*;
import Vista.ControladorDeVistas;
import Vista.Sonido;


public class Juego {
	private Mapa miMapa; 
	private ControladorDeVistas controladorDeVistas;
	private static Juego instanciaJuego;
	private Thread hiloEnemigo;
	private Thread hiloJugador;
	private boolean juegoCorriendo;
	private GeneradorDeMapa generadorMapaAsociado;
    private TimerDePantallaDeJuego timer;
    private Thread hiloTimer;
    private String nombreJugador;
    private String[] nivelesDelJuego;
	private int nivelActual; 
	private FabricaDeSprite miFabricaSprite;
	private Sonido reproductor;

	private Juego() { 
		inicializarControladorDeVistas();
		inicializarNivelesDelJuego();
		nombreJugador = solicitarNombreJugador();
		reproductor = new Sonido(); 
	}
	
	private String solicitarNombreJugador() {
	    String nombreDeJugador = JOptionPane.showInputDialog(null, "Ingresa tu nombre:");
	    if (nombreDeJugador == null || nombreDeJugador.trim().isEmpty()) {
	        nombreDeJugador = "Jugador"; 
	    }
	    return nombreDeJugador;
	}
	 
	private void inicializarControladorDeVistas() {
		controladorDeVistas = new ControladorDeVistas(this);
	} 
	
	public void inicializarModoOriginal() {
	    inicializarModo(new FabricaOriginal(), "src/NivelesDelJuego/nivel1.txt", "cancionOriginal");
	}

	public void inicializarModoCastelvania() {
	    inicializarModo(new FabricaSecundaria(), "src/NivelesDelJuego/nivel1.txt", "cancionCastelvania");
	}

	private void inicializarModo(FabricaDeSprite fabricaDeSpriteRecibida, String rutaDeNivel, String tipoCancion) {
		inicializarFabricaSprite(fabricaDeSpriteRecibida);
		inicializarMapa();
	    configurarGeneradorMapa(rutaDeNivel);
	    configurarPersonaje();
	    iniciarMusica(tipoCancion);
	    juegoCorriendo = true;
	    iniciarJuego();
	}

	private void inicializarMapa() {
	    miMapa = new Mapa();
	    controladorDeVistas.setMapa(miMapa);
	    miMapa.setControladorDeVistas(controladorDeVistas);
	    controladorDeVistas.getPantallaDeJuego().inicializarFondo();
	}

	private void inicializarFabricaSprite(FabricaDeSprite fabrica) {
	    miFabricaSprite = fabrica;
	}

	private void configurarGeneradorMapa(String rutaDeNivel) {
	    FabricaDeEntidad miFabricaEntidad = new FabricaDeEntidad(miFabricaSprite);
	    FabricaDePlataforma miFabricaPlataforma = new FabricaDePlataforma(miFabricaSprite);
	    FabricaDePowerUp miFabricaPowerUp = new FabricaDePowerUp(miFabricaSprite);
	    generadorMapaAsociado = new GeneradorDeMapa(miFabricaEntidad, miFabricaPlataforma, miFabricaPowerUp);
	    generadorMapaAsociado.generadorMapa(rutaDeNivel, miMapa);
	}

	private void configurarPersonaje() {
	    miMapa.getPersonajeJugable().setJuego(this);
	}

	private void iniciarMusica(String tipoCancion) {
	    if ("cancionOriginal".equals(tipoCancion)) {
	        reproductor.IniciarReproducirCancionDelJuegoOriginal();
	    } else if ("cancionCastelvania".equals(tipoCancion)) {
	        reproductor.ReproducirCancionDelJuegoCastelvania();
	    }
	}
	
	private void inicializarNivelesDelJuego() {
		nivelActual = 0;
		nivelesDelJuego = new String[3];
		nivelesDelJuego[0] = "src/NivelesDelJuego/nivel1.txt";
		nivelesDelJuego[1] = "src/NivelesDelJuego/nivel2.txt";
		nivelesDelJuego[2] = "src/NivelesDelJuego/nivel3.txt";
	}
	
	public String obtenerRutaNivelActual() {
		return nivelesDelJuego[nivelActual];
	}

	public void avanzarAlSiguienteNivel() {
		String rutaSiguienteNivel = obtenerRutaSiguienteNivel();	
		if (rutaSiguienteNivel != "JuegoFinalizado") {
			cargarNivel(rutaSiguienteNivel);
		} else {
			reproductor.detenerMusicaDelJuego();
			reiniciarJuego();
		}
	}
	
	
	private String obtenerRutaSiguienteNivel() {
		nivelActual++;
		String nivelACargar = "JuegoFinalizado";
		if (nivelActual < 3) {			
			nivelACargar =  nivelesDelJuego[nivelActual];
		}		
		return nivelACargar;
	}
		
	private void reiniciarJuego() {
		miMapa.resetearContenidoDelMapa();
		actualizarRanking();
		controladorDeVistas.setPantallaDeJuego();
        controladorDeVistas.mostrarPantallaDeInicio();
        juegoCorriendo = false;
        nivelActual = 0;
	}
	 
	private void actualizarRanking() {
		controladorDeVistas.getRanking().agregarJugador(new JugadorRanking(nombreJugador, miMapa.getPersonajeJugable().getPuntosDelPersonajeJugable()));	
	}
	
	public boolean getJuegoCorriendo() {
		return juegoCorriendo;
	}
	
	public int getNivelActual() {
		return nivelActual;
	}
		
	public void gameOver() {		
		setearPantallasDelJuego();
        juegoCorriendo = false;
        nivelActual = 0;
        setearSonidos();
	}
	
	public void reiniciarNivel() {
		controladorDeVistas.resetearCamaraYScrollbar();
		cargarNivel(obtenerRutaNivelActual());
	}
	
	private void setearPantallasDelJuego() {
		miMapa.resetearContenidoDelMapa();
		controladorDeVistas.getRanking().agregarJugador(new JugadorRanking(nombreJugador,miMapa.getPersonajeJugable().getPuntosDelPersonajeJugable()));
		controladorDeVistas.setPantallaDeJuego();
        controladorDeVistas.mostrarPantallaGameOver();
	}
	
	private void setearSonidos() {
		getReproductorSonido().detenerMusicaDelJuego(); 
        getReproductorSonido().SonidoDeGameOver();
	}

	
	public void cargarNivel(String ruta) {
        miMapa.resetearContenidoDelMapa();
        generadorMapaAsociado.generadorMapa(ruta,miMapa);
        controladorDeVistas.resetearCamaraYScrollbar();
        controladorDeVistas.getPantallaDeJuego().actualizarNivel(nivelActual);
        timer.setSegundos(350);
    }
	
	public static Juego getInstancia() { 
		if (instanciaJuego == null) {
			instanciaJuego = new Juego();
        }
        return instanciaJuego;
	}
		
	private void iniciarJuego() {
		inicializarTemporizador();
		inicializarHilosDelJuego();
	}
	
	private void inicializarTemporizador() {
        timer = new TimerDePantallaDeJuego(350);	
        timer.setListener(controladorDeVistas.getPantallaDeJuego());  
        hiloTimer = new Thread(timer);
        hiloTimer.start();
	}
	
	private void inicializarHilosDelJuego() {
		hiloJugador = new Thread(new MoverJugador(controladorDeVistas.getPantallaDeJuego(), miMapa));
		hiloEnemigo = new Thread(new MoverEnemigo(controladorDeVistas.getPantallaDeJuego(), miMapa));
		hiloJugador.start();
		hiloEnemigo.start(); 
	}
	
	public Mapa getMapaDelJuego() {
		return miMapa;
	}

	public void setFabricaSprite(FabricaDeSprite fabricaSpriteObtenida) {
		miFabricaSprite = fabricaSpriteObtenida;
	}
	
	public FabricaDeSprite getFabricaSprite() {
		return miFabricaSprite;
	}
	
	public Sonido getReproductorSonido(){
		return reproductor;
	}
}

