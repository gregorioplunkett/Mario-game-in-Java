package PowerUps;

import Estados.*;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ObserverGrafico;

public class Moneda extends PowerUp {
	private static int PuntosMoneda = 5;
	
	public Moneda(Sprite sprite, int x, int y) {
		super(sprite,x,y);
	}

	@Override
	public void accept(VisitorPersonaje visitor) {
		// TODO Auto-generated method stub
		
	}

	
}
