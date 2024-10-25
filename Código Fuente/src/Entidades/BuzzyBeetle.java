package Entidades;

import Estados.EstadoBuzzyBeetle;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Estados.BBEstadoCaparazon;
import Estados.BBNormal;

public class BuzzyBeetle extends Enemigo{
	
	private int vidasBB;
	private boolean perdiovida = false;
	
	private EstadoBuzzyBeetle MiEstado;
	
	public BuzzyBeetle(Sprite sprite, int x, int y,int ancho, int alto) {
		super(sprite, x, y,ancho,alto );
		this.MiEstado = new BBNormal(this);
		vidasBB = 3;
		
	}


	public void setEstado(EstadoBuzzyBeetle estado){
		MiEstado = estado;
	}


	public void accept(VisitorPersonaje visitor, DireccionColision direccion) {
		visitor.visitarBuzzyBeetle(this,direccion);
	}
	
	public int getVidasBB() {
		return vidasBB;
	}

	public void PerderUnaVida() {
			vidasBB--;
			perdiovida = true;
			MiEstado = new BBEstadoCaparazon(this);
		
	}
	
	public boolean perdioVida() {

		return perdiovida;
	}
	
	public void notificarObserver() {
		super.notificarObserver();
	}
	
	
	public void cambiarOrientacion() {
		MiEstado.cambiarOrientacion();
	}


	public boolean estaVivo() {
		boolean vivo = false;
		if (vidasBB>0)
			vivo = true;
		return vivo;
	}
}
