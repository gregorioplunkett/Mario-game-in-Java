package Entidades;


import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public class Spiny extends Enemigo {
	
	public Spiny(Sprite sprite, int x, int y,int ancho, int alto ) {
		super(sprite, x, y,ancho,alto );
		controladorDeMovimientoEnemigo.setVelocidad(1, 3);
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarSpiny(this,direccion);
	}

	public boolean estaVivo() {
		return true;
	}

	public boolean perdioVida() {
		return false;
	}

	@Override
	public void cambiarOrientacion() {
		// TODO Auto-generated method stub
		
	}
	
}
