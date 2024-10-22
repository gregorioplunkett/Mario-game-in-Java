package Plataformas;

import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public class BloqueEscalera extends Plataforma{		
	public BloqueEscalera(Sprite sprite, int x, int y,int ancho,int alto){
		super(sprite,x,y,ancho,alto);
		PuedenRomperme = false;
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarBloqueEscalera(this,direccion);
	}

	public boolean EstaRoto() {

		return false;
	}
}
