package PowerUps;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Estados.*;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ObserverGrafico;

public class Moneda extends PowerUp {
	private static int PuntosMoneda = 5;
	
	public Moneda(Sprite sprite, int x, int y,int ancho,int alto) {
		super(sprite,x,y,ancho,alto);
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarMoneda(this, direccion);
	}

	
}
