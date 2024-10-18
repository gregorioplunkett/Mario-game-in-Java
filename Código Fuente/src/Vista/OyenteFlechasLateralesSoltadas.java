package Vista;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;



public class OyenteFlechasLateralesSoltadas extends KeyAdapter {

	private PantallaDeJuego panelDeJuegoAsociado;
	
	public OyenteFlechasLateralesSoltadas(PantallaDeJuego p)  {
		panelDeJuegoAsociado = p;
	}
	
	public void keyReleased(KeyEvent e) {
		switch(e.getKeyCode()) {
		case KeyEvent.VK_A:{
			panelDeJuegoAsociado.getControladorDeMovimientoPersonaje().setVelocidadHorizontal(0);
			panelDeJuegoAsociado.setOyenteFlechasLaterales(new OyenteFlechasLateralesPresionadas(panelDeJuegoAsociado));
		}
		case KeyEvent.VK_D:{ 
			panelDeJuegoAsociado.getControladorDeMovimientoPersonaje().setVelocidadHorizontal(0);
			panelDeJuegoAsociado.setOyenteFlechasLaterales(new OyenteFlechasLateralesPresionadas(panelDeJuegoAsociado));
    	}
		}
	}
}