package PowerUps;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Estados.*;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ObserverGrafico;

public class HongoDeVida extends PowerUp {
	
	public HongoDeVida(Sprite sprite, int x, int y,int ancho, int alto) {
		super(sprite,x,y,ancho,alto);
		
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarHongoDeVida(this, direccion);
	}
	
}
