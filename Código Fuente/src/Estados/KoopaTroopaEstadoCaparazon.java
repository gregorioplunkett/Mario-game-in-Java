package Estados;

import Entidades.KoopaTroopa;
import Fabricas.Sprite;

public class KoopaTroopaEstadoCaparazon extends EstadoKoopaTroopa{
	
	public KoopaTroopaEstadoCaparazon(KoopaTroopa koopatroopa) {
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

	public void recibioUnGolpe() {
		//System.out.println("se muere");
		koopatroopa.morir();
	}

}
