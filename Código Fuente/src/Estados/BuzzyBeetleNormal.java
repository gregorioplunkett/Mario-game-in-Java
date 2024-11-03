package Estados;

import Entidades.BuzzyBeetle;

public class BuzzyBeetleNormal extends EstadoBuzzyBeetle {
	
	public BuzzyBeetleNormal(BuzzyBeetle buzzybeetleRecibido, int velocidadAnterior) {
		super(buzzybeetleRecibido);
		miBuzzyBeetle.getControladorDeMovimientoEnemigo().setVelocidadHorizontal(velocidadAnterior);
		cambiarOrientacion();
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
	
	public boolean DebeMorir() {
		return false;
	}
}
