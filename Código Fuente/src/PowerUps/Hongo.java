package PowerUps;

import Estados.*;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class Hongo extends PowerUp{

	
	public Hongo(Sprite sprite, int x, int y) {
		super(sprite,x,y);
	}
	
	public void accept(VisitorPersonaje visitor) {
		visitor.visitarHongo(this);
	}

}
