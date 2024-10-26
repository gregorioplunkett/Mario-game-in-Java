package Entidades;

import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public class PiranhaPlant extends Enemigo {
	
	private static int TiempoSalida = 5;
	private  boolean esInvulnerable;
	
	public PiranhaPlant(Sprite sprite, int x, int y,int ancho, int alto) {
		super(sprite, x, y,ancho,alto);
	}

	public boolean Aparicion(){
		return true;		//falta
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarPiranhaPlant(this,direccion);
	}
	
	
	public boolean EsInvulnerable() {
		if (this.Aparicion()) {
			esInvulnerable = true;
		}
		else esInvulnerable = false;
		return esInvulnerable;
	}

	@Override
	public boolean estaVivo() {
		return false;
	}

	@Override
	public boolean perdioVida() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void cambiarOrientacion() {
		// TODO Auto-generated method stub
		
	}
}
