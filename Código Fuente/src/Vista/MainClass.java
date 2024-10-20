package Vista;

import Entidades.Goomba;
import Logica.Juego;
import Logica.Mover_Jugador;

public class MainClass {
	public static void main(String [] args) {
		Juego j1 = new Juego();
		ControladorDeVistas v1 = new ControladorDeVistas(j1);
		Thread hiloPrueba = new Thread(new Mover_Jugador(v1.getPantallaDeJuego()));
		hiloPrueba.run();

	}
	
	
	
	
		
}
