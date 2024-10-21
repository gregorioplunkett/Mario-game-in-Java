package Vista;

import Entidades.Goomba;
import Logica.Juego;
import Logica.Mover_Jugador;

public class MainClass {
	public static void main(String [] args) {
		Juego j1 = Juego.getInstancia();
		ControladorDeVistas v1 = new ControladorDeVistas();
		j1.IniciarJuego();
		

	}
	
	
	
	
		
}
