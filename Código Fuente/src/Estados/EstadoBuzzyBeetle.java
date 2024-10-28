package Estados;

import Entidades.BuzzyBeetle;

public abstract class EstadoBuzzyBeetle{
	protected BuzzyBeetle buzzyBeetle;
	
	protected boolean DebeMorir = false;
	
	public EstadoBuzzyBeetle(BuzzyBeetle buzzyBeetle) {
		this.buzzyBeetle = buzzyBeetle;
	}

	public abstract void cambiarOrientacion();
	public abstract void recibioUnGolpe();
	public abstract void volverAEstadoNormal();
	public abstract boolean DebeMorir();
}
