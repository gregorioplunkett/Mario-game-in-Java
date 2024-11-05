package Logica;

import java.util.concurrent.CopyOnWriteArrayList;
import Entidades.Enemigo;
import Vista.MovimientoEntidad;
import Vista.PantallaDeJuego;

public class MoverEnemigo extends MoverEntidad implements Runnable {
	private CopyOnWriteArrayList<Enemigo> coleccionEnemigos; 
	
	public MoverEnemigo(PantallaDeJuego pantallaDeJuegoRecibida, Mapa mapaRecibido) {
		super(pantallaDeJuegoRecibida, mapaRecibido);			
	}
		
	public void run() {
        while (miPantallaDeJuego.getControladorDeVistas().getJuego().getJuegoCorriendo()) {       	
        	moverYMostrarEnemigos();
        	try {
                Thread.sleep(10);
            } catch (InterruptedException ex) {
                System.out.println("El hilo del jugador fue interrumpido.");
            }
        }
    }
	
	private void moverYMostrarEnemigos() {
	    coleccionEnemigos = miMapa.getEnemigos();
	    for (Enemigo e : coleccionEnemigos) {
	        e.moverEntidad();
	        e.notificarObserver();
	        e.getControladorDeMovimientoEnemigo().getControladorDeColisiones().procesarEfectosColisionEnemigosYDevolverDeteccion(e.getX(), e.getY(), e.getAncho(), e.getAlto());
	    }
	}

}
