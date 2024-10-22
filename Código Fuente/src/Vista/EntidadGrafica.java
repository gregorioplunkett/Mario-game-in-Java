package Vista;

import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;
import Logica.HitBox;
public abstract class  EntidadGrafica {
	
	protected Sprite spriteEntidad;
	protected Observer observerEntidad;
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
	
	public void setObserver(Observer observerRecibido) {
		observerEntidad = observerRecibido;
	}
	
	public Observer getObserver() {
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
		System.out.println("se ejecuta"+" "+x);
		miHitbox.setPosX(x);
		System.out.println("se setea"+" "+miHitbox.getPosX());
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
