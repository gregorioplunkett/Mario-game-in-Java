package Estados;

import Entidades.KoopaTroopa;

public class KoopaTroopaEstadoNormal extends EstadoKoopaTroopa{
	
	public KoopaTroopaEstadoNormal(KoopaTroopa koopatroopa) {
		super(koopatroopa);
		//koopatroopa.setSprite(koopatroopa.getFabricaSprite().getKoopaTroopaCaminandoAderecha());
	}

	public void cambiarOrientacion() {
		
		if(miKoopatroopa.getControladorDeMovimientoEnemigo().getVelocidadHorizontal() < 0) 
			miKoopatroopa.setSprite(miKoopatroopa.getFabricaSprite().getKoopaTroopaCaminandoAizquierda());
		else
			miKoopatroopa.setSprite(miKoopatroopa.getFabricaSprite().getKoopaTroopaCaminandoAderecha());
	}
	
	
	public void recibioUnGolpe() {
		miKoopatroopa.SetEstado(new KoopaTroopaEstadoCaparazon(miKoopatroopa));
	}

	
	public boolean debeMorir() {
		return false;
	}

}
