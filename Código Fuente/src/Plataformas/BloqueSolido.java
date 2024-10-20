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

	public void accept(VisitorPersonaje visitor,String direccion) {
		visitor.visitarBloqueSolido(this,direccion);
	}


	public boolean EstaRoto() {
		return false;
	}
	
}
