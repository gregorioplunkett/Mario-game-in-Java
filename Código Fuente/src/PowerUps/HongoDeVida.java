package PowerUps;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class HongoDeVida extends PowerUp {
	
	public HongoDeVida(Sprite spriteHongoDeVida, int x, int y, int ancho, int alto) {
		super(spriteHongoDeVida, x, y, ancho, alto);
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccionDeColision) {
		visitor.visitarHongoDeVida(this, direccionDeColision);
	}
	
}
