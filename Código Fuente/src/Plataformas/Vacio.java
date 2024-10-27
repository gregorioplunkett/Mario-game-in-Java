package Plataformas;
import Logica.HitBox;
import Logica.VisitorPersonaje;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;
public class Vacio extends Plataforma {
    
    public Vacio(Sprite sprite, int x, int y,int ancho,int alto){
        super(sprite, x,y, ancho, alto);
    }

    
    public boolean hayColision(HitBox hb) {
        // En este caso, si hay colisión con Mario, no detendría su caída
        return false;  
    }
    
	public void accept(VisitorPersonaje visitor, DireccionColision direccion) {
		visitor.visitarVacio(this,direccion);
	}


	public boolean EstaRoto() {

		return false;
	}


}
