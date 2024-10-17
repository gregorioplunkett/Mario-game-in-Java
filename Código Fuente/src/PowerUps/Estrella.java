package PowerUps;

import Estados.*;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;


public class Estrella extends PowerUp {

	public Estrella(Sprite sprite, int x, int y) {
		super(sprite,x,y);
	}
	
	public void accept(VisitorPersonaje visitor) {
		visitor.visitarEstrella(this);
	}

}
