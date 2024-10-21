package Vista;

import Fabricas.Sprite;
public abstract class  EntidadGrafica {
	
	protected Sprite spriteEntidad;
	protected Observer observerEntidad;
	
	public Sprite getSprite() {
		return spriteEntidad;
	}
	
	public void notificarObserver() {
		observerEntidad.actualizar();
	}
	
	public void setObserver(Observer observerRecibido) {
		observerEntidad = observerRecibido;
	}
	
	public Observer getObserver() {
		return observerEntidad;
	}
	
}
