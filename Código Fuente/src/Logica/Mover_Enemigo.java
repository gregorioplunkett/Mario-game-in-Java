package Logica;

import java.util.concurrent.CopyOnWriteArrayList;
import Entidades.Enemigo;
import Vista.MovimientoEntidad;
import Vista.PantallaDeJuego;

public class Mover_Enemigo implements Runnable {
		
	private PantallaDeJuego miPantallaAsociada;
	private Mapa miMapa;
	private CopyOnWriteArrayList<Enemigo> coleccionEnemigos; 
	
	public Mover_Enemigo(PantallaDeJuego PantallaDeJuegoRecibida, Mapa MapaRecibido) {
		miPantallaAsociada = PantallaDeJuegoRecibida;
		miMapa = MapaRecibido;		
	
	}
		
	public void run() {

        while (true) {
        	coleccionEnemigos = miMapa.getEnemigos();
            for (Enemigo e : coleccionEnemigos) {
                MovimientoEntidad miMovimientoEntidad = e.getControladorDeMovimientoEnemigo();
                

                if (miMovimientoEntidad.getControladorDeColisiones().HayColision2(e.getX(), e.getY(), e.getAncho(), e.getAlto())) {
                    miMovimientoEntidad.setVelocidadHorizontal(-miMovimientoEntidad.getVelocidadHorizontal());
                    System.out.println("me colisione con una pared-----------------------------------------------------------------" + -miMovimientoEntidad.getVelocidadHorizontal());
                    e.cambiarOrientacion();
                } else {
                	miMovimientoEntidad.setVelocidadHorizontal(miMovimientoEntidad.getVelocidadHorizontal());
                }
                miMovimientoEntidad.mover();
                miMovimientoEntidad.aplicarGravedad();
                e.notificarObserver();
                e.getObserver().actualizar();
            }

            miPantallaAsociada.repaint();
            try {
                Thread.sleep(10);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
    }

}
