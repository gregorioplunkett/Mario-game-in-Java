package PowerUps;

import Logica.HitBox;
import Logica.ObjetoColisionable;
import Fabricas.Sprite;

public abstract class PowerUp implements ObjetoColisionable{
	protected HitBox hitbox;
	protected int X;
	protected int Y;
	protected Sprite MiSprite;
	protected boolean Usado = false;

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
}
