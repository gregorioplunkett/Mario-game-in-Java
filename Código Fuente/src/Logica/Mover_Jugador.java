package Logica;

import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Map;

import Vista.MovimientoEntidad;
import Vista.OyenteFlechaSalto;
import Vista.OyenteFlechasLaterales;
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
		mapeo.put(KeyEvent.VK_A, false);
		mapeo.put(KeyEvent.VK_D, false);
		MovimientoEntidad mov = miMapa.getPersonajeJugable().getControladorDeMovimientoPersonaje();
		pantallaAsociada.addKeyListener(new OyenteFlechasLaterales(mapeo)); 
		while(true) {
			if(mov.getPosFuturaY()>=557) { //estoy chocando con el piso
				pantallaAsociada.addKeyListener(new OyenteFlechaSalto(pantallaAsociada,mov)); 	//entonces puedo saltar
			}
			chequeoTeclasPresionadas(mapeo,mov);
			mov.mover();
			mov.aplicarGravedad();
			miMapa.getPersonajeJugable().notificarObserver();
			pantallaAsociada.getCamara().seguirPersonajeJugable(miMapa.getPersonajeJugable().getHitBox().getPosX());
			pantallaAsociada.repaint();
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
					
		}
	}
	
	private void chequeoTeclasPresionadas(Map<Integer,Boolean> mapeo,MovimientoEntidad mov) {
		if(mapeo.get(KeyEvent.VK_A)==true && mapeo.get(KeyEvent.VK_D)==true) {
			mov.setVelocidadHorizontal(0);
		} else {
			if(mapeo.get(KeyEvent.VK_A) == true) {
				mov.setVelocidadHorizontal(-5);
			}
			else {
				if(mapeo.get(KeyEvent.VK_D)==true) {
					mov.setVelocidadHorizontal(5);
				}
				else {
					mov.setVelocidadHorizontal(0);
				}
			}
		}
	}
}
