package PowerUps;

import Estados.*;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ObserverGrafico;

public class Hongo extends PowerUp{

	
	public Hongo(Sprite sprite, int x, int y) {
		super(sprite,x,y);
	}
	
	public void accept(VisitorPersonaje visitor,String direccion) {
	}


}
