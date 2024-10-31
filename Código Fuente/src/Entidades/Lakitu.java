package Entidades;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

import ControladoraDeColisiones.ControladorDeColisionesParaEnemigo;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.FabricaDeEntidad;
import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;
import Logica.AdaptadorMapaEnemigos;
import Logica.VisitorPersonaje;
import Vista.ObserverGrafico;


public class Lakitu extends Enemigo {
	
	private FabricaDeEntidad fabricaSpiny; // dudoso
	private Timer tiempoDeLanzamiento;
	private AdaptadorMapaEnemigos adaptadorMapaSpiny;
	//p //lista de enemigos
	
	public Lakitu(Sprite sprite, int x, int y,int ancho, int alto,FabricaDeSprite fabricaSpritesRecibida) {
		super(sprite, x, y,ancho,alto);
		fabricaSprite= fabricaSpritesRecibida;
		controladorDeMovimientoEnemigo.setVelocidad(1,0);
		LanzarSpiny();
	}

	public void setAdaptadorMapa(AdaptadorMapaEnemigos adaptadorMapa) {
		adaptadorMapaSpiny = adaptadorMapa;
	}
	 
	
	public void LanzarSpiny() {
	if(estaVivo()) {
			tiempoDeLanzamiento = new Timer(15000, new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	               System.out.println("ESTADO VIVO DE LAKITU " + estaVivo());
	               if(!estaVivo()) {
	            	   tiempoDeLanzamiento.stop();
	               }
	               else {
	            	   System.out.println("Sigo andando TIRANDO SPINY ------------");
	            	   Spiny SpinyCreado = adaptadorMapaSpiny.crearSpiny(getX() - 10, getY() + 60);
	            	   adaptadorMapaSpiny.AgregarEnemigo(SpinyCreado);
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
