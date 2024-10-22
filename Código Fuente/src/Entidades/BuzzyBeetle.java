package Entidades;

import Estados.EstadoBuzzyBeetle;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Estados.BBCaparazonEnMovimiento;	
import Estados.BBEstadoCaparazon;
import Estados.BBNormal;

public class BuzzyBeetle extends Enemigo{
	
	private int vidasBB;
	
	private EstadoBuzzyBeetle MiEstado;
	
	public BuzzyBeetle(Sprite sprite, int x, int y,int ancho, int alto ,int PuntosAsociados) {
		super(sprite, x, y,ancho,alto ,PuntosAsociados);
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
		if (vidasBB == 2) {
			vidasBB--;
			MiEstado = new BBEstadoCaparazon(this);
		}
		
	}
	
	public void notificarObserver() {
		super.notificarObserver();
	}
	
}
