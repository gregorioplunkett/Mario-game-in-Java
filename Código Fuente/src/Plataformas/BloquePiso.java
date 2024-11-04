package Plataformas;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class BloquePiso extends Plataforma {
	
	public BloquePiso(Sprite spriteBloquePiso, int x, int y,int ancho, int alto){
		super(spriteBloquePiso, x, y, ancho, alto);
	}
	
	public void accept(VisitorPersonaje visitor,DireccionColision direccionDeColision) {
		visitor.visitarBloquePiso(this, direccionDeColision);
	}
}
