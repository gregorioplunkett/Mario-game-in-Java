package Entidades;

import Logica.HitBox;
import Vista.EntidadGrafica;
import Vista.ObserverGrafico;
import Fabricas.Sprite;
import Logica.HitBox;

public abstract class Entidad implements EntidadGrafica{
	protected HitBox hitbox;
	protected int X;
	protected int Y;
	protected Sprite MiSprite;
	
	protected ObserverGrafico observer;
	
	public Entidad(Sprite sprite,int x, int y) {
		this.MiSprite = sprite;
		this.X = x;
		this.Y = y;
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
	
	public Sprite obtenerSprite() {
		return MiSprite;
	}
	
	
	
	public void notificarObserver() {
		observer.actualizar();
	}
}
