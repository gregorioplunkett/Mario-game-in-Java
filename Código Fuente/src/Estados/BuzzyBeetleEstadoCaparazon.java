package Estados;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;

import Entidades.BuzzyBeetle;
import Fabricas.Sprite;


public class BuzzyBeetleEstadoCaparazon extends EstadoBuzzyBeetle {
	
	private Timer tiempoDeVolverAestadoNormal;
	private int velocidadAnterior;
	
	public BuzzyBeetleEstadoCaparazon(BuzzyBeetle buzzybeetleRecibido) {
		super(buzzybeetleRecibido);
		miBuzzyBeetle.setSprite(miBuzzyBeetle.getFabricaSprite().getBuzzyBeetleModoCaparazon());
		velocidadAnterior = miBuzzyBeetle.getControladorDeMovimientoEnemigo().getVelocidadHorizontal();
		miBuzzyBeetle.getControladorDeMovimientoEnemigo().setVelocidadHorizontal(0);
		volverAEstadoNormal(); 
	}

	public void cambiarOrientacion() { 
		Sprite sprite = miBuzzyBeetle.getSprite();
		sprite = miBuzzyBeetle.getFabricaSprite().getBuzzyBeetleModoCaparazon();
		miBuzzyBeetle.setSprite(sprite); 
		miBuzzyBeetle.notificarObserver();
		
	}
	
	public void recibioUnGolpe() {
		miBuzzyBeetle.morir();
	}
  
	public void volverAEstadoNormal() {
			tiempoDeVolverAestadoNormal = new Timer(4000, new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	            	miBuzzyBeetle.setEstado(new BuzzyBeetleNormal(miBuzzyBeetle, velocidadAnterior));
	            	tiempoDeVolverAestadoNormal.stop(); 
	            }
	        });
			tiempoDeVolverAestadoNormal.start();
	}
	
}
		


