package Plataformas;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Entidades.PiranhaPlant;

import Fabricas.Sprite;
import Logica.HitBox;
import Logica.VisitorPersonaje;

public class Tuberia extends Plataforma{
	private PiranhaPlant MiPiranha;
	boolean TengoPiranha;

	public Tuberia(Sprite sprite, int x, int y,int ancho,int alto, PiranhaPlant piranhaPlantAsociada) {
		super(sprite,x,y,ancho,alto);
		MiPiranha = piranhaPlantAsociada;
		PuedenRomperme = false;
	}

	public boolean TengoPiranha(){
		return MiPiranha != null;
	}
	
	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarTuberia(this,direccion);
	}

	public boolean EstaRoto() {

		return false;
	}
}
