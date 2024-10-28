package Logica;

import java.util.Arrays;
import java.util.List;

import javax.swing.JFrame;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable;
import Datos.Ranking;
import Fabricas.FabricaDeEntidad;
import Fabricas.FabricaDePlataforma;
import Fabricas.FabricaDePowerUp;
import Fabricas.FabricaDeSprite;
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
    
    private List<String> niveles = Arrays.asList(
		    "src/NivelesDelJuego/nivel1.txt",
		    "src/NivelesDelJuego/nivel2.txt",
		    "src/NivelesDelJuego/nivel3.txt"
		);
		private int nivelActual = 1; //arranca en el nivel 1

	private Juego() {
		MiRanking = new Ranking("src/Datos/archivoRanking.txt");
		ControladorDeVistas = new ControladorDeVistas(MiRanking);
		miMapa = new Mapa();
		FabricaDeSprite miFabricaSprite = new FabricaDeSprite("ruta");
		FabricaDeEntidad miFabricaEntidad = new FabricaDeEntidad(miFabricaSprite, ControladorDeVistas,miMapa);
		FabricaDePlataforma miFabricaPlataforma = new FabricaDePlataforma(miFabricaSprite, ControladorDeVistas,miMapa); 
		FabricaDePowerUp miFabricaPowerUp = new FabricaDePowerUp(miFabricaSprite, ControladorDeVistas,miMapa);
		GeneradorMapaAsociado = new GeneradorDeMapa(miFabricaEntidad , miFabricaPlataforma , miFabricaPowerUp);
	//	GeneradorMapaAsociado.generadorMapa("src/NivelesDelJuego/nivel3.txt",miMapa); 
		cargarNivel("src/NivelesDelJuego/nivel1.txt");
		ControladorDeVistas.setMapa(miMapa);
		miMapa.setControladorDeVistas(ControladorDeVistas);
		miMapa.getPersonajeJugable().getControladorDeMovimientoPersonaje().setControladorDeColisiones(new ControladorDeColisionesParaPersonajeJugable(miMapa));

	}
	
	public void avanzarAlSiguienteNivel() {
	    String rutaSiguienteNivel = obtenerRutaSiguienteNivel();
	    if (rutaSiguienteNivel != null) {
	        cargarNivel(rutaSiguienteNivel);
	    } else {
	        System.out.println("GG ganaste");
	    }
	}
	
	private String obtenerRutaSiguienteNivel() {
		nivelActual++;
		if (nivelActual < niveles.size()) {
		        return niveles.get(nivelActual);
		}
		    return null;
	}
	
	public void cargarNivel(String ruta) {
		miMapa.resetear();
		GeneradorMapaAsociado.generadorMapa(ruta,miMapa);
		ControladorDeVistas.setMapa(miMapa);
		miMapa.setControladorDeVistas(ControladorDeVistas);
	}
	
	public static Juego getInstancia() {
		if (InstanciaJuego == null) {
			InstanciaJuego = new Juego();
        }
        return InstanciaJuego;
	}
	
	public void IniciarJuego() {
		JuegoCorriendo = true;
		
		// Iniciar el temporizador
        timer = new Timer(350);	
        timer.setListener(ControladorDeVistas.getPantallaDeJuego());  // Asigna el listener a PantallaDeJuego
        hiloTimer = new Thread(timer);
        hiloTimer.start();

		
		hiloJugador = new Thread(new Mover_Jugador(ControladorDeVistas.getPantallaDeJuego(),miMapa));
		hiloEnemigo = new Thread(new Mover_Enemigo(ControladorDeVistas.getPantallaDeJuego(), miMapa));
		hiloJugador.start();
		hiloEnemigo.start();
		//hiloJugador.run();
		//hiloEnemigo.run();
	
	}
	
	public void TerminarJuego() {
		JuegoCorriendo = false;
	}
	
	public void PausarJuego() {
		JuegoEnPausa = !JuegoEnPausa; //cambia entre pausar/reanudar
	}
	
	public Mapa getMapaDelJuego() {
		return miMapa;
	}
	
	/*private void loopJuego() {
		while(JuegoCorriendo) {
			if(JuegoEnPausa == false) {
			//	ControladorDeVistas.actualizar(); el jugador se actualiza solo cuando no esta en pausa. 
			//	miMapa.ActualizarEnemigos();
			//	miMapa.ActualizarPlataformas();
			//	miMapa.ActualizarPowerUps();
			//	
			}
			//ControladorDeVistas.renderizar();
			
		}
	}
	*/

}

