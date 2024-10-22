package Plataformas;

import Fabricas.Sprite;
import Logica.*;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public class Bandera extends Plataforma {
	private boolean CheckPointCambioDeMapa;
	
	public Bandera(Sprite sprite, int x, int y,int ancho,int alto){
		super(sprite,x,y,ancho,alto);
		PuedenRomperme = false;
	}
	
	public void TransicionMarioEntraAlCastillo() {
		
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarBandera(this,direccion);
	}

	public boolean EstaRoto() {

		return false;
	}
	
}
