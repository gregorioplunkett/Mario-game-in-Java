package Estados;

import Entidades.KoopaTroopa;

public class KoopaTroopaEstadoNormal extends EstadoKoopaTroopa{
	
	public KoopaTroopaEstadoNormal(KoopaTroopa koopatroopa) {
		super(koopatroopa);
		//koopatroopa.setSprite(koopatroopa.getFabricaSprite().getKoopaTroopaCaminandoAderecha());
	}

	public void cambiarOrientacion() {
		
	}
	
	public void recibioUnGolpe() {
		koopatroopa.SetEstado(new KoopaTroopaEstadoCaparazon(koopatroopa));
	}

	
	public boolean debeMorir() {
		return false;
	}

}
