package Estados;

import Entidades.KoopaTroopa;

public class KoopaTroopaEstadoNormal extends EstadoKoopaTroopa{
	
	public KoopaTroopaEstadoNormal(KoopaTroopa koopatroopa) {
		super(koopatroopa);
		altoDelEstado = 40;
		anchoDelEstado = 40;
		miKoopatroopa.setAlto(altoDelEstado);
		//koopatroopa.setSprite(koopatroopa.getFabricaSprite().getKoopaTroopaCaminandoAderecha());
		System.out.println("alto del koopa troopa (estado normal)"+" "+miKoopatroopa.getAlto());
		System.out.println("pos Y del koopa troopa estado normal"+" "+miKoopatroopa.getY());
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
		System.out.println("alto del koopa troopa (estado caparazon)"+" "+miKoopatroopa.getAlto());
		System.out.println("pos Y del koopa troopa estado caparazon"+" "+miKoopatroopa.getY());
		miKoopatroopa.SetEstado(nuevoEstado);
	}

	
	public boolean debeMorir() {
		return false;
	}

}
