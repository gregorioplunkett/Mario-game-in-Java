package Entidades;
import javax.swing.JLabel;

import Fabricas.Sprite;
import Logica.Mapa;
import Logica.ObjetoColisionable;
import Vista.MovimientoEntidad;
import Vista.ObserverGrafico;


public abstract class Enemigo extends Entidad implements ObjetoColisionable{

    protected MovimientoEntidad controladorDeMovimientoEnemigo;
    protected boolean estaVivo;

    public Enemigo(Sprite sprite, int x, int y,int ancho, int alto) {
        super(sprite, x, y,ancho,alto);
        controladorDeMovimientoEnemigo = new MovimientoEntidad(-1,0,this.miHitbox);
        estaVivo = true;
    } 

    public void notificarObserver() {
        super.notificarObserver();
    }

    public MovimientoEntidad getControladorDeMovimientoEnemigo() {
        return controladorDeMovimientoEnemigo;
    }

    public abstract void cambiarOrientacion();
    
    /*public void setEstadoVivo(boolean estadovivo) {
    	estaVivo = estadovivo;
    }**/
    
    public boolean estaVivo() {
    	return estaVivo;
    }
    
    public void morir() {
    	estaVivo = false;
    }

}