package PowerUps;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class Estrella extends PowerUp {

	public Estrella(Sprite spriteDeEstrella, int x, int y,int ancho,int alto) {
		super(spriteDeEstrella, x, y, ancho, alto);
	}

	public void accept(VisitorPersonaje visitor, DireccionColision direccionDeColision) {
		visitor.visitarEstrella(this, direccionDeColision);
	}
	
}
