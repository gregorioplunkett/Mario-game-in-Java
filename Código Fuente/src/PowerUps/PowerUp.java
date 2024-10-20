package PowerUps;

import Logica.HitBox;
import Logica.ObjetoColisionable;
import Vista.EntidadGrafica;
import Vista.ObserverGrafico;
import Fabricas.Sprite;

public abstract class PowerUp extends EntidadGrafica implements ObjetoColisionable{
	protected HitBox hitbox;
	protected int X;
	protected int Y;
	protected Sprite MiSprite;
	protected boolean Usado = false;
	protected ObserverGrafico MiObserver;

	public PowerUp(Sprite sprite, int x, int y) {
		MiSprite = sprite;
		X = x;
		Y = y;
	}
	
	public int getX() {
		return X;
	}
	public int getY() {
		return Y;
	}
	
	public int getAncho() {
		return MiSprite.getAncho();
	}
	
	public int getAlto() {
		return MiSprite.getAltura();
	}
	
	public void usarPowerUp() {
		Usado = true;
	}
	
	public boolean FueUsado() {
		return Usado;		
	}

}
