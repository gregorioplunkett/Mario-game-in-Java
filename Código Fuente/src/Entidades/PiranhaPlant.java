package Entidades;

import Fabricas.Sprite;

public class PiranhaPlant extends Enemigo {
	
	private static int TiempoSalida = 5;
	
	public PiranhaPlant(Sprite sprite, int x, int y, int PuntosAsociados) {
		super(sprite, x, y, PuntosAsociados);
	}

}
