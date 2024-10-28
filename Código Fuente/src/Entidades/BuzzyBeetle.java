package Entidades;

import Estados.EstadoBuzzyBeetle;
import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Estados.BuzzyBeetleEstadoCaparazon;
import Estados.BuzzyBeetleNormal;

public class BuzzyBeetle extends Enemigo{
	
	private int vidasBuzzyBeetle;	
	private EstadoBuzzyBeetle MiEstado;
	
	public BuzzyBeetle(Sprite sprite, int x, int y,int ancho, int alto,FabricaDeSprite fabricaSpriteRecibida) {
		super(sprite, x, y, ancho, alto);
		vidasBuzzyBeetle = 2;
		fabricaSprite = fabricaSpriteRecibida;
		MiEstado = new BuzzyBeetleNormal(this);
		controladorDeMovimientoEnemigo.setVelocidad(1,1);
	}

	public void setEstado(EstadoBuzzyBeetle estado){
		MiEstado = estado;
	}


	public void accept(VisitorPersonaje visitor, DireccionColision direccion) {
		visitor.visitarBuzzyBeetle(this,direccion);
	}
	
//	public int getVidas() {
//		return vidasBuzzyBeetle;
//	}
//
//	public void PerderUnaVida() {
//			vidasBuzzyBeetle--;
//			MiEstado = new BuzzyBeetleEstadoCaparazon(this);
//			spriteEntidad = fabricaSprite.getBuzzyBeetleModoCaparazon();
//		
//	}
	
	public EstadoBuzzyBeetle getEstado() {
		return MiEstado;
	}
	
	public void notificarObserver() {
		super.notificarObserver();
	}
	
	
	public void cambiarOrientacion() {
		MiEstado.cambiarOrientacion();
	}
	
	public void recibirUnGolpe() {
		MiEstado.recibioUnGolpe();
	}

	
	public void moverEntidad() {
		controladorDeMovimientoEnemigo.mover();
		controladorDeMovimientoEnemigo.aplicarGravedad();
	}


}
