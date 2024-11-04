package PowerUps;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class Hongo extends PowerUp{
	
	public Hongo(Sprite spriteSuperHongo, int x, int y,int ancho,int alto) {
		super(spriteSuperHongo, x, y, ancho, alto);
	}
	
	public void accept(VisitorPersonaje visitor, DireccionColision direccionDeColision) {
		visitor.visitarHongo(this, direccionDeColision);		
	}
	
}
