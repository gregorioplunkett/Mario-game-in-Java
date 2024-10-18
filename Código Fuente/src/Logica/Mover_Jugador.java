package Logica;

import Vista.OyenteFlechaSalto;
import Vista.OyenteFlechasLateralesPresionadas;
import Vista.PantallaDeJuego;

public class Mover_Jugador implements Runnable {
	private PantallaDeJuego pantallaAsociada;
	
	public Mover_Jugador(PantallaDeJuego p) {
		pantallaAsociada = p;
	}
	public void run() {
		pantallaAsociada.setOyenteFlechasLaterales(new OyenteFlechasLateralesPresionadas(pantallaAsociada));
		while(true) {
			if(pantallaAsociada.getControladorDeMovimientoPersonaje().getSiguientePosY()>=557) {
				pantallaAsociada.setOyenteFlechasSalto(new OyenteFlechaSalto(pantallaAsociada));
			}
			pantallaAsociada.getControladorDeMovimientoPersonaje().mover();
			pantallaAsociada.getControladorDeMovimientoPersonaje().aplicarGravedad();
			//System.out.println("se movio");
			//pantallaAsociada.getControladorDeMovimientoPersonaje().aplicarGravedad();
			pantallaAsociada.repaint();
			pantallaAsociada.getCamara().seguirPersonajeJugable(pantallaAsociada.getPosXPersonaje());
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			
			
		}
	}
}
