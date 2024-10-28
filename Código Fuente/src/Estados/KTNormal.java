package Estados;

import Entidades.KoopaTroopa;

public class KTNormal extends EstadoKoopaTroopa{
	
	public KTNormal(KoopaTroopa koopatroopa) {
		super(koopatroopa);
		//koopatroopa.setSprite(koopatroopa.getFabricaSprite().getKoopaTroopaCaminandoAderecha());
	}

	@Override
	public void cambiarOrientacion() {
		// TODO Auto-generated method stub
		
	}
	
	public void recibioUnGolpe() {
		koopatroopa.SetEstado(new KoopaTroopaEstadoCaparazon(koopatroopa));
	}

	
	public boolean DebeMorir() {
		return false;
	}

}
