package Plataformas;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class BloqueSolido extends Plataforma {
	protected boolean puedenRomperme;

	public BloqueSolido(Sprite sprite, int x, int y,int ancho,int alto){
		super(sprite, x, y,ancho,alto);
		puedenRomperme = false;
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarBloqueSolido(this,direccion);
	}


	public boolean estaRoto() {
		return estaRoto;
	}
	
}
