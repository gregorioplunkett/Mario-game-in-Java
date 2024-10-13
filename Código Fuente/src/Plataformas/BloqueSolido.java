package Plataformas;

import Fabricas.Sprite;
import Logica.HitBox;

public class BloqueSolido extends Plataforma {
	protected boolean PuedenRomperme;

	public BloqueSolido(HitBox hb, int an, int la, int x, int y, Sprite spr, boolean puedenRomperme){
		super(hb, an, la, x, y, spr, puedenRomperme);
	}
	
}
