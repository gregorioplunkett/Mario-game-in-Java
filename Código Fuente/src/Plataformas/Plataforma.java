package Plataformas;


import Logica.HitBox;
import Logica.ObjetoColisionable;
import Vista.ObserverGrafico;

import javax.swing.JLabel;

import Entidades.EntidadGrafica;
import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;

public abstract class Plataforma extends EntidadGrafica implements ObjetoColisionable{
    protected ObserverGrafico observer;

    public Plataforma(Sprite spriteDePlataforma, int x, int y, int ancho, int alto){
        spriteEntidad = spriteDePlataforma;
        miHitbox = new HitBox(x, y, ancho, alto);
    } 

    public Sprite getSprite() {
        return spriteEntidad;
    }

    public FabricaDeSprite getFabricaSprite() {
        return fabricaSprite; 
    }

}
