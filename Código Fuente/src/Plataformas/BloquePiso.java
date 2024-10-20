package Plataformas;

import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class BloquePiso extends Plataforma {
	
	public BloquePiso(Sprite sprite, int x, int y){
		super(sprite,x,y);
		PuedenRomperme = false;
	}
	
	public void accept(VisitorPersonaje visitor,String direccion) {
		visitor.visitarBloquePiso(this,direccion);
	}


	public boolean EstaRoto() {
		return false;
	}
}
