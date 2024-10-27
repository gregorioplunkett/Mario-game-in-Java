package Logica;

import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Map;

import ControladoraDeColisiones.ControladorDeColisiones;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable;
import Vista.MovimientoEntidad;
import Vista.OyenteTeclas;
import Vista.PantallaDeJuego;

public class Mover_Jugador implements Runnable {
	private PantallaDeJuego pantallaAsociada;
	private Mapa miMapa;
	
	public Mover_Jugador(PantallaDeJuego p, Mapa m) {
		pantallaAsociada = p;
		miMapa = m;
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
	
	
	
	public void run() {
		MovimientoEntidad mov = miMapa.getPersonajeJugable().getControladorDeMovimientoPersonaje();
		ControladorDeColisiones miControlador = mov.getControladorDeColisiones();
		ControladorInputTeclas controlInput = new ControladorInputTeclas(mov,pantallaAsociada);
		OyenteTeclas oyente = new OyenteTeclas(controlInput.getMapeoDeTeclasPresionadas());
		controlInput.setOyenteTeclas(oyente);
		pantallaAsociada.addKeyListener(oyente); 
		controlInput.getOyenteTeclas().setSaltando(true);
		controlInput.getOyenteTeclas().setTirarBolas(true);
		controlInput.setearTeclasComoNoPresionadas();
		while(true) {
			
			if(miControlador.HayColision(mov.getEntidad().getPosX(),mov.getPosFuturaY(), mov.getEntidad().getAncho(), mov.getEntidad().getAlto())) {
				controlInput.getOyenteTeclas().setSaltando(false); 
			}	
			
			if(miMapa.getPersonajeJugable().personajeEstaModoFuego() == false) {
				oyente.setTirarBolas(false);
			}
			
			controlInput.aplicarVelocidadDeTeclasPresionadas();
			mov.mover();	        
	        int posX = chequeoPersonajeJugableNoSalgaDelMapa(mov.getEntidad().getPosX());    
	        mov.getEntidad().setPosX(posX);
	        miMapa.getPersonajeJugable().cambiarAnimacionMovimiento();
			mov.aplicarGravedad();
			System.out.println("Posicion de mario " + miMapa.getPersonajeJugable().getX());
			miMapa.getPersonajeJugable().notificarObserver();
			pantallaAsociada.actualizarScrollBar(miMapa.getPersonajeJugable().getX());						
			
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}					
	    }				
	}
}	
