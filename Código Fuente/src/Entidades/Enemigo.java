package Entidades;
import javax.swing.JLabel;

import Fabricas.Sprite;
import Logica.Mapa;
import Logica.ObjetoColisionable;
import Vista.MovimientoEntidad;
import Vista.ObserverGrafico;


public abstract class Enemigo extends Entidad implements ObjetoColisionable{

    protected MovimientoEntidad controladorDeMovimientoEnemigo;
    protected JLabel miFondo;
    protected boolean estaVivo;

    public Enemigo(Sprite sprite, int x, int y,int ancho, int alto) {
        super(sprite, x, y,ancho,alto);
        controladorDeMovimientoEnemigo = new MovimientoEntidad(-1,0,this.miHitbox);
        estaVivo = true;
    } 

    //////////////////////////////////////////////////////////////////////////
    //metodo provisiorio que habria que cambiar a futuro
    public void setFondo(JLabel fondoRecibido) {
        miFondo = fondoRecibido; 
    }

    public JLabel getFondo() { 
        return miFondo;
    }

    public void morir() {
      //  miFondo.remove((ObserverGrafico) observerEntidad);
      //  miMapa.getEnemigos().remove(this);
    	estaVivo = false;
    	miMapa.QuitarEnemigo(this);

    }
    /////////////////////// ////////////////////////////////////////////////
    public void notificarObserver() {
        super.notificarObserver();
    }

    public MovimientoEntidad getControladorDeMovimientoEnemigo() {
        return controladorDeMovimientoEnemigo;
    }

    public abstract void cambiarOrientacion();
    
    public void setEstadoVivo(boolean estadovivo) {
    	estaVivo = estadovivo;
    }
    
    public boolean getEstadoVivo() {
    	return estaVivo;
    }
    


}