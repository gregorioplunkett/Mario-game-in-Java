package Entidades;

import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class PiranhaPlant extends Enemigo {
	
	private static int TiempoSalida = 5;
	
	public PiranhaPlant(Sprite sprite, int x, int y, int PuntosAsociados) {
		super(sprite, x, y, PuntosAsociados);
	}

	public boolean Aparicion(){
		return true;		//falta
	}

	public void accept(VisitorPersonaje visitor) {
		visitor.visitarPiranhaPlant(this);
	}
}
