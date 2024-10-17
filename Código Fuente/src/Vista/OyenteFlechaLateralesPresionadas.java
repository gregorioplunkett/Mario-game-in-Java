package Vista;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class OyenteFlechaLateralesPresionadas extends KeyAdapter {
	
private PantallaDeJuego panelDeJuegoAsociada;
	
	public OyenteFlechaLateralesPresionadas(PantallaDeJuego p) {
		panelDeJuegoAsociada = p;
	}
	
	public void keyPressed(KeyEvent e) {
		switch(e.getKeyCode()) {
			case KeyEvent.VK_A:
				panelDeJuegoAsociada.moverAIzquierda(5);
				panelDeJuegoAsociada.getMotorMovimiento().setVelocidadHorizontal(-5);
				break;

			case KeyEvent.VK_D:
        panelDeJuegoAsociada.moverADerecha(5);
        break;
		if (key == KeyEvent.VK_LEFT) {
			System.out.println("se presiono la flecha de izq");
			miPanel.getMotorMovimiento().setVelocidadHorizontal(-5);
			miPanel.setOyenteFlechas(new OyenteFlechasLateralesSoltadas(miPanel));
			//miPanel.repaint();
		}
		if (key == KeyEvent.VK_RIGHT) {
			System.out.println("se presiono la flecha de der");
			miPanel.getMotorMovimiento().setVelocidadHorizontal(5);
			miPanel.setOyenteFlechas(new OyenteFlechasLateralesSoltadas(miPanel));
			//miPanel.repaint();
    	}
	}
	}
}
