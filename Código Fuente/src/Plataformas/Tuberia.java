package Plataformas;

import Entidades.PiranhaPlant;
import Fabricas.Sprite;
import Logica.HitBox;

public class Tuberia extends Plataforma{
	private PiranhaPlant MiPiranha;
	boolean TengoPiranha;

	public Tuberia(Sprite sprite, int x, int y, PiranhaPlant piranhaPlantAsociada) {
		super(sprite,x,y);
		MiPiranha = piranhaPlantAsociada;
	}

	public boolean TengoPiranha(){
		return MiPiranha != null;
	}
}
