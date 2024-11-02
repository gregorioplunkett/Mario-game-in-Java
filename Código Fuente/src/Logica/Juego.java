package Logica;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable;
import Datos.Ranking;
import Datos.Ranking.JugadorRanking;
import Fabricas.FabricaDeEntidad;
import Fabricas.FabricaDePlataforma;
import Fabricas.FabricaDePowerUp;
import Fabricas.FabricaDeSprite;
import Fabricas.FabricaOriginal;
import Fabricas.FabricaSecundaria;
import Vista.ControladorDeVistas;


public class Juego {
	private Mapa miMapa; 
	private  ControladorDeVistas ControladorDeVistas;
	private static Juego InstanciaJuego;
	private Ranking MiRanking;
	private Thread hiloEnemigo;
	private Thread hiloJugador;
	private boolean JuegoCorriendo;
	private boolean JuegoEnPausa;
	private GeneradorDeMapa GeneradorMapaAsociado;
	private int tiempoRestante;
    private Timer timer;
    private Thread hiloTimer;
    private String nombreJugador;
    private String[] nivelesDelJuego;
	private int nivelActual; 
	private FabricaDeSprite miFabricaSprite;

	private Juego() { 
		inicializarControladorDeVistas();
		inicializarNivelesDelJuego();
//		nombreJugador = solicitarNombreJugador();
	}
	
//	private String solicitarNombreJugador() {
//        return JOptionPane.showInputDialog(null, "Ingresa tu nombre:");
//    }
	
	private void inicializarControladorDeVistas() {
		ControladorDeVistas = new ControladorDeVistas(this);
	} 
	
	public void inicializarModo1() {
		miMapa = new Mapa();
		miFabricaSprite = new FabricaOriginal();
		ControladorDeVistas.getPantallaDeJuego().inicializarFondo();
		miFabricaSprite = new FabricaOriginal();
		FabricaDeEntidad miFabricaEntidad = new FabricaDeEntidad(miFabricaSprite);
		FabricaDePlataforma miFabricaPlataforma = new FabricaDePlataforma(miFabricaSprite); 
		FabricaDePowerUp miFabricaPowerUp = new FabricaDePowerUp(miFabricaSprite);
		GeneradorMapaAsociado = new GeneradorDeMapa(miFabricaEntidad , miFabricaPlataforma , miFabricaPowerUp);
		ControladorDeVistas.setMapa(miMapa);
		miMapa.setControladorDeVistas(ControladorDeVistas);
		GeneradorMapaAsociado.generadorMapa("src/NivelesDelJuego/nivel1.txt",miMapa); 
		miMapa.getPersonajeJugable().setJuego(this); 
		JuegoCorriendo = true;
		IniciarJuego();
		miMapa.getControladorDeVistas().getPantallaDeJuego().getReproductorSonido().IniciarReproducirCancionDelJuegoOriginal();
	}
	
	
	public void inicializarModo2() {
		miMapa = new Mapa();
		miFabricaSprite = new FabricaSecundaria();
		ControladorDeVistas.getPantallaDeJuego().inicializarFondo();
		FabricaDeEntidad miFabricaEntidad = new FabricaDeEntidad(miFabricaSprite);
		FabricaDePlataforma miFabricaPlataforma = new FabricaDePlataforma(miFabricaSprite); 
		FabricaDePowerUp miFabricaPowerUp = new FabricaDePowerUp(miFabricaSprite);
		GeneradorMapaAsociado = new GeneradorDeMapa(miFabricaEntidad , miFabricaPlataforma , miFabricaPowerUp);
		ControladorDeVistas.setMapa(miMapa);
		miMapa.setControladorDeVistas(ControladorDeVistas);
		GeneradorMapaAsociado.generadorMapa("src/NivelesDelJuego/nivel1.txt",miMapa); 
		miMapa.getPersonajeJugable().setJuego(this); 
		JuegoCorriendo = true;
		IniciarJuego();
		miMapa.getControladorDeVistas().getPantallaDeJuego().getReproductorSonido().ReproducirCancionDelJuegoCastelvania();

	}
	
	private void inicializarNivelesDelJuego() {
		nivelActual = 0;
		nivelesDelJuego = new String[3];
		nivelesDelJuego[0] = "src/NivelesDelJuego/nivel1.txt";
		nivelesDelJuego[1] = "src/NivelesDelJuego/nivel2.txt";
		nivelesDelJuego[2] = "src/NivelesDelJuego/nivel3.txt";
	}

	public void avanzarAlSiguienteNivel() {
		String rutaSiguienteNivel = obtenerRutaSiguienteNivel();
		 
		if (rutaSiguienteNivel != "JuegoFinalizado") {
			cargarNivel(rutaSiguienteNivel);
		} else {
			reiniciarJuego();
		}
	}
	
	public boolean getJuegoCorriendo() {
		return JuegoCorriendo;
	}
	
	private void reiniciarJuego() {
		miMapa.resetear();
		ControladorDeVistas.getRanking().agregarJugador(new JugadorRanking(nombreJugador,miMapa.getPersonajeJugable().getPuntosDelPersonajeJugable()));
        ControladorDeVistas.setPantallaDeJuego();
        ControladorDeVistas.mostrarPantallaDeInicio();
        JuegoCorriendo = false;
        nivelActual = 0;
                	
//		if(this.ControladorDeVistas.getPantallaDeJuego().getFondo()==null)
//			System.out.println("es nulo");
//		else {
//			System.out.println("no es nulo");
//		}
//		ControladorDeVistas.getRanking().agregarJugador(new JugadorRanking(nombreJugador,miMapa.getPersonajeJugable().getPuntosDelPersonajeJugable()));
//		//aca esta el error
//        ControladorDeVistas.setPantallaDeJuego();
//        //ControladorDeVistas.getPantallaDeJuego().inicializarFondo();
//        //
//        ControladorDeVistas.mostrarPantallaDeInicio();
//        if(this.ControladorDeVistas.getPantallaDeJuego().getFondo()==null)
//			System.out.println("es nulo 3");
//		else {
//			System.out.println("no es nulo 3");
//		}
//        miMapa.resetear();
//        JuegoCorriendo = false;
//        nivelActual = 0;
	
	}
	 
	public int getNivelActual() {
		return nivelActual;
	}
	
	private String obtenerRutaSiguienteNivel() {
		nivelActual++;
		String nivelACargar = "JuegoFinalizado";
		if (nivelActual < 3) {
			
			nivelACargar =  nivelesDelJuego[nivelActual];
			System.out.println(nivelACargar);
		}
		
		return nivelACargar;
	}
	
	public void gameOver() {		
		setearPantallasDelJuego();
        JuegoCorriendo = false;
        nivelActual = 0;
        setearSonidos();
	}
	
	private void setearPantallasDelJuego() {
		miMapa.resetear();
		ControladorDeVistas.getRanking().agregarJugador(new JugadorRanking(nombreJugador,miMapa.getPersonajeJugable().getPuntosDelPersonajeJugable()));
		ControladorDeVistas.setPantallaDeJuego();
        ControladorDeVistas.mostrarPantallaGameOver();
	}
	
	private void setearSonidos() {
		miMapa.getControladorDeVistas().getPantallaDeJuego().getReproductorSonido().detenerMusicaDelJuego(); 
        miMapa.getControladorDeVistas().getPantallaDeJuego().getReproductorSonido().SonidoDeGameOver();
	}
	
	public void cargarNivel(String ruta) {
		miMapa.resetear();
		GeneradorMapaAsociado.generadorMapa(ruta,miMapa);
//		ControladorDeVistas.setMapa(miMapa);
//		miMapa.setControladorDeVistas(ControladorDeVistas);
	}
	
	public static Juego getInstancia() { 
		if (InstanciaJuego == null) {
			InstanciaJuego = new Juego();
        }
        return InstanciaJuego;
	}
	
	
	public void IniciarJuego() {
		inicializarTemporizador();
		inicializarHilosDelJuego();
	}
	
	private void inicializarTemporizador() {
        timer = new Timer(350);	
        timer.setListener(ControladorDeVistas.getPantallaDeJuego());  
        hiloTimer = new Thread(timer);
        hiloTimer.start();
	}
	
	private void inicializarHilosDelJuego() {
		hiloJugador = new Thread(new Mover_Jugador(ControladorDeVistas.getPantallaDeJuego(),miMapa));
		hiloEnemigo = new Thread(new Mover_Enemigo(ControladorDeVistas.getPantallaDeJuego(), miMapa));
		hiloJugador.start();
		hiloEnemigo.start(); 
	}

//	public void TerminarJuego() {
//		nivelActual = 0;
//		JuegoCorriendo = false;
//	}
	
	public void PausarJuego() {
		JuegoEnPausa = !JuegoEnPausa; 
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
}

