package Estados;

import Entidades.BuzzyBeetle;

public class BuzzyBeetleNormal extends EstadoBuzzyBeetle {
	
	public BuzzyBeetleNormal(BuzzyBeetle buzzybeetleRecibido) {
		super(buzzybeetleRecibido);
		miBuzzyBeetle.setSprite(buzzybeetleRecibido.getFabricaSprite().getBuzzyBeetleCaminandoAizquierda());
		miBuzzyBeetle.getControladorDeMovimientoEnemigo().setVelocidadHorizontal(1);
	} 
 
	public void cambiarOrientacion() {
//		if(miBuzzyBeetle.getControladorDeMovimientoEnemigo().getControladorDeColisiones().hayColisionConPlataformas(miBuzzyBeetle.getX(),miBuzzyBeetle.getY(), miBuzzyBeetle.getAncho(), miBuzzyBeetle.getAlto())) {
//			miBuzzyBeetle.setSprite(miBuzzyBeetle.getFabricaSprite().getBuzzyBeetleCaminandoADerecha());
//		}
//		else
//			miBuzzyBeetle.setSprite(miBuzzyBeetle.getFabricaSprite().getBuzzyBeetleCaminandoAizquierda());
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
