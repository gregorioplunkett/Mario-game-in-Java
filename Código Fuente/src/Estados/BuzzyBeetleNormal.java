package Estados;

import Entidades.BuzzyBeetle;

public class BuzzyBeetleNormal extends EstadoBuzzyBeetle {
	
	public BuzzyBeetleNormal(BuzzyBeetle buzzybeetleRecibido) {
		super(buzzybeetleRecibido);
		miBuzzyBeetle.setSprite(buzzybeetleRecibido.getFabricaSprite().getBuzzyBeetleCaminandoAizquierda());
		miBuzzyBeetle.getControladorDeMovimientoEnemigo().setVelocidadHorizontal(1);
	} 
 
	public void cambiarOrientacion() {
		if(miBuzzyBeetle.getControladorDeMovimientoEnemigo().getVelocidadHorizontal() < 0) 
			miBuzzyBeetle.setSprite(miBuzzyBeetle.getFabricaSprite().getBuzzyBeetleCaminandoAizquierda());
		else
			miBuzzyBeetle.setSprite(miBuzzyBeetle.getFabricaSprite().getBuzzyBeetleCaminandoADerecha());
	} 
	
	public void recibioUnGolpe() {
		miBuzzyBeetle.setEstado(new BuzzyBeetleEstadoCaparazon(miBuzzyBeetle));
	}
	
	public void volverAEstadoNormal() {
	}

	public boolean DebeMorir() {
		return false;
	}
}
