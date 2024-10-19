package Vista;

import Fabricas.Sprite;
public interface EntidadGrafica {

	
	public Sprite getSprite();
	
	public void notificarObserver();		//toda entidad grafica posee observadores, y cada vez que esta es modificada notifica a
											//los observers para actualizarlos

}
