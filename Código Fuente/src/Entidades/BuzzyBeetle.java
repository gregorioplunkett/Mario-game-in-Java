package Entidades;

import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Estados.BuzzyBeetleNormal;
import Estados.EstadoBuzzyBeetle;


public class BuzzyBeetle extends Enemigo{
	
	private EstadoBuzzyBeetle MiEstado;
	
	public BuzzyBeetle(Sprite sprite, int x, int y,FabricaDeSprite fabricaSpriteRecibida) {
		super(sprite, x, y, 32,32);
		fabricaSprite = fabricaSpriteRecibida;
		controladorDeMovimientoEnemigo.setVelocidad(-1,1);
		MiEstado = new BuzzyBeetleNormal(this,-1);
	}

	public void setEstado(EstadoBuzzyBeetle estado){
		MiEstado = estado;
	}


	public void accept(VisitorPersonaje visitor, DireccionColision direccion) {
		visitor.visitarBuzzyBeetle(this,direccion);
	}
	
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
