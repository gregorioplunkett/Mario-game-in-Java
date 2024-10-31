package Plataformas;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class BloqueSolido extends Plataforma {

	public BloqueSolido(Sprite sprite, int x, int y,int ancho,int alto){
		super(sprite, x, y,ancho,alto);
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarBloqueSolido(this,direccion);
	}

	
}
