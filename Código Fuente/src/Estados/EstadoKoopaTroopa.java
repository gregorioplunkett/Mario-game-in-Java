package Estados;

import Entidades.KoopaTroopa;

public abstract class EstadoKoopaTroopa {
	protected KoopaTroopa miKoopatroopa;
	protected int anchoDelEstado,altoDelEstado;
	
	public EstadoKoopaTroopa(KoopaTroopa koopatroopa) {
		miKoopatroopa = koopatroopa;
	}
	
	public int getAnchoDelEstado() {
		return anchoDelEstado;
	}
	
	public int getAltoDelEstado() {
		return altoDelEstado;
	}
	
	protected void reajustarPosXYParaNuevoEstado(EstadoKoopaTroopa nuevoEstado) {
		int diferenciaEntreAlturas = altoDelEstado-nuevoEstado.getAltoDelEstado();
		if(diferenciaEntreAlturas>=0) { 
			miKoopatroopa.setPosY(miKoopatroopa.getY()+diferenciaEntreAlturas);
		}
		else {
			miKoopatroopa.setPosY(miKoopatroopa.getY()+diferenciaEntreAlturas);
		}
	}
	
	public abstract void recibioUnGolpe();
	
	public abstract void cambiarOrientacion();
	
}
