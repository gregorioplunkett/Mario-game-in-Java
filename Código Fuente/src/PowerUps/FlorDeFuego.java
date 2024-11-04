package PowerUps;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class FlorDeFuego extends PowerUp {
	
	public FlorDeFuego(Sprite spriteFlorDeFuego, int x, int y,int ancho,int alto) {
		super(spriteFlorDeFuego, x, y, ancho, alto);
	}

	public void accept(VisitorPersonaje visitor, DireccionColision direccion) {
		visitor.visitarFlorDeFuego(this, direccion);
	}
	
}
