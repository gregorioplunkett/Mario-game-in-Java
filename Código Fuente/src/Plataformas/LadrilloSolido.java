package Plataformas;

import Fabricas.Sprite;

import Logica.HitBox;
import Logica.VisitorPersonaje;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public class LadrilloSolido extends BloqueSolido {
	protected boolean estaroto = false;
	
	public LadrilloSolido(Sprite sprite, int x, int y,int ancho, int alto){
		super(sprite,x,y,ancho,alto);
		PuedenRomperme = true;
	}

    public void Destruirse(){
    	estaroto = true;
    }
    
    public boolean EstaRoto() {
    	return estaroto;
    }
    
	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarLadrilloSolido(this,direccion);
	}
}
