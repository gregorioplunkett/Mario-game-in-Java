package Plataformas;

import Fabricas.Sprite;

import Logica.HitBox;
import Logica.VisitorPersonaje;

public class BloqueSolido extends Plataforma {
	protected boolean PuedenRomperme;

	public BloqueSolido(Sprite sprite, int x, int y){
		super(sprite, x, y);
		PuedenRomperme = false;
	}

	public void accept(VisitorPersonaje visitor) {
		visitor.visitarBloqueSolido(this);
	}


	public boolean EstaRoto() {
		return false;
	}
	
}
