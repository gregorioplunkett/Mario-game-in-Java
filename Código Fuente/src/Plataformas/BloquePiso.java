package Plataformas;

import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class BloquePiso extends Plataforma {
	
	public BloquePiso(Sprite sprite, int x, int y){
		super(sprite,x,y);
	}
	
	public void accept(VisitorPersonaje visitor) {
		visitor.visitarBloquePiso(this);
	}
}
