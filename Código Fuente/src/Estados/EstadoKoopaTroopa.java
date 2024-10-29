package Estados;

import Entidades.KoopaTroopa;

public abstract class EstadoKoopaTroopa {
	protected KoopaTroopa miKoopatroopa;
	protected boolean debeMorir = false;
	
	public EstadoKoopaTroopa(KoopaTroopa koopatroopa) {
		miKoopatroopa = koopatroopa;
	}
	
	public abstract void recibioUnGolpe();
	
	public abstract void cambiarOrientacion();
	
	public abstract boolean debeMorir();
	
}
