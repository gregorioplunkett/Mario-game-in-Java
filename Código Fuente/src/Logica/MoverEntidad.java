package Logica;

import Vista.PantallaDeJuego;

public class MoverEntidad {
	protected PantallaDeJuego miPantallaDeJuego;
	protected Mapa miMapa;
	
	public MoverEntidad(PantallaDeJuego pantallaDeJuegoRecibida, Mapa mapaRecibido) {
		miPantallaDeJuego = pantallaDeJuegoRecibida;
		miMapa = mapaRecibido;
	}

}
