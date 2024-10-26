package Estados;

import Entidades.KoopaTroopa;

public abstract class EstadoKoopaTroopa {
	protected KoopaTroopa koopatroopa;
	
	public EstadoKoopaTroopa(KoopaTroopa koopatroopa) {
		this.koopatroopa = koopatroopa;
	}
	
	public abstract void recibioUnGolpe();
	
	public abstract void cambiarOrientacion();
}
