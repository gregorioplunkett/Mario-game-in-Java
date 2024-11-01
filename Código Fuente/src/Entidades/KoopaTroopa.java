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
	private FabricaDeSprite fabricaSprite;

	
	
	public KoopaTroopa(Sprite sprite, int x, int y,int ancho, int alto,FabricaDeSprite fabricasprite) {
		super(sprite, x, y,ancho,alto);
		MiEstado = new KoopaTroopaEstadoNormal(this);
		fabricaSprite = fabricasprite;
		controladorDeMovimientoEnemigo.setVelocidad(1,1);
	}
	
	public void SetEstado(EstadoKoopaTroopa estado){
		MiEstado = estado;
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarKoopaTroopa(this,direccion);
	}

	
	public void recibirUnGolpe() {
		MiEstado.recibioUnGolpe();
	}

	
	public FabricaDeSprite getFabricaSprite() {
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
	
}
