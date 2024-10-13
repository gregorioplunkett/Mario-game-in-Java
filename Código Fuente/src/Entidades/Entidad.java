package Entidades;

import Logica.HitBox;
import Fabricas.Sprite;
import Logica.HitBox;

public abstract class Entidad {
	protected HitBox hitbox;
	protected int X;
	protected int Y;
	protected Sprite MiSprite;
	
	public Entidad(Sprite sprite,int x, int y) {
		this.MiSprite = sprite;
		this.X = x;
		this.Y = y;
	}
	
	
	
	
}
