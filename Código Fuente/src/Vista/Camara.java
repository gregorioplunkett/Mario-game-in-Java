package Vista;

import Entidades.PersonajeJugable;

public class Camara {
	private PersonajeJugable Mario;
	private int X;
	private int Y;
	
	public Camara(PersonajeJugable Mario) {
		this.Mario = Mario;
		this.X = Mario.getX();
		this.Y = Mario.getY();
	}
	
	public void CentrarCamaraEnJugador() {
		this.X = Mario.getX() - (1500 / 2); 
        this.Y = Mario.getY() - (700 / 2);
	}
}
