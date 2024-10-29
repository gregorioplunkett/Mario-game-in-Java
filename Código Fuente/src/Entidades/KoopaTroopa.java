package Entidades;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Estados.EstadoKoopaTroopa;
import Estados.KoopaTroopaEstadoCaparazon;
import Estados.KoopaTroopaEstadoNormal;
import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class KoopaTroopa extends Enemigo {
	private EstadoKoopaTroopa MiEstado;
	private int vidasKT;
	private FabricaDeSprite fabricaSprite;

	
	
	public KoopaTroopa(Sprite sprite, int x, int y,int ancho, int alto,FabricaDeSprite fabricasprite) {
		super(sprite, x, y,ancho,alto);
		MiEstado = new KoopaTroopaEstadoNormal(this);
		vidasKT = 2;
		fabricaSprite = fabricasprite;
		controladorDeMovimientoEnemigo.setVelocidad(1,1);
		
	}
	
	public void SetEstado(EstadoKoopaTroopa estado){
		MiEstado = estado;
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarKoopaTroopa(this,direccion);
	}

	public int getVidasKT() {
		return vidasKT;
	}
	
	public void recibirUnGolpe() {
		MiEstado.recibioUnGolpe();
	}

	public void PerderUnaVida() {
			vidasKT--;

		//	perdiovida = true;
			MiEstado = new KoopaTroopaEstadoCaparazon(this);

		
	}
	
	public FabricaDeSprite getFabricaSpriteKT() {
		return fabricaSprite; 
	}
	
	public EstadoKoopaTroopa getEstado() {
		return MiEstado;
	}
	
	public void notificarObserver() {
		super.notificarObserver();
	}


	public void cambiarOrientacion() {
		MiEstado.cambiarOrientacion();
	}

	
	public void moverEntidad() {
		controladorDeMovimientoEnemigo.mover();
		controladorDeMovimientoEnemigo.aplicarGravedad();
	}

/*	public boolean estaVivo() {
		boolean vivo = false;
		if (vidasKT>0)
			vivo = true;
		return vidasKT>0;
	}*/
	
}
