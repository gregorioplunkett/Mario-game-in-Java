package Entidades;

import Logica.HitBox;
import Vista.EntidadGrafica;
import Vista.ObserverGrafico;
import Fabricas.Sprite;
import Logica.HitBox;

public abstract class Entidad extends EntidadGrafica{
	protected HitBox hitbox;
	protected int X;
	protected int Y;

	
	public Entidad(Sprite sprite,int x, int y) {
		spriteEntidad = sprite;
		this.X = x;
		this.Y = y;
	}
	
	public int getX() {
		return X;
	}
	public int getY() {
		return Y;
	}
	
	public int getAncho() {
		return spriteEntidad.getAncho();
	}
	
	public int getAlto() {
		return spriteEntidad.getAltura();
	}
	
}
