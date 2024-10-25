package Entidades;
import javax.swing.JLabel;

import Fabricas.Sprite;
import Logica.ObjetoColisionable;
import Vista.MovimientoEntidad;
import Vista.ObserverGrafico;


public abstract class Enemigo extends Entidad implements ObjetoColisionable{

	protected MovimientoEntidad controladorDeMovimientoEnemigo;
	protected JLabel miFondo;
	protected int vidas;
	
	public Enemigo(Sprite sprite, int x, int y,int ancho, int alto) {
		super(sprite, x, y,ancho,alto);
		
	    controladorDeMovimientoEnemigo = new MovimientoEntidad(0,0,this.miHitbox);
	}
	
	//////////////////////////////////////////////////////////////////////////
	//metodo provisiorio que habria que cambiar a futuro
	public void setFondo(JLabel fondoRecibido) {
		miFondo = fondoRecibido;
	}
	
	public JLabel getFondo() { 
		return miFondo;
	}
	
	public abstract boolean estaVivo();
	
	public abstract boolean perdioVida();
	
	public void morir() {
		miFondo.remove((ObserverGrafico) observerEntidad);
    }
    ///////////////////////////////////////////////////////////////////////
    public void notificarobserver() {
		super.notificarObserver();
	}
    
    public MovimientoEntidad getControladorDeMovimientoEnemigo() {
		return controladorDeMovimientoEnemigo;
	}
    
}
