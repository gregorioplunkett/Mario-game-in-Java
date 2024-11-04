package Plataformas;


import Logica.Hitbox;
import Logica.ObjetoColisionable;
import Vista.ObserverGrafico;

import javax.swing.JLabel;

import Entidades.EntidadGrafica;
import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;

public abstract class Plataforma extends EntidadGrafica implements ObjetoColisionable{
    protected ObserverGrafico observer;

    public Plataforma(Sprite sprite, int x, int y,int ancho, int alto){
        spriteEntidad = sprite;
        miHitbox = new Hitbox(x,y,ancho,alto);
    } 

    public Sprite getSprite() {
        return spriteEntidad;
    }

    public FabricaDeSprite getFabricaSprite() {
        return fabricaSprite; 
    }

}
