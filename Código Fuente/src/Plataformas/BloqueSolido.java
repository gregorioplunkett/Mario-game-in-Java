package Plataformas;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;

import Logica.HitBox;
import Logica.VisitorPersonaje;

public class BloqueSolido extends Plataforma {
	protected boolean PuedenRomperme;

	public BloqueSolido(Sprite sprite, int x, int y,int ancho,int alto){
		super(sprite, x, y,ancho,alto);
		PuedenRomperme = false;
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarBloqueSolido(this,direccion);
	}


	public boolean EstaRoto() {
		return estaroto;
	}
	
}
