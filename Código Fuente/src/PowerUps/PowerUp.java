package PowerUps;

import Logica.HitBox;
import Logica.ObjetoColisionable;
import Vista.EntidadGrafica;
import Vista.ObserverGrafico;
import Fabricas.Sprite;

public abstract class PowerUp implements ObjetoColisionable, EntidadGrafica{
	protected HitBox hitbox;
	protected int X;
	protected int Y;
	protected Sprite MiSprite;
	protected boolean Usado = false;
	
	protected ObserverGrafico observer;

	public PowerUp(Sprite sprite, int x, int y) {
		MiSprite = sprite;
		X = x;
		Y = y;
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
	
	public void usarPowerUp() {
		Usado = true;
	}
	
	public boolean FueUsado() {
		return Usado;		
	}
	
	
	public void notificarobserver() {
		observer.actualizar();
	}
}
