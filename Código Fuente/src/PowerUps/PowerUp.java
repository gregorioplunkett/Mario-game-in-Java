package PowerUps;

import Logica.Hitbox;
import Logica.ObjetoColisionable;
import Vista.EntidadGrafica;
import Vista.ObserverGrafico;

import Fabricas.Sprite;

public abstract class PowerUp extends EntidadGrafica implements ObjetoColisionable{
    protected ObserverGrafico MiObserver;

    public PowerUp(Sprite sprite, int x, int y,int ancho,int alto) {
        spriteEntidad = sprite;
        miHitbox = new Hitbox(x,y,ancho,alto);
    }
  

}