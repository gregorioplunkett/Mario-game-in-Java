package Entidades;
import Fabricas.Sprite;

public abstract class Enemigo extends Entidad {
	protected int PuntosAsociados;
	
	public Enemigo(Sprite sprite, int x, int y, int PuntosAsociados) {
		super(sprite, x, y);
	    this.PuntosAsociados = PuntosAsociados;
	}
	

	public void QuitarPuntosaPJ(int cant){
		//falta
	}

	public int obtenerPuntos(){
		return PuntosAsociados;
	}
	
}
