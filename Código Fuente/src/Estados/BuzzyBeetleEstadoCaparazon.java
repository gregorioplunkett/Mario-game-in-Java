package Estados;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;

import Entidades.BuzzyBeetle;
import Entidades.Spiny;
import Fabricas.Sprite;


public class BuzzyBeetleEstadoCaparazon extends EstadoBuzzyBeetle {
	
	
	private Timer tiempoDeVolverAestadoNormal;
	
	public BuzzyBeetleEstadoCaparazon(BuzzyBeetle buzzybeetleRecibido) {
		super(buzzybeetleRecibido);
		miBuzzyBeetle.setSprite(miBuzzyBeetle.getFabricaSprite().getBuzzyBeetleModoCaparazon());
		miBuzzyBeetle.getControladorDeMovimientoEnemigo().setVelocidadHorizontal(0);
		volverAEstadoNormal(); 
	}

	public void cambiarOrientacion() { 
		Sprite sprite = miBuzzyBeetle.getSprite();
	//	if(koopatroopa.getControladorDeMovimientoEnemigo().getVelocidadHorizontal() ) {
		sprite = miBuzzyBeetle.getFabricaSprite().getBuzzyBeetleModoCaparazon();
	//}
		miBuzzyBeetle.setSprite(sprite); 
		miBuzzyBeetle.notificarObserver();
		
	}
	
	public void recibioUnGolpe() {
		miBuzzyBeetle.morir();
		DebeMorir = true;
	}
  
	public void volverAEstadoNormal() {
		//if(buzzyBeetle.estaVivo()) {
			tiempoDeVolverAestadoNormal = new Timer(4000, new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	            	miBuzzyBeetle.setEstado(new BuzzyBeetleNormal(miBuzzyBeetle));
	            }
	        });
			tiempoDeVolverAestadoNormal.start();
	}
	
	public boolean DebeMorir() {
		return DebeMorir;
	}
}
		


