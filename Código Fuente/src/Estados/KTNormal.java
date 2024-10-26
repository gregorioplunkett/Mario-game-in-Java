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
		//System.out.println("se cambia de estado");
		koopatroopa.SetEstado(new KoopaTroopaEstadoCaparazon(koopatroopa));
	}

}
