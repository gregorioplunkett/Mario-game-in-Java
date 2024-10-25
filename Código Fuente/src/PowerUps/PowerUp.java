package PowerUps;

import Logica.HitBox;
import Logica.ObjetoColisionable;
import Vista.EntidadGrafica;
import Vista.ObserverGrafico;

import javax.swing.JLabel;

import Fabricas.Sprite;

public abstract class PowerUp extends EntidadGrafica implements ObjetoColisionable{
    //protected int X;
    //protected int Y;
    protected boolean Usado ;
    protected boolean visible;
    protected ObserverGrafico MiObserver;
    protected JLabel miFondo;

    public PowerUp(Sprite sprite, int x, int y,int ancho,int alto) {
        spriteEntidad = sprite;
        miHitbox = new HitBox(x,y,ancho,alto);

    }
    //////////////////////////////////////////////////////////////////////////
    //metodo provisiorio que habria que cambiar a futuro
    public void setFondo(JLabel fondoRecibido) {
        miFondo = fondoRecibido;
    }

    public JLabel getFondo() {
        return miFondo;
    }

    public void desaparecePowerUp() {
        miFondo.remove((ObserverGrafico) observerEntidad);
    }
    ///////////////////////////////////////////

}