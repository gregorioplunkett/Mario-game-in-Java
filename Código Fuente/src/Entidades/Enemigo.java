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
	
	protected boolean fuegolpeado = false;

	
	public Enemigo(Sprite sprite, int x, int y,int ancho, int alto) {
		super(sprite, x, y,ancho,alto);
		
	    controladorDeMovimientoEnemigo = new MovimientoEntidad(0,0,this.miHitbox);
	}
	
	//////////////////////////////////////////////////////////////////////////
	//metodo provisiorio que habria que cambiar a futuro
	public void setFondo(JLabel fondoRecibido) {
		miFondo = fondoRecibido;
	}
	
	public int getvidas() {
		return vidas;
	}
	
	public JLabel getFondo() { 
		return miFondo;
	}
	
	public boolean esGolpeadoDesdeArriba() {
		return fuegolpeado;
	}
		
	public void fueGolpeadoDesdeArriba() {
		fuegolpeado = true;

	}
	
	public void reiniciarGolpeoArriba() {
		fuegolpeado = false;
	}
	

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
    
    public abstract void cambiarOrientacion();
    
    public abstract boolean estaVivo();

}
