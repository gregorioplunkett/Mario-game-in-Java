package Plataformas;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;
import Logica.*;

public class Bandera extends Plataforma {
	private boolean checkPointCambioDeMapa;
	
	public Bandera(Sprite sprite, int x, int y,int ancho,int alto){
		super(sprite,x,y,ancho,alto);
		puedenRomperme = false;
	}
	
	public void transicionMarioEntraAlCastillo() {
		
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarBandera(this,direccion);
	}

	public boolean estaRoto() {
		return false;
	}
	
}
