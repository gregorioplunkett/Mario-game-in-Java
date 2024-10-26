package Entidades;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

import Fabricas.FabricaDeEntidad;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ControladorDeColisionesParaEnemigo;
import Vista.ObserverGrafico;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;


public class Lakitu extends Enemigo {
	
	private FabricaDeEntidad fabricaSpiny;
	private Timer tiempoDeLanzamiento;
	
	public Lakitu(Sprite sprite, int x, int y,int ancho, int alto, FabricaDeEntidad fabricaRecibida) {
		super(sprite, x, y,ancho,alto);
		fabricaSpiny = fabricaRecibida;
		LanzarSpiny();
	}

	
	
	
	public void LanzarSpiny() {
	if(estaVivo()) {
			tiempoDeLanzamiento = new Timer(2000, new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	               Spiny SpinyCreado = fabricaSpiny.getSpiny(getX(), getY() + 100);
	               fabricaSpiny.getMapa().AgregarEnemigo(SpinyCreado);
	               SpinyCreado.getControladorDeMovimientoEnemigo().mover();
	               SpinyCreado.getControladorDeMovimientoEnemigo().setVelocidadVertical(200);
	               //SpinyCreado.getControladorDeMovimientoEnemigo().aplicarGravedad();
	               
	            }
	        });
	        tiempoDeLanzamiento.start();
	    }
		  
	}
	
	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarLakitu(this,direccion);
	}
	
	public void notificarObserver() {
		super.notificarObserver();
	}
	
	
	public void cambiarOrientacion() {
		
	}

	public boolean estaVivo() {

		return true;
	

	}
}
