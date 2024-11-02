package Logica;

import Vista.PantallaDeJuego;

public class Mover_Entidad {
	protected PantallaDeJuego miPantallaAsociada;
	protected Mapa miMapa;
	
	public Mover_Entidad(PantallaDeJuego pantallaDeJuegoRecibida, Mapa mapaRecibido) {
		miPantallaAsociada = pantallaDeJuegoRecibida;
		miMapa = mapaRecibido;
	}

}
