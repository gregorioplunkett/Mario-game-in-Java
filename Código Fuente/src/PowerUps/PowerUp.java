package PowerUps;

import Logica.HitBox;
import Logica.ObjetoColisionable;
import Vista.ObserverGrafico;
import Entidades.EntidadGrafica;
import Fabricas.Sprite;

public abstract class PowerUp extends EntidadGrafica implements ObjetoColisionable{
	
    protected ObserverGrafico MiObserver;

    public PowerUp(Sprite spriteDePowerUp, int x, int y, int ancho, int alto) {
        spriteEntidad = spriteDePowerUp;
        miHitbox = new HitBox(x, y, ancho, alto);
    }
    
}