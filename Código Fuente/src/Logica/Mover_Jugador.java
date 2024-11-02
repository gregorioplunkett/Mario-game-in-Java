package Logica;

import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Map;
import ControladoraDeColisiones.*;
import Entidades.*;
import Vista.MovimientoEntidad;
import Vista.OyenteTeclas;
import Vista.PantallaDeJuego;

public class Mover_Jugador implements Runnable {
	private PantallaDeJuego pantallaAsociada;
	private Mapa miMapa;
	
	public Mover_Jugador(PantallaDeJuego p, Mapa m) {
		pantallaAsociada = p;
		miMapa = m;
		miMapa.setMoverJugador(this);
	}
	
	private int chequeoPersonajeJugableNoSalgaDelMapa (int posXdeEntidad) {
		int posX = posXdeEntidad;		
        if (posX < pantallaAsociada.getCamara().getPosicionCamara()) {          	
            posX = pantallaAsociada.getCamara().getPosicionCamara();               
        } else if (posX > pantallaAsociada.getLimiteMapaDerecho()) {           	
            posX = pantallaAsociada.getLimiteMapaDerecho();                      
        }		         
		return posX;
	}
	
	
	public void reiniciarPosicion() {
	    miMapa.getPersonajeJugable().setPosX(60);
	    miMapa.getPersonajeJugable().setPosY(540);
	    pantallaAsociada.getCamara().resetearCamara();
	    miMapa.getPersonajeJugable().notificarObserver();
	    pantallaAsociada.getCamara().setPosicionMaximaMario();
	    pantallaAsociada.actualizarScrollBar(miMapa.getPersonajeJugable().getX());	
	}
	
	
	public void run() { 
		
		MovimientoEntidad mov = miMapa.getPersonajeJugable().getControladorDeMovimientoPersonaje();
		PersonajeJugable personajeJugable = miMapa.getPersonajeJugable();
		ControladorDeColisiones miControlador = mov.getControladorDeColisiones();
		ControladorInputTeclas controlInput = new ControladorInputTeclas(mov,pantallaAsociada);
		controlInput.getOyenteTeclas().setSaltando(true);
		controlInput.getOyenteTeclas().setTirandoBolas(true);
		controlInput.setearTeclasComoNoPresionadas();

		while(pantallaAsociada.getControladorDeVistas().getJuego().getJuegoCorriendo()) {	
			
				
				if (miMapa.getPersonajeJugable().haPerdidoVida()) { 				   
					if(miMapa.getPersonajeJugable().getVidasDelPersonajeJugable() <= 0) {
						pantallaAsociada.getControladorDeVistas().getJuego().gameOver();
					}	
					reiniciarPosicion();
			        pantallaAsociada.actualizarVida(miMapa.getPersonajeJugable().getVidasDelPersonajeJugable());	
					
				} else {
					int posFuturaX = mov.getEntidad().getPosX();
					int posFuturaY = mov.getPosFuturaY();
					int ancho =  mov.getEntidad().getAncho();
					int alto = mov.getEntidad().getAlto();
					
					
					
					if( miControlador.hayColisionConPiso(posFuturaX, posFuturaY, ancho, alto) || (miControlador.hayColisionConPlataformas(posFuturaX, posFuturaY, ancho, alto))){
							controlInput.getOyenteTeclas().setSaltando(false); 
					} else if (!miControlador.hayColisionConPiso(posFuturaX, posFuturaY, ancho, alto) && !miControlador.hayColisionConPlataformas(posFuturaX, posFuturaY, ancho, alto)) 
					    		controlInput.getOyenteTeclas().setSaltando(true);
					
					if (miControlador.buscarYAplicarColisionConEnemigos(posFuturaX, posFuturaY, ancho, alto)){
	                        
	                }
					
					controlInput.getOyenteTeclas().setTirandoBolas(false);
					controlInput.aplicarVelocidadDeTeclasPresionadas();
					controlInput.chequeoBolaDeFuego();
					
					for(BolaDeFuego bf: miMapa.getBolasDeFuego()) {
						bf.getMovimientoDeBolaDeFuego().mover();
						bf.notificarObserver();
						controlInput.getOyenteTeclas().setTirandoBolas(false);
					}
					
					personajeJugable.moverEntidad();
			        int posX = chequeoPersonajeJugableNoSalgaDelMapa(mov.getEntidad().getPosX()); 
			        mov.getEntidad().setPosX(posX);
			        System.out.println("Posicion en x: " + posX);
			        actualizarJuego();
			} try {
				
				Thread.sleep(10);
				
			} catch (InterruptedException e) {
                System.out.println("El hilo del jugador fue interrumpido.");
			}					
	    }				
	}
	
	private void actualizarJuego() {
		pantallaAsociada.actualizarNivel(pantallaAsociada.getControladorDeVistas().getJuego().getNivelActual());
        pantallaAsociada.actualizarPuntaje(miMapa.getPersonajeJugable().getPuntosDelPersonajeJugable());
		pantallaAsociada.actualizarVida(miMapa.getPersonajeJugable().getVidasDelPersonajeJugable());
		pantallaAsociada.actualizarMonedas(miMapa.getPersonajeJugable().getMonedasAcumuladas());
		pantallaAsociada.actualizarScrollBar(miMapa.getPersonajeJugable().getX());	
	}
}
