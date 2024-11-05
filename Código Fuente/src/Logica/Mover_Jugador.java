package Logica;

import ControladoraDeColisiones.*;
import Entidades.*;
import Vista.MovimientoEntidad;
import Vista.PantallaDeJuego;

public class Mover_Jugador extends Mover_Entidad implements Runnable {	
	
	private PersonajeJugable personajeJugable;
	private MovimientoEntidad movimientoPersonajeJugable;
	private ControladorDeColisiones controladorColisionesPersonaje;
	private ControladorInputTeclas controladorDeTeclasPresionadas;
	
	public Mover_Jugador(PantallaDeJuego pantallaDeJuegoRecibida, Mapa mapaRecibido) {
		super(pantallaDeJuegoRecibida, mapaRecibido);
		miMapa.setMoverJugador(this);
	}
				
	public void run() { 		
		
		establecerMovimientoYControlDeColision();
		establecerControlDeTeclas(); 
		actualizarPantallaDeJuego();
				
	}
	
	private void establecerMovimientoYControlDeColision() {
		personajeJugable = miMapa.getPersonajeJugable();
		movimientoPersonajeJugable = personajeJugable.getControladorDeMovimientoPersonaje();
		controladorColisionesPersonaje = movimientoPersonajeJugable.getControladorDeColisiones();
	}
	
	private void establecerControlDeTeclas() {
		controladorDeTeclasPresionadas = new ControladorInputTeclas(movimientoPersonajeJugable,miPantallaDeJuego);
		controladorDeTeclasPresionadas.getOyenteTeclas().setSaltando(true);
		controladorDeTeclasPresionadas.getOyenteTeclas().setTirandoBolas(true);
		controladorDeTeclasPresionadas.setearTeclasComoNoPresionadas();
	}
	
	private void actualizarPantallaDeJuego() {
		miPantallaDeJuego.actualizarNivel(miPantallaDeJuego.getControladorDeVistas().getJuego().getNivelActual());
		miPantallaDeJuego.actualizarVida(miMapa.getPersonajeJugable().getVidasDelPersonajeJugable());
		miPantallaDeJuego.actualizarMonedas(miMapa.getPersonajeJugable().getMonedasAcumuladas());
		
		while(miPantallaDeJuego.getControladorDeVistas().getJuego().getJuegoCorriendo()) {								
			   	chequeoDeTiempoDePartida();
				procesarColisionesYMovimientos(movimientoPersonajeJugable, controladorDeTeclasPresionadas, controladorColisionesPersonaje, personajeJugable);
			    actualizarJuego();
		 
		   try {				
		    	Thread.sleep(10);
		   } catch (InterruptedException e) {
		    	System.out.println("El hilo del jugador fue interrumpido.");
		   }					
	    }
	}
	
	private void chequeoDeTiempoDePartida() {
		if(miPantallaDeJuego.getTiempoRestante() == 0) {
			miPantallaDeJuego.getControladorDeVistas().getJuego().gameOver();
		}
	}
	
	private int chequeoPersonajeJugableNoSalgaDelMapa (int posXdeEntidad) {
		int posX = posXdeEntidad;		
        if (posX < miPantallaDeJuego.getCamara().getPosicionCamara()) {          	
            posX = miPantallaDeJuego.getCamara().getPosicionCamara();               
        } else if (posX > miPantallaDeJuego.getLimiteMapaDerecho()) {           	
            posX = miPantallaDeJuego.getLimiteMapaDerecho();                      
        }		         
		return posX;
	}
	

	private void actualizarJuego() {
		miPantallaDeJuego.actualizarScrollBar(miMapa.getPersonajeJugable().getX());	
	}
	
	private void procesarColisionesYMovimientos(MovimientoEntidad mov, ControladorInputTeclas controlInput, ControladorDeColisiones miControlador, PersonajeJugable personajeJugable) {
		int posFuturaX = mov.getEntidad().getPosX();
		int posFuturaY = mov.getPosFuturaY();
		int ancho = mov.getEntidad().getAncho();
		int alto = mov.getEntidad().getAlto();
		
		if (miControlador.hayColisionConPiso(posFuturaX, posFuturaY, ancho, alto) || miControlador.hayColisionConPlataformas(posFuturaX, posFuturaY, ancho, alto)) {
				controlInput.getOyenteTeclas().setSaltando(false);
		} else {
			controlInput.getOyenteTeclas().setSaltando(true);
		}	
		
		if (miControlador.buscarYAplicarColisionConEnemigos(posFuturaX, posFuturaY, ancho, alto)) {
			//tiene un sentido hacerlo de esta manera ya que el metodo a pesar que retorne un booleano pero su proceso es util
		}		
		
		controlInput.getOyenteTeclas().setTirandoBolas(false);
		controlInput.aplicarVelocidadDeTeclasPresionadas();
		controlInput.chequeoBolaDeFuego();		
		
		for (BolaDeFuego bf : miMapa.getBolasDeFuego()) {
			bf.getMovimientoDeBolaDeFuego().mover();
			bf.notificarObserver();
			controlInput.getOyenteTeclas().setTirandoBolas(false);
		}		
		personajeJugable.moverEntidad();
		int posX = chequeoPersonajeJugableNoSalgaDelMapa(mov.getEntidad().getPosX());
		mov.getEntidad().setPosX(posX);
	}
}
