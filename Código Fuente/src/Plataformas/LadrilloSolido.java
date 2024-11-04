package Plataformas;

import javax.swing.JLabel;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;


public class LadrilloSolido extends BloqueSolido {
	
	public LadrilloSolido(Sprite spriteLadrilloSolido, int x, int y, int ancho, int alto){
		super(spriteLadrilloSolido, x, y, ancho, alto);
	}
    
	public void accept(VisitorPersonaje visitor,DireccionColision direccionDeColision) {
		visitor.visitarLadrilloSolido(this ,direccionDeColision);
	}
	
}
