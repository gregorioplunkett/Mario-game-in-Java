package Entidades;

import Logica.HitBox;
import Vista.EntidadGrafica;
import Vista.ObserverGrafico;
import Fabricas.Sprite;
import Logica.HitBox;

public abstract class Entidad extends EntidadGrafica{
	
	public Entidad(Sprite sprite,int x, int y,int ancho, int alto) {
		spriteEntidad = sprite;
		miHitbox = new HitBox(x,y,ancho,alto);
	}
	  
	public abstract void moverEntidad();
	
}
