package Entidades;

import Estados.EstadoBuzzyBeetle;
import Fabricas.Sprite;

public class BuzzyBeetle extends Enemigo{
	
	private EstadoBuzzyBeetle MiEstado;
	
	public BuzzyBeetle(Sprite sprite, int x, int y, int PuntosAsociados) {
		super(sprite, x, y, PuntosAsociados);
		//this.MiEstado = new Normal();
	}

	
	
	
}
