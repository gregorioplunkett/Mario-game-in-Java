package Estados;

import Entidades.KoopaTroopa;
import Fabricas.Sprite;

public class KTEstadoCaparazon extends EstadoKoopaTroopa{
	
	public KTEstadoCaparazon(KoopaTroopa koopatroopa) {
		super(koopatroopa);
		koopatroopa.setSprite(koopatroopa.getFabricaSprite().getKoopaTroopaModoCaparazon());
		koopatroopa.notificarObserver();

	}

	public void cambiarOrientacion() {
		Sprite sprite = koopatroopa.getSprite();
		if(koopatroopa.getControladorDeMovimientoEnemigo().getVelocidadHorizontal() == 0) {
			sprite = koopatroopa.getFabricaSprite().getPersonajeJugableSuperOrientacionAderecha();
	    }
		koopatroopa.setSprite(sprite);
		koopatroopa.notificarObserver();
	}

}
