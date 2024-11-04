package Plataformas;
import Logica.VisitorPersonaje;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;

public class Vacio extends Plataforma {
    
    public Vacio(Sprite sprite, int x, int y,int ancho,int alto){
    	//es nulo el vacio ya que este no va a presentar un sprite
        super(null, x, y, ancho, alto);
    }
    
	public void accept(VisitorPersonaje visitor, DireccionColision direccionDeColision) {
		visitor.visitarVacio(this, direccionDeColision);
	}
	
}
