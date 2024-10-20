package Vista;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class OyenteFlechaSalto extends KeyAdapter {
	private PantallaDeJuego panelDeJuegoAsociado;
	
	public OyenteFlechaSalto(PantallaDeJuego p) {
		panelDeJuegoAsociado = p;
	}

	public void keyPressed(KeyEvent e) {
		int key = e.getKeyCode();
		if (key == KeyEvent.VK_W) {
			//System.out.println("se presiono la flecha de arriba");
			panelDeJuegoAsociado.getReproductorSonido().SonidoDeSalto();
			panelDeJuegoAsociado.getControladorDeMovimientoPersonaje().setVelocidadVertical(-22);
			panelDeJuegoAsociado.removeKeyListener(this);
			
		}
	}
	
}
