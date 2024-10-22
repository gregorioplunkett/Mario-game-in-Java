package PowerUps;

import Estados.*;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ObserverGrafico;

public class FlorDeFuego extends PowerUp {
	
	public FlorDeFuego(Sprite sprite, int x, int y,int ancho,int alto) {
		super(sprite,x,y,ancho,alto);
	}

	public void accept(VisitorPersonaje visitor, int direccion) {
		visitor.visitarFlorDeFuego(this,direccion);
	}


}
