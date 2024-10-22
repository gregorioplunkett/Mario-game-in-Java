package Plataformas;

import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public class BloquePiso extends Plataforma {
	
	public BloquePiso(Sprite sprite, int x, int y,int ancho, int alto){
		super(sprite,x,y,ancho,alto);
		PuedenRomperme = false;
	}
	
	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarBloquePiso(this,direccion);
	}


	public boolean EstaRoto() {
		return false;
	}
}
