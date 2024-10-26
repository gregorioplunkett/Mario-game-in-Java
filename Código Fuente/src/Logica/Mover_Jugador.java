package Logica;

import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Map;

import Vista.ControladorDeColisiones;
import Vista.ControladorDeColisionesParaPersonajeJugable;
import Vista.MovimientoEntidad;
import Vista.OyenteFlechas;
import Vista.PantallaDeJuego;

public class Mover_Jugador implements Runnable {
	private PantallaDeJuego pantallaAsociada;
	private Mapa miMapa;
	
	public Mover_Jugador(PantallaDeJuego p, Mapa m) {
		pantallaAsociada = p;
		miMapa = m;
	}
	
	private int chequeoPersonajeJugableNoSalgaDelMapa (MovimientoEntidad mov, int posXdeEntidad) {
		int posX = posXdeEntidad;
		
        if (posX < pantallaAsociada.getCamara().getPosicionCamara()) {   
        	
            posX = pantallaAsociada.getCamara().getPosicionCamara();    
            
        } else if (posX > pantallaAsociada.getLimiteMapaDerecho()) {   
        	
            posX = pantallaAsociada.getLimiteMapaDerecho();          
            
        }		
        
		return posX;
	}
	
	
	
	public void run() {
		Map<Integer,Boolean> mapeo = new HashMap<Integer,Boolean>();
		MovimientoEntidad mov = miMapa.getPersonajeJugable().getControladorDeMovimientoPersonaje();
		ControladorDeColisiones miControlador = mov.getControladorDeColisiones();
		OyenteFlechas oyente = new OyenteFlechas(mapeo);
		pantallaAsociada.addKeyListener(oyente); 
		oyente.setSaltando(true);
		ControladorInputFlechas controlInput = new ControladorInputFlechas(mapeo,mov,oyente,pantallaAsociada);
		controlInput.setearTeclasComoNoPresionadas();
		while(true) {
			if(miControlador.HayColision(mov.getEntidad().getPosX(),mov.getPosFuturaY(), mov.getEntidad().getAncho(), mov.getEntidad().getAlto())) {
				oyente.setSaltando(false); 
			}	
			controlInput.aplicarVelocidadDeTeclasPresionadas();
			mov.mover();	        
	        int posX = chequeoPersonajeJugableNoSalgaDelMapa(mov, mov.getEntidad().getPosX());    
	        mov.getEntidad().setPosX(posX);
	        System.out.println("Posicion de personaje jugable " + miMapa.getPersonajeJugable().getX());
	        if (mov.getEntidad().getPosX() >= 4000) {
	            System.out.println("¡Mario ha alcanzado o superado el límite de 4000 en el eje X!");
	        }
	        miMapa.getPersonajeJugable().getEstadoDelPersonaje().cambiarOrientacion();
			mov.aplicarGravedad();
			miMapa.getPersonajeJugable().notificarObserver();
			pantallaAsociada.actualizarScrollBar(miMapa.getPersonajeJugable().getX());			
			//pantallaAsociada.repaint();			
			
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}					
	    }				
	}
}	
