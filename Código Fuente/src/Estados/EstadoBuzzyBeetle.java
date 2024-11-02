package Estados;

import Entidades.BuzzyBeetle;


public abstract class EstadoBuzzyBeetle{
	protected BuzzyBeetle miBuzzyBeetle;
	protected boolean debeMorir = false;

	public EstadoBuzzyBeetle(BuzzyBeetle buzzyBeetleRecibido) {
		miBuzzyBeetle = buzzyBeetleRecibido;
	}

	public abstract void cambiarOrientacion();
	public abstract void recibioUnGolpe();
	public abstract boolean DebeMorir();
	
}
