
package Logica;

import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Map;

import ControladoraDeColisiones.ControladorDeColisiones;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable;
import Entidades.BolaDeFuego;
import Entidades.PersonajeJugable;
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
		PersonajeJugable personajeJugable = miMapa.getPersonajeJugable();
		ControladorDeColisiones miControlador = mov.getControladorDeColisiones();
		ControladorInputTeclas controlInput = new ControladorInputTeclas(mov,pantallaAsociada);
		controlInput.getOyenteTeclas().setSaltando(true);
		controlInput.getOyenteTeclas().setTirarBolas(true);
		controlInput.setearTeclasComoNoPresionadas();
		int i =0;
		while(true) {			
				if(miControlador.HayColision(mov.getEntidad().getPosX(),mov.getPosFuturaY(), mov.getEntidad().getAncho(), mov.getEntidad().getAlto())) {
					controlInput.getOyenteTeclas().setSaltando(false); 
				}	
				
				controlInput.getOyenteTeclas().setTirarBolas(false);
				controlInput.aplicarVelocidadDeTeclasPresionadas();
				controlInput.chequeoBolaDeFuego();
				
				for(BolaDeFuego bf: miMapa.getBolasDeFuego()) {
					bf.getMovimientoDeBolaDeFuego().mover();
					bf.notificarObserver();
					i++;
					controlInput.getOyenteTeclas().setTirarBolas(false);
					System.out.println("Se ejecuto tantas veces" + i);
				}
				
				mov.mover();	        
		        int posX = chequeoPersonajeJugableNoSalgaDelMapa(mov.getEntidad().getPosX());    
		        mov.getEntidad().setPosX(posX);
		        miMapa.getPersonajeJugable().cambiarAnimacionMovimiento();
				mov.aplicarGravedad();
				pantallaAsociada.actualizarPuntaje(miMapa.getPersonajeJugable().getPuntosDelPersonajeJugable());
				pantallaAsociada.actualizarVida(miMapa.getPersonajeJugable().getVidasDelPersonajeJugable());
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
