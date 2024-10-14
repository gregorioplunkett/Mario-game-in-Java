package Plataformas;

import Entidades.PiranhaPlant;
import Fabricas.Sprite;
import Logica.HitBox;

public class Tuberia extends Plataforma{
	public Tuberia(HitBox hb, int an, int la, int x, int y, Sprite spr, boolean puedenRomperme) {
		super(hb, an, la, x, y, spr, puedenRomperme);
		// TODO Auto-generated constructor stub
	}

	private PiranhaPlant MiPiranha;
}
