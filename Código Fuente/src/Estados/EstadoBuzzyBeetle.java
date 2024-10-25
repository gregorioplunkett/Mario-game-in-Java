package Estados;

import Entidades.BuzzyBeetle;

public abstract class EstadoBuzzyBeetle {
	protected BuzzyBeetle buzzybeetle;
	
	public EstadoBuzzyBeetle(BuzzyBeetle buzzybeetle) {
		this.buzzybeetle = buzzybeetle;
	}

	public abstract void cambiarOrientacion();
	
}
