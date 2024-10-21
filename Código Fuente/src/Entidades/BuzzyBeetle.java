package Entidades;

import Estados.EstadoBuzzyBeetle;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Estados.BBCaparazonEnMovimiento;	
import Estados.BBEstadoCaparazon;
import Estados.BBNormal;

public class BuzzyBeetle extends Enemigo{
	
	private EstadoBuzzyBeetle MiEstado;
	
	public BuzzyBeetle(Sprite sprite, int x, int y,int ancho, int alto ,int PuntosAsociados) {
		super(sprite, x, y,ancho,alto ,PuntosAsociados);
		this.MiEstado = new BBNormal(this);
	}


	public void setEstado(EstadoBuzzyBeetle estado){
		MiEstado = estado;
	}


	public void accept(VisitorPersonaje visitor, String direccion) {
		visitor.visitarBuzzyBeetle(this,direccion);
	}
	
}
