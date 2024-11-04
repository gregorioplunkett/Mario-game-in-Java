package Logica;

import Vista.PantallaDeJuego;

public class Mover_Entidad {
	protected PantallaDeJuego miPantallaDeJuego;
	protected Mapa miMapa;
	
	public Mover_Entidad(PantallaDeJuego pantallaDeJuegoRecibida, Mapa mapaRecibido) {
		miPantallaDeJuego = pantallaDeJuegoRecibida;
		miMapa = mapaRecibido;
	}

}
