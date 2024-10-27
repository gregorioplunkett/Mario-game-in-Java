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
		coleccionEnemigos = miMapa.getEnemigos();
	}
		
	public void run() {
        // Inicializar la velocidad de todos los enemigos
        for (Enemigo e : coleccionEnemigos) {
            MovimientoEntidad miMovimientoEntidad = e.getControladorDeMovimientoEnemigo();
            miMovimientoEntidad.setVelocidad(-1, 0); // Mover hacia la izquierda inicialmente
        }

        while (true) {
            for (Enemigo e : coleccionEnemigos) {
                MovimientoEntidad miMovimientoEntidad = e.getControladorDeMovimientoEnemigo();
                miMovimientoEntidad.mover();
                miMovimientoEntidad.aplicarGravedad();

                if (miMovimientoEntidad.getControladorDeColisiones().HayColision2(e.getX(), e.getY(), e.getAncho(), e.getAlto())) {
                    miMovimientoEntidad.setVelocidadHorizontal(-miMovimientoEntidad.getVelocidadHorizontal());
                    miMovimientoEntidad.mover();
                    e.cambiarOrientacion();
                } else {
                	miMovimientoEntidad.setVelocidadHorizontal(-1);
                }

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
