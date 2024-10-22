package Entidades;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public class Goomba extends Enemigo {
	
	public Goomba(Sprite sprite, int x, int y,int ancho, int alto ,int PuntosAsociados) {
		super(sprite, x, y,ancho,alto ,PuntosAsociados);
	}

	public void accept(VisitorPersonaje visitor, DireccionColision direccion) {
		visitor.visitarGoomba(this,direccion);
	}
	
}
