package Plataformas;


import Logica.HitBox;
import Logica.ObjetoColisionable;
import Vista.EntidadGrafica;
import Vista.ObserverGrafico;

import javax.swing.JLabel;

import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;

public abstract class Plataforma extends EntidadGrafica implements ObjetoColisionable{
    boolean puedenRomperme;
    protected boolean estaRoto = false;
    protected ObserverGrafico observer;
    protected JLabel miFondo;

    public Plataforma(Sprite sprite, int x, int y,int ancho, int alto){
        spriteEntidad = sprite;
        miHitbox = new HitBox(x,y,ancho,alto);
        fabricaSprite = new FabricaDeSprite(spriteEntidad.getRutaDeSprite());
    }

    public boolean hayColision(HitBox hb){
        return true;
    } 

    public Sprite getSprite() {
        return spriteEntidad;
    }

    public FabricaDeSprite getFabricaSprite() {
        return fabricaSprite; 
    }

    public boolean  PuedenRomperme() {
        return puedenRomperme;
    }

    public abstract boolean estaRoto();

    //////////////////////////////////////////////////////////////////////////
    //metodo provisiorio que habria que cambiar a futuro
    public void setFondo(JLabel fondoRecibido) {
        miFondo = fondoRecibido;
    }

    public JLabel getFondo() {
        return miFondo;
    }

    public void desaparecePlataforma() {
    		estaRoto = true;
    		miMapa.EliminarPlataforma(this);
    	    miFondo.remove((ObserverGrafico) observerEntidad);
    }
    ///////////////////////////////////////////
}
