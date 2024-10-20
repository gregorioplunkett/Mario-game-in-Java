package PowerUps;

import Estados.*;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ObserverGrafico;

public class FlorDeFuego extends PowerUp {
	
	public FlorDeFuego(Sprite sprite, int x, int y) {
		super(sprite,x,y);
	}

	public void accept(VisitorPersonaje visitor,String direccion) {
		
	}


}
