package Logica;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

import Entidades.Enemigo;
import Vista.ControladorDeColisiones;
import Vista.MovimientoEntidad;
import Vista.OyenteTeclas;
import Vista.PantallaDeJuego;

public class Mover_Enemigo implements Runnable {
		
	private PantallaDeJuego miPantallaAsociada;
	private Mapa miMapa;
	private CopyOnWriteArrayList<Enemigo> coleccionEnemigos; 
	private MovimientoEntidad miMovimientoEntidad;
	
	public Mover_Enemigo(PantallaDeJuego PantallaDeJuegoRecibida, Mapa MapaRecibido) {
		miPantallaAsociada = PantallaDeJuegoRecibida;
		miMapa = MapaRecibido;		
		coleccionEnemigos = miMapa.getEnemigos();
	}
		
	public void run() {
		while(true) {
        for (Enemigo e : coleccionEnemigos) {
	            miMovimientoEntidad = e.getControladorDeMovimientoEnemigo();
	            miMovimientoEntidad.setVelocidad(1, 0);
	            miMovimientoEntidad.mover();
	            miMovimientoEntidad.aplicarGravedad();

//	            if (miMovimientoEntidad.getControladorDeColisiones().HayColision(e.getX(), e.getY(), e.getAncho(), e.getAlto())) {
//	                miMovimientoEntidad.setVelocidadHorizontal(-1 * miMovimientoEntidad.getVelocidadHorizontal());
//	                miMovimientoEntidad.mover();
//	            }

	            e.cambiarOrientacion();
	            e.notificarObserver();
	            e.getObserver().actualizar();
	        }
	        
			miPantallaAsociada.repaint();
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
						
		}
		
	}
}
