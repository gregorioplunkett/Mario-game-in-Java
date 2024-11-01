package Plataformas;


import Logica.HitBox;
import Logica.ObjetoColisionable;
import Vista.EntidadGrafica;
import Vista.ObserverGrafico;

import javax.swing.JLabel;

import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;

public abstract class Plataforma extends EntidadGrafica implements ObjetoColisionable{
    protected ObserverGrafico observer;
    protected JLabel miFondo;

    public Plataforma(Sprite sprite, int x, int y,int ancho, int alto){
        spriteEntidad = sprite;
        miHitbox = new HitBox(x,y,ancho,alto);
    } 

    public Sprite getSprite() {
        return spriteEntidad;
    }

    public FabricaDeSprite getFabricaSprite() {
        return fabricaSprite; 
    }

}
