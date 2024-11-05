package Entidades;

import Fabricas.Sprite;
import Logica.ObjetoColisionable;
import Vista.MovimientoEntidad;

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
    
    public boolean estaVivo() {
    	return estaVivo;
    }
    
    public void morir() {
    	estaVivo = false;
    }
    
    public abstract void cambiarOrientacion();
    

}