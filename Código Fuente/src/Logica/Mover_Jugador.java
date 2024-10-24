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
			if(mov.getPosFuturaY()>=535 || miControlador.HayColision(mov.getEntidad().getPosX(),mov.getPosFuturaY(), mov.getEntidad().getAncho(), mov.getEntidad().getAlto())) { //estoy chocando con el piso
				oyente.setSaltando(false); //entonces puedo saltar
			}
			controlInput.aplicarVelocidadDeTeclasPresionadas();
			mov.mover();	        
	        int posX = mov.getEntidad().getPosX();
	        System.out.println("Posicion de Mario desde Mover_Jugador" + posX);
	        // Me aseguro que Mario choque en el extremo izquierdo
	        if (posX < 0) {
	            posX = 0; // No pasa mario del extremo ziquierdo
	        } else if (posX > pantallaAsociada.getLimiteMapaDerecho()) {
	            posX = pantallaAsociada.getLimiteMapaDerecho(); //No pasa mario del extremo derecho
	        }
	        System.out.println("Posicion de Mario desde Mover_Jugador luego de la condicional " + posX);
	        mov.getEntidad().setPosX(posX);
			miMapa.getPersonajeJugable().getEstadoDelPersonaje().cambiarOrientacion();
			mov.aplicarGravedad();
			miMapa.getPersonajeJugable().notificarObserver();
			//pantallaAsociada.getCamara().seguirPersonajeJugable(miMapa.getPersonajeJugable().getHitBox().getPosX());
			pantallaAsociada.actualizarScrollBar(miMapa.getPersonajeJugable().getX());			

			pantallaAsociada.repaint();
			
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
					
		}
	}
	
}
