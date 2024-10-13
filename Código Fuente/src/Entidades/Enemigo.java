package Entidades;
import Logica.VisitorEstadosPersonaje;
import Fabricas.Sprite;

public abstract class Enemigo extends Entidad implements VisitorEstadosPersonaje {
	protected int PuntosAsociados;
	
	public Enemigo(Sprite sprite, int x, int y, int PuntosAsociados) {
		super(sprite, x, y);

	this.PuntosAsociados = PuntosAsociados;
	}
	
}
