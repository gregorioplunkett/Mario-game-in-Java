package Estados;

import Entidades.KoopaTroopa;
import Fabricas.Sprite;

public class KTEstadoCaparazon extends EstadoKoopaTroopa{
	
	public KTEstadoCaparazon(KoopaTroopa koopatroopa) {
		super(koopatroopa);
		koopatroopa.setSprite(koopatroopa.getFabricaSpriteKT().getKoopaTroopaModoCaparazon());
		}

	public void cambiarOrientacion() {
		Sprite sprite = koopatroopa.getSprite();
	//	if(koopatroopa.getControladorDeMovimientoEnemigo().getVelocidadHorizontal() ) {
			sprite = koopatroopa.getFabricaSpriteKT().getKoopaTroopaModoCaparazon();
	//    }
		koopatroopa.setSprite(sprite);
		koopatroopa.notificarObserver();
	}

}
