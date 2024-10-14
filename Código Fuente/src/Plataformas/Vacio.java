package Plataformas;
import Logica.HitBox;
import Fabricas.Sprite;
public class Vacio extends Plataforma {
    
    public Vacio(HitBox hb, int an, int la, int x, int y, Sprite spr){
        super(hb, an, la, x, y, spr, false);
    }

    
    public boolean hayColision(HitBox hb) {
        // En este caso, si hay colisión con Mario, no detendría su caída
        return false;  
    }


}
