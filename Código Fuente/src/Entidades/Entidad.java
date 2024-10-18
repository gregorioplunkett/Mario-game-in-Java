package Entidades;

import Logica.HitBox;
import Vista.EntidadGrafica;
import Fabricas.Sprite;
import Logica.HitBox;

public abstract class Entidad implements EntidadGrafica{
	protected HitBox hitbox;
	protected int X;
	protected int Y;
	protected Sprite MiSprite;
	
	public Entidad(Sprite sprite,int x, int y) {
		this.MiSprite = sprite;
		this.X = x;
		this.Y = y;
	}
	
	public boolean MeMataron(){
		return true; //falta
	}

	public boolean MeChocaron(HitBox hb1, HitBox hb2){
		return true; //falta
	}
	
	public Sprite getSprite() {
		return MiSprite;
	}
	public int getX() {
		return X;
	}
	public int getY() {
		return Y;
	}
	
	public Sprite obtenerRutaDeImage() {
		return MiSprite;
	}
	
}
