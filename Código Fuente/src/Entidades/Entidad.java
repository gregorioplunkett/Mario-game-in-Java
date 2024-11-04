package Entidades;

import Logica.Hitbox;
import Vista.EntidadGrafica;
import Fabricas.Sprite;


public abstract class Entidad extends EntidadGrafica{
	
	public Entidad(Sprite sprite,int x, int y,int ancho, int alto) {
		spriteEntidad = sprite;
		miHitbox = new Hitbox(x,y,ancho,alto);
	}
	  
	public abstract void moverEntidad();
	
}
