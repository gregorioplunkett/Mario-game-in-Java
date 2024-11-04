package Logica;

import ControladoraDeColisiones.*;
import Entidades.*;
import Vista.MovimientoEntidad;
import Vista.PantallaDeJuego;

public class Mover_Jugador extends Mover_Entidad implements Runnable {	
	public Mover_Jugador(PantallaDeJuego pantallaDeJuegoRecibida, Mapa mapaRecibido) {
		super(pantallaDeJuegoRecibida, mapaRecibido);
		miMapa.setMoverJugador(this);
	}
				
	public void run() { 		
		MovimientoEntidad mov = miMapa.getPersonajeJugable().getControladorDeMovimientoPersonaje();
		PersonajeJugable personajeJugable = miMapa.getPersonajeJugable();
		ControladorDeColisiones miControlador = mov.getControladorDeColisiones();
		ControladorInputTeclas controlInput = new ControladorInputTeclas(mov,miPantallaAsociada);
		controlInput.getOyenteTeclas().setSaltando(true);
		controlInput.getOyenteTeclas().setTirandoBolas(true);
		controlInput.setearTeclasComoNoPresionadas();
		miPantallaAsociada.actualizarVida(miMapa.getPersonajeJugable().getVidasDelPersonajeJugable());
		miPantallaAsociada.actualizarMonedas(miMapa.getPersonajeJugable().getMonedasAcumuladas());
		while(miPantallaAsociada.getControladorDeVistas().getJuego().getJuegoCorriendo()) {								
		   if (miMapa.getPersonajeJugable().haPerdidoVida()) { 				   
					chequearVidaYPosicionPersonaje();
		   } else {
			   		chequeoDeTiempoDePartida();
					procesarColisionesYMovimientos(mov, controlInput, miControlador, personajeJugable);
			        actualizarJuego();
		   } 
		 //  System.out.println("Posicion en x: " + miMapa.getPersonajeJugable().getX());
		   try {				
		    	Thread.sleep(10);
		   } catch (InterruptedException e) {
		    	System.out.println("El hilo del jugador fue interrumpido.");
		   }					
	    }				
	}
	
	private void chequearVidaYPosicionPersonaje() {
	    if (miMapa.getPersonajeJugable().getVidasDelPersonajeJugable() <= 0) {
	        miPantallaAsociada.getControladorDeVistas().getJuego().gameOver();
	    }
	    reiniciarPosicion();
	    miMapa.getPersonajeJugable().resetearVidaRestada();	    
	    miPantallaAsociada.actualizarVida(miMapa.getPersonajeJugable().getVidasDelPersonajeJugable());
	}
	
	private void chequeoDeTiempoDePartida() {
		if(miPantallaAsociada.getTiempoRestante() == 0) {
			miPantallaAsociada.getControladorDeVistas().getJuego().gameOver();
		}
	}
	
	private int chequeoPersonajeJugableNoSalgaDelMapa (int posXdeEntidad) {
		int posX = posXdeEntidad;		
        if (posX < miPantallaAsociada.getCamara().getPosicionCamara()) {          	
            posX = miPantallaAsociada.getCamara().getPosicionCamara();               
        } else if (posX > miPantallaAsociada.getLimiteMapaDerecho()) {           	
            posX = miPantallaAsociada.getLimiteMapaDerecho();                      
        }		         
		return posX;
	}
	
	public void reiniciarPosicion() {
	    miMapa.getPersonajeJugable().setPosX(60);
	    miMapa.getPersonajeJugable().setPosY(540);
	    miPantallaAsociada.getCamara().resetearCamara();
	    miMapa.getPersonajeJugable().notificarObserver();
	    miPantallaAsociada.getCamara().setPosicionMaximaMario();
	    miPantallaAsociada.actualizarScrollBar(miMapa.getPersonajeJugable().getX());	
	}

	private void actualizarJuego() {
		miPantallaAsociada.actualizarNivel(miPantallaAsociada.getControladorDeVistas().getJuego().getNivelActual());
	//	miPantallaAsociada.actualizarPuntaje(miMapa.getPersonajeJugable().getPuntosDelPersonajeJugable());
	//	miPantallaAsociada.actualizarVida(miMapa.getPersonajeJugable().getVidasDelPersonajeJugable());
	//	miPantallaAsociada.actualizarMonedas(miMapa.getPersonajeJugable().getMonedasAcumuladas());
		miPantallaAsociada.actualizarScrollBar(miMapa.getPersonajeJugable().getX());	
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
