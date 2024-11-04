package Plataformas;

import javax.swing.JLabel;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;


public class LadrilloSolido extends BloqueSolido {
	
	public LadrilloSolido(Sprite sprite, int x, int y,int ancho, int alto){
		super(sprite,x,y,ancho,alto);
	}
    
	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarLadrilloSolido(this,direccion);
	}
	
	
	public JLabel getFondo() {
		return miFondo;
	}

	
	public void notificarobserver() {
		super.notificarObserver();
	}
}
