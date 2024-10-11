package Vista;

import Logica.Juego;

public class MainClass {
	public static void main(String [] args) {
		Juego j1 = new Juego();
		new ControladorDeVistas(j1);
		
	}
}
