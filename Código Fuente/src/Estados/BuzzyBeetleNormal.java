package Estados;

import Entidades.BuzzyBeetle;

public class BuzzyBeetleNormal extends EstadoBuzzyBeetle {
	public BuzzyBeetleNormal(BuzzyBeetle buzzybeetle) {
		super(buzzybeetle);
		buzzybeetle.setSprite(buzzybeetle.getFabricaSprite().getBuzzyBeetleCaminandoAizquierda());
		buzzybeetle.getControladorDeMovimientoEnemigo().setVelocidadHorizontal(1);
	}
 
	public void cambiarOrientacion() {
	}
	
	public void recibioUnGolpe() {
		buzzyBeetle.setEstado(new BuzzyBeetleEstadoCaparazon(buzzyBeetle));
	}
	
	public void volverAEstadoNormal() {
	}

	public boolean DebeMorir() {
		return false;
	}
}
