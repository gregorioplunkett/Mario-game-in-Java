package Plataformas;

import Entidades.PiranhaPlant;
import Fabricas.Sprite;
import Logica.HitBox;

public class Tuberia extends Plataforma{
	private PiranhaPlant MiPiranha;
	boolean TengoPiranha;

	public Tuberia(HitBox hb, int an, int la, int x, int y, Sprite spr, boolean puedenRomperme, PiranhaPlant piranhaPlantAsociada) {
		super(hb, an, la, x, y, spr, puedenRomperme);
		MiPiranha = piranhaPlantAsociada;
	}

	public boolean TengoPiranha(){
		return MiPiranha != null;
	}
}
