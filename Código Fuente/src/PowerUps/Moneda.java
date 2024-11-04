package PowerUps;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class Moneda extends PowerUp {
	
	public Moneda(Sprite spriteDeMoneda, int x, int y, int ancho, int alto) {
		super(spriteDeMoneda, x, y, ancho, alto);
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccionDeColision) {
		visitor.visitarMoneda(this, direccionDeColision);
	}
	
}
