package Plataformas;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Entidades.PiranhaPlant;
import Fabricas.Sprite;
import Logica.HitBox;
import Logica.VisitorPersonaje;

public class Tuberia extends Plataforma{
	private PiranhaPlant miPiranha;
	boolean tengoPiranha;

	public Tuberia(Sprite sprite, int x, int y,int ancho,int alto, PiranhaPlant piranhaPlantAsociada) {
		super(sprite,x,y,ancho,alto);
		miPiranha = piranhaPlantAsociada;
		puedenRomperme = false;
	}

	public boolean tengoPiranha(){
		return miPiranha != null;
	}
	
	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarTuberia(this,direccion);
	}

	public boolean estaRoto() {
		return false;
	}
}
