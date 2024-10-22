package PowerUps;

import Estados.*;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Vista.ObserverGrafico;

public class Hongo extends PowerUp{

	
	public Hongo(Sprite sprite, int x, int y,int ancho,int alto) {
		super(sprite,x,y,ancho,alto);
	}
	
	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {

		visitor.visitarHongo(this,direccion);
		
	}


}
