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

        while (miPantallaAsociada.getControladorDeVistas().getJuego().getJuegoCorriendo()) {
        	
        	coleccionEnemigos = miMapa.getEnemigos();
            for (Enemigo e : coleccionEnemigos) {
                e.moverEntidad();
                e.notificarObserver();
                e.getControladorDeMovimientoEnemigo().getControladorDeColisiones().buscarYAplicarColisionConEnemigos(e.getX(),e.getY(), e.getAncho(),e.getAlto());
            }
            miPantallaAsociada.repaint();
            try {
                Thread.sleep(10);
            } catch (InterruptedException ex) {
                System.out.println("El hilo del jugador fue interrumpido.");
            }
        }
    }

}
