package Estados;

import Entidades.BuzzyBeetle;
import Fabricas.Sprite;

public class BBEstadoCaparazon extends EstadoBuzzyBeetle {
	public BBEstadoCaparazon(BuzzyBeetle buzzybeetle) {
		super(buzzybeetle);
		buzzybeetle.setSprite(buzzybeetle.getFabricaSpriteBB().getBuzzyBeetleModoCaparazon());
	}

	public void cambiarOrientacion() {
		Sprite sprite = buzzybeetle.getSprite();
	//	if(koopatroopa.getControladorDeMovimientoEnemigo().getVelocidadHorizontal() ) {
			sprite = buzzybeetle.getFabricaSpriteBB().getBuzzyBeetleModoCaparazon();
	//    }
		buzzybeetle.setSprite(sprite);
		buzzybeetle.notificarObserver();
		
	}
}
