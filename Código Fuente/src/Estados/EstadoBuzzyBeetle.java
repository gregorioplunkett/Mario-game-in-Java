package Estados;

import Entidades.BuzzyBeetle;

public abstract class EstadoBuzzyBeetle{
	protected BuzzyBeetle buzzyBeetle;
	
	public EstadoBuzzyBeetle(BuzzyBeetle buzzyBeetle) {
		this.buzzyBeetle = buzzyBeetle;
	}

	public abstract void cambiarOrientacion();
	public abstract void recibioUnGolpe();
	public abstract void volverAEstadoNormal();
}
