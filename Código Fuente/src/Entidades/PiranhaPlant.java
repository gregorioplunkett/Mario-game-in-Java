package Entidades;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class PiranhaPlant extends Enemigo {
	
	public PiranhaPlant(Sprite sprite, int x, int y) {
		super(sprite, x, y,32, 48);
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarPiranhaPlant(this,direccion);
	}
	
	public void cambiarOrientacion() {
		
	}

	public void moverEntidad() {
		
	}
}
