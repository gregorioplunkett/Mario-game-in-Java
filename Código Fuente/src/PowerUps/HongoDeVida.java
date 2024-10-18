package PowerUps;

import Estados.*;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class HongoDeVida extends PowerUp {
	
	public HongoDeVida(Sprite sprite, int x, int y) {
		super(sprite,x,y);
		
	}
	
	public void accept(VisitorPersonaje visitor) {
		visitor.visitarHongoDeVida(this);
	}
}
