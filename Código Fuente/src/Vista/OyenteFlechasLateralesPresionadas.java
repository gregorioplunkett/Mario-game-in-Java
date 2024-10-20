package Vista;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import Entidades.PersonajeJugable;

public class OyenteFlechasLateralesPresionadas extends KeyAdapter {
	
	private PantallaDeJuego panelDeJuegoAsociado;
	
	private PersonajeJugable personaje;
	
	public OyenteFlechasLateralesPresionadas(PantallaDeJuego p) {
		panelDeJuegoAsociado = p;
	}
	
	public void keyPressed(KeyEvent e) {
		switch(e.getKeyCode()) {
			case KeyEvent.VK_A:{
				panelDeJuegoAsociado.getControladorDeMovimientoPersonaje().setVelocidadHorizontal(-6);
				personaje.cambiarOrientacion(0);
				panelDeJuegoAsociado.setOyenteFlechasLaterales(new OyenteFlechasLateralesSoltadas(panelDeJuegoAsociado));
				//System.out.println("se presiono A");
				break;
			}
			case KeyEvent.VK_D:{
				panelDeJuegoAsociado.getControladorDeMovimientoPersonaje().setVelocidadHorizontal(6);
				personaje.cambiarOrientacion(1);
				panelDeJuegoAsociado.setOyenteFlechasLaterales(new OyenteFlechasLateralesSoltadas(panelDeJuegoAsociado));
				//System.out.println("se presiono D");
				break;
			}
		}
	}
}
