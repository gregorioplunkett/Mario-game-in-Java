package Plataformas;
import Logica.HitBox;
import Logica.VisitorPersonaje;
import Fabricas.Sprite;
public class Vacio extends Plataforma {
    
    public Vacio(Sprite sprite, int x, int y){
        super(sprite, x,y);
    }

    
    public boolean hayColision(HitBox hb) {
        // En este caso, si hay colisión con Mario, no detendría su caída
        return false;  
    }
    
	public void accept(VisitorPersonaje visitor, String direccion) {
		visitor.visitarVacio(this,direccion);
	}


	public boolean EstaRoto() {

		return false;
	}


}
