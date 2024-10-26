package Entidades;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public class Goomba extends Enemigo {
	
	public Goomba(Sprite sprite, int x, int y,int ancho, int alto ) {
		super(sprite, x, y,ancho,alto );
	}

	public void accept(VisitorPersonaje visitor, DireccionColision direccion) {
		visitor.visitarGoomba(this,direccion);
	}

	@Override
	public boolean estaVivo() {
		return false;
	}

	@Override
	public boolean perdioVida() {
		return false;
	}

	@Override
	public void cambiarOrientacion() {
		// TODO Auto-generated method stub
		
	}
	
}
