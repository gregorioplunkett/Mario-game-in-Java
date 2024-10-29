package Vista;

import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;
import Logica.HitBox;
import Logica.Mapa;

public abstract class  EntidadGrafica {
	
	protected Sprite spriteEntidad;
	protected ObserverGrafico observerEntidad;
	protected HitBox miHitbox;
	protected FabricaDeSprite fabricaSprite;
	protected Mapa miMapa;
	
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
		return spriteEntidad.getAncho();
	}
	
	public int getAlto() {
		return spriteEntidad.getAlto();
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
	
	public void setMapa(Mapa mapaRecibido) {
		miMapa = mapaRecibido;
	}
	
	public Mapa getMapa() {
		return miMapa;
	}
}
