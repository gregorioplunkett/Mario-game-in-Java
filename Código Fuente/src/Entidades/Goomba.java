package Entidades;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class Goomba extends Enemigo {
	
	public Goomba(Sprite sprite, int x, int y, int PuntosAsociados) {
		super(sprite, x, y, PuntosAsociados);
	}

	public void accept(VisitorPersonaje visitor, String direccion) {
		visitor.visitarGoomba(this,direccion);
	}
	
}
