package Plataformas;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class BloqueSolido extends Plataforma {

	public BloqueSolido(Sprite spriteBloqueSolido, int x, int y,int ancho, int alto){
		super(spriteBloqueSolido, x, y, ancho, alto);
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccionDeColison) {
		visitor.visitarBloqueSolido(this, direccionDeColison);
	}
	
}
