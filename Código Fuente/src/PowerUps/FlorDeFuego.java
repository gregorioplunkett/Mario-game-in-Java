package PowerUps;

import Estados.*;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class FlorDeFuego extends PowerUp {
	
	public FlorDeFuego(Sprite sprite, int x, int y) {
		super(sprite,x,y);
	}

	public void accept(VisitorPersonaje visitor) {
		visitor.visitarFlorDeFuego(this);
	}


}
