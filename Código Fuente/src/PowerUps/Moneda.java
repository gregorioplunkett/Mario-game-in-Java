package PowerUps;

import Estados.*;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class Moneda extends PowerUp {
	private static int PuntosMoneda = 5;
	
	public Moneda(Sprite sprite, int x, int y) {
		super(sprite,x,y);
	}
	
	public void accept(VisitorPersonaje visitor) {
		visitor.visitarMoneda(this);
	}

	
}
