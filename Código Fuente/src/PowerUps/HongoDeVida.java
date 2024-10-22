package PowerUps;

import Estados.*;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ObserverGrafico;

public class HongoDeVida extends PowerUp {
	
	public HongoDeVida(Sprite sprite, int x, int y,int ancho, int alto) {
		super(sprite,x,y,ancho,alto);
		
	}

	public void accept(VisitorPersonaje visitor,String direccion) {
		visitor.visitarHongoDeVida(this, direccion);
	}
	
}
