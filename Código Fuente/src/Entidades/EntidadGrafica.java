package Entidades;

import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;
import Logica.HitBox;
import Vista.ObserverGrafico;

public abstract class  EntidadGrafica {
	
	protected Sprite spriteEntidad;
	protected ObserverGrafico observerEntidad;
	protected HitBox miHitbox;
	protected FabricaDeSprite fabricaSprite;
	
	public Sprite getSprite() {
		return spriteEntidad;
	}
	
	public FabricaDeSprite getFabricaSprite() {
		return fabricaSprite; 
	} 
	
	public void notificarObserver() {
		observerEntidad.actualizar();
	} 
	
	public void setObserver(ObserverGrafico observerRecibido) {
		observerEntidad = observerRecibido;
	}
	
	public ObserverGrafico getObserver() {
		return observerEntidad;
	}
	
	public int getX() {
		return miHitbox.getPosX();
	}
	
	public int getY() {
		return miHitbox.getPosY();
	}
	
	public int getAncho() {
		return miHitbox.getAncho();
	}
	
	public int getAlto() {
		return miHitbox.getAlto();
	}
	
	public void setPosX(int x) {
		miHitbox.setPosX(x);
	}
	
	public void setPosY(int y) {
		miHitbox.setPosY(y);
	}
	
	public void setAncho(int ancho) {
		miHitbox.setAncho(ancho);
	}
	
	public void setAlto(int alto) {
		miHitbox.setAlto(alto);
	}
	
	public HitBox getHitBox() {
		return miHitbox;
	}
	
	public void setSprite(Sprite spriteRecibido) {
		spriteEntidad = spriteRecibido;
	}
	
}
