package Entidades;


import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public class Spiny extends Enemigo {
	
	public Spiny(Sprite sprite, int x, int y,int ancho, int alto ,int PuntosAsociados) {
		super(sprite, x, y,ancho,alto ,PuntosAsociados);
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarSpiny(this,direccion);
	}
	
}
