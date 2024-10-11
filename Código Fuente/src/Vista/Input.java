package Vista;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import Entidades.PersonajeJugable;

public class Input {
	private PersonajeJugable Mario;
	
	public Input(PersonajeJugable Mario) {
		this.Mario = Mario;
	}
	
	public void TeclaPresionada(KeyEvent tecla) {
		if(tecla.getKeyCode() == KeyEvent.VK_D) {
			Mario.moverDerecha();
		}
		if(tecla.getKeyCode() == KeyEvent.VK_A) {
			Mario.moverIzquierda();
		}
	}
	
	public void TeclaSoltada(KeyEvent tecla) {
		if(tecla.getKeyCode() == KeyEvent.VK_D || tecla.getKeyCode() == KeyEvent.VK_A) {
			Mario.detenerMovimiento();
		}
	}
	
}


