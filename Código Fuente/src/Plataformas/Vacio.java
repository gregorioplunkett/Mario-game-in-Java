package Plataformas;

import Logica.Hitbox;
import Logica.VisitorPersonaje;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;

public class Vacio extends Plataforma {
    
    public Vacio(Sprite sprite, int x, int y,int ancho,int alto){
        super(null, x,y, ancho, alto);
    }
  
    public boolean hayColision(Hitbox hb) {
        // En este caso, si hay colisión con Mario, no detendría su caída
        return false;  
    }
    
	public void accept(VisitorPersonaje visitor, DireccionColision direccion) {
		visitor.visitarVacio(this,direccion);
	}

	public boolean estaRoto() {
		return false;
	}


}
