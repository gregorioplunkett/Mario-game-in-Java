package Vista;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Input {
	private PersonajeJugable Mario;
	
	public Input(PersonajeJugable Mario) {
		this.Mario = Mario;
	}
	
	public void TeclaPresionada(KeyEvent tecla) {
		if(tecla.getKeyCode() == KeyEvent.VK_D) {
			Mario.moverDerecha() = true;
		}
		if(tecla.getKeyCode() == KeyEvent.VK_A) {
			Mario.moverIzquierda() = true;
		}
	}
	
	public void TeclaSoltada(KeyEvent tecla) {
		if(tecla.getKeyCode() == KeyEvent.VK_D || tecla.getKeyCode() == KeyEvent.VK_A) {
			Mario.detenerMovimiento() = false;
		}
	}
	
}


