package Estados;

import Entidades.KoopaTroopa;
import Fabricas.Sprite;

public class KoopaTroopaEstadoCaparazon extends EstadoKoopaTroopa{
	
	
	public KoopaTroopaEstadoCaparazon(KoopaTroopa koopatroopa) {
		super(koopatroopa);
		koopatroopa.setSprite(koopatroopa.getFabricaSprite().getKoopaTroopaModoCaparazon());
		koopatroopa.getControladorDeMovimientoEnemigo().setVelocidadHorizontal(0);
		altoDelEstado = 32;
		miKoopatroopa.setAlto(32);
	}
	
	public void cambiarOrientacion() {
		Sprite nuevoSprite = miKoopatroopa.getSprite();
		nuevoSprite = miKoopatroopa.getFabricaSprite().getKoopaTroopaModoCaparazon();
		miKoopatroopa.setSprite(nuevoSprite);
		miKoopatroopa.notificarObserver();
	} 

	public void recibioUnGolpe() {
		miKoopatroopa.morir(); 
	} 
	

}
