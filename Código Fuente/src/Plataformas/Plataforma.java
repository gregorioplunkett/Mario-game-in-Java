package Plataformas;

import Logica.HitBox;
import Fabricas.Sprite;

public abstract class Plataforma {
	protected HitBox hitbox;
	protected int Ancho;
	protected int Largo;
	protected int X;
	protected int Y;
	protected Sprite MiSprite;
	boolean PuedenRomperme;
	

	public Plataforma(HitBox hb, int an, int la, int x, int y, Sprite spr, boolean puedenRomperme){
		hitbox = hb;
		Ancho = an;
		Largo = la;
		X = x;
		Y = y;
		MiSprite = spr;
		this.PuedenRomperme = puedenRomperme;
	}	
	
	public boolean hayColision(HitBox hb){
		return true;		//Incompleto
	}
}
