package Entidades;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

import ControladoraDeColisiones.ControladorDeColisionesParaEnemigo;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.FabricaDeEntidad;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ObserverGrafico;


public class Lakitu extends Enemigo {
	
	private FabricaDeEntidad fabricaSpiny;
	private Timer tiempoDeLanzamiento;
	
	public Lakitu(Sprite sprite, int x, int y,int ancho, int alto, FabricaDeEntidad fabricaRecibida) {
		super(sprite, x, y,ancho,alto);
		fabricaSpiny = fabricaRecibida;
		controladorDeMovimientoEnemigo.setVelocidad(1,0);
		LanzarSpiny();
	}

	 
	
	public void LanzarSpiny() {
		if(getEstadoVivo()) {
				tiempoDeLanzamiento = new Timer(15000, new ActionListener() {
		            public void actionPerformed(ActionEvent e) {
		               System.out.println("ESTADO VIVO DE LAKITU " + getEstadoVivo() );	
		               if(getEstadoVivo() == false) {		            	   
					           tiempoDeLanzamiento.stop();
					   } else {
				               System.out.println("Sigo andando TIRANDO SPINY ------------");	
				               Spiny SpinyCreado = fabricaSpiny.getSpiny(getX() - 10, getY() + 60);
				               fabricaSpiny.getMapa().AgregarEnemigo(SpinyCreado);
				               SpinyCreado.controladorDeMovimientoEnemigo.setVelocidad(1, 3);
				               SpinyCreado.cambiarOrientacion();
				               SpinyCreado.controladorDeMovimientoEnemigo.mover();
					   }
		            }
		        });
		        tiempoDeLanzamiento.start();
		}		  
	}
	
	public void morir() {
		super.morir();
		tiempoDeLanzamiento.stop();
		
	}
	
	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarLakitu(this,direccion);
	}
	
	public void notificarObserver() {
		super.notificarObserver();
	}
	
	
	public void cambiarOrientacion() {
		
	}

//	public boolean estaVivo() {
//		return true;	
//	}

	public void moverEntidad() {
		controladorDeMovimientoEnemigo.mover();
	}
}
