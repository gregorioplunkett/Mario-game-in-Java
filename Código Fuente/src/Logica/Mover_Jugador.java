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
		pantallaAsociada.setOyenteFlechasLaterales(new OyenteFlechasLateralesPresionadas(pantallaAsociada)); //movimiento con a d 
		while(true) {
			if(pantallaAsociada.getControladorDeMovimientoPersonaje().getSiguientePosY()>=557) { //estoy chocando con el piso
				pantallaAsociada.setOyenteFlechasSalto(new OyenteFlechaSalto(pantallaAsociada)); 	//entonces puedo saltar
			}
			pantallaAsociada.getControladorDeMovimientoPersonaje().mover();
			pantallaAsociada.getControladorDeMovimientoPersonaje().aplicarGravedad();
			pantallaAsociada.repaint();
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			
			
		}
	}
}
