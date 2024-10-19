package Plataformas;

import Fabricas.Sprite;
import Logica.*;

public class Bandera extends Plataforma {
	private boolean CheckPointCambioDeMapa;
	
	public Bandera(Sprite sprite, int x, int y){
		super(sprite,x,y);
		PuedenRomperme = false;
	}
	
	public void TransicionMarioEntraAlCastillo() {
		
	}

	public void accept(VisitorPersonaje visitor) {
		visitor.visitarBandera(this);
	}

	public boolean EstaRoto() {

		return false;
	}
	
}
