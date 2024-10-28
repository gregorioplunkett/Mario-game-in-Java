package Estados;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

import Entidades.BuzzyBeetle;
import Entidades.Spiny;
import Fabricas.Sprite;


public class BuzzyBeetleEstadoCaparazon extends EstadoBuzzyBeetle {
	
	
	private Timer tiempoDeVolverAestadoNormal;
	
	public BuzzyBeetleEstadoCaparazon(BuzzyBeetle buzzybeetle) {
		super(buzzybeetle);
		buzzybeetle.setSprite(buzzybeetle.getFabricaSprite().getBuzzyBeetleModoCaparazon());
		buzzybeetle.getControladorDeMovimientoEnemigo().setVelocidadHorizontal(0);
		volverAEstadoNormal();
	}

	public void cambiarOrientacion() {
		Sprite sprite = buzzyBeetle.getSprite();
	//	if(koopatroopa.getControladorDeMovimientoEnemigo().getVelocidadHorizontal() ) {
			sprite = buzzyBeetle.getFabricaSprite().getBuzzyBeetleModoCaparazon();
	//}
		buzzyBeetle.setSprite(sprite);
		buzzyBeetle.notificarObserver();
		
	}
	
	public void recibioUnGolpe() {
		buzzyBeetle.morir();
		DebeMorir = true;
	}
  
	public void volverAEstadoNormal() {
		//if(buzzyBeetle.estaVivo()) {
			tiempoDeVolverAestadoNormal = new Timer(4000, new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	            	buzzyBeetle.setEstado(new BuzzyBeetleNormal(buzzyBeetle));
	            }
	        });
			tiempoDeVolverAestadoNormal.start();
	}
	
	public boolean DebeMorir() {
		return DebeMorir;
	}
}
		


