package PowerUps;

import Logica.HitBox;
import Logica.VisitorEstadosPersonaje;
import Fabricas.Sprite;

public abstract class PowerUp implements VisitorEstadosPersonaje {
	protected HitBox hitbox;
	protected int X;
	protected int Y;
	protected Sprite MiSprite;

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
}
