package Entidades;
import Fabricas.Sprite;
import Logica.ObjetoColisionable;


public abstract class Enemigo extends Entidad implements ObjetoColisionable{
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
	
	public void MeMataron() {
		// Eliminarlo del mapa
	}
	
	
	
}
