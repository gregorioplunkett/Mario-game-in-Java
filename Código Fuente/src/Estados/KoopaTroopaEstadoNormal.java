package Estados;

import Entidades.KoopaTroopa;

public class KoopaTroopaEstadoNormal extends EstadoKoopaTroopa{
	
	public KoopaTroopaEstadoNormal(KoopaTroopa koopatroopa) {
		super(koopatroopa);
		altoDelEstado = 40;
		anchoDelEstado = 40;
		miKoopatroopa.setAlto(altoDelEstado);
	}

	public void cambiarOrientacion() {
		
		if(miKoopatroopa.getControladorDeMovimientoEnemigo().getVelocidadHorizontal() < 0) 
			miKoopatroopa.setSprite(miKoopatroopa.getFabricaSprite().getKoopaTroopaCaminandoAizquierda());
		else
			miKoopatroopa.setSprite(miKoopatroopa.getFabricaSprite().getKoopaTroopaCaminandoAderecha());
	}
	
	
	public void recibioUnGolpe() {
		EstadoKoopaTroopa nuevoEstado  =  new KoopaTroopaEstadoCaparazon(miKoopatroopa);
		this.reajustarPosXYParaNuevoEstado(nuevoEstado);
		miKoopatroopa.SetEstado(nuevoEstado);
	}


}
