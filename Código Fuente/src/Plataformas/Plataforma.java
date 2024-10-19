package Plataformas;


import Logica.HitBox;
import Logica.ObjetoColisionable;
import Fabricas.Sprite;

public abstract class Plataforma implements ObjetoColisionable{
	protected HitBox hitbox;
	protected int Ancho;
	protected int Largo;
	protected int X;
	protected int Y;
	protected Sprite MiSprite;
	boolean PuedenRomperme;
	

	public Plataforma(Sprite sprite, int x, int y){
		X = x;
		Y = y;
		MiSprite = sprite;
	}	
	
	public boolean hayColision(HitBox hb){
		return true;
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
	
	public boolean  PuedenRomperme() {
		
		return PuedenRomperme;
	}
	
    public abstract boolean EstaRoto();
}
