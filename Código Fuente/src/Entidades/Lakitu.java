package Entidades;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;
import Logica.AdaptadorMapaEnemigos;
import Logica.VisitorPersonaje;

public class Lakitu extends Enemigo {
	
	private Timer tiempoDeLanzamiento;
	private AdaptadorMapaEnemigos adaptadorMapaSpiny;

	
	public Lakitu(Sprite sprite, int x, int y,FabricaDeSprite fabricaSpritesRecibida) {
		super(sprite, x, y,32,48);
		fabricaSprite= fabricaSpritesRecibida;
		controladorDeMovimientoEnemigo.setVelocidad(1,0);
		LanzarSpiny();
	}

	public void setAdaptadorMapa(AdaptadorMapaEnemigos adaptadorMapa) {
		adaptadorMapaSpiny = adaptadorMapa;
	}
	 
	
	public void LanzarSpiny() {
	if(estaVivo()) {
			tiempoDeLanzamiento = new Timer(10000, new ActionListener() {
	            public void actionPerformed(ActionEvent e) {	            	
	            	 Spiny SpinyCreado = adaptadorMapaSpiny.crearSpiny(getX() - 10, getY() + 60);
	            	 adaptadorMapaSpiny.agregarEnemigo(SpinyCreado);
	            	 SpinyCreado.controladorDeMovimientoEnemigo.setVelocidad(-1, 3);
	            	 SpinyCreado.cambiarOrientacion();
	            	 SpinyCreado.controladorDeMovimientoEnemigo.mover();
	            	 SpinyCreado.controladorDeMovimientoEnemigo.aplicarGravedad();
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

	public void moverEntidad() {
		controladorDeMovimientoEnemigo.mover();
	}
}
