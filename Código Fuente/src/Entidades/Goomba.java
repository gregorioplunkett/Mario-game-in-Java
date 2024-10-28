package Entidades;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class Goomba extends Enemigo {
	
	public Goomba(Sprite sprite, int x, int y,int ancho, int alto ) {
		super(sprite, x, y,ancho,alto );
		controladorDeMovimientoEnemigo.setVelocidad(1,1);
	}

	public void accept(VisitorPersonaje visitor, DireccionColision direccion) {
		visitor.visitarGoomba(this,direccion);
	}

	
	public boolean estaVivo() {
		return false;
	}

	public void cambiarOrientacion() {
		// TODO Auto-generated method stub
		
	}

	public void moverEntidad() {
		controladorDeMovimientoEnemigo.mover();
		controladorDeMovimientoEnemigo.aplicarGravedad();
	}
	
}
