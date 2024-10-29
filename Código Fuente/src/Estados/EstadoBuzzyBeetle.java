package Estados;

import Entidades.BuzzyBeetle;


public abstract class EstadoBuzzyBeetle{
	protected BuzzyBeetle miBuzzyBeetle;
	
	protected boolean DebeMorir = false;
	
	public EstadoBuzzyBeetle(BuzzyBeetle buzzyBeetleRecibido) {
		miBuzzyBeetle = buzzyBeetleRecibido;
	}

	public abstract void cambiarOrientacion();
	public abstract void recibioUnGolpe();
	public abstract void volverAEstadoNormal();
	public abstract boolean DebeMorir();
}
