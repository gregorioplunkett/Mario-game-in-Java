package Vista;

import Entidades.Goomba;
import Logica.Juego;
import Logica.Mover_Jugador;

public class MainClass {
	public static void main(String [] args) {
		Juego j1 = Juego.getInstancia();
		ControladorDeVistas v1 = new ControladorDeVistas(j1);
		j1.IniciarJuego();
		//Thread hiloPrueba = new Thread(new Mover_Jugador(v1.getPantallaDeJuego())); ahora se llama al hilo desde la clase juego con el metodo iniciar juego
		//hiloPrueba.run();

	}
	
	
	
	
		
}
