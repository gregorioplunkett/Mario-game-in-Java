package Entidades;

import javax.swing.JLabel;

import Fabricas.Sprite;
import Vista.MovimientoEntidad;

public class BolaDeFuego extends Entidad {
	
	private MovimientoEntidad MovimientoBolaDeFuego;
	private JLabel miFondo;
	
	public BolaDeFuego(Sprite SpriteBolaDeFuego,int PosicionX, int PosicionY,int ancho, int alto) {
		super(SpriteBolaDeFuego, PosicionX, PosicionY,ancho,alto);
		
		MovimientoBolaDeFuego = new MovimientoEntidad(0,0,this.miHitbox);
	}
	
	public MovimientoEntidad getMovimientoDeBolaDeFuego() {
		return MovimientoBolaDeFuego;
	}
	
	
	//////////////////////////Reveer//////////////////////////////
	
	public MovimientoEntidad getMovimientoBolaDeFuego() {
		return MovimientoBolaDeFuego;
	}
	
	public void setFondo(JLabel FondoRecibido) {
		miFondo = FondoRecibido;
	}
	
	public JLabel getFondo() {
		return miFondo;
	}
}
