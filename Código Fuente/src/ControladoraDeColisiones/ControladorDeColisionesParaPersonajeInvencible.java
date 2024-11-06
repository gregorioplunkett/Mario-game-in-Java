package ControladoraDeColisiones;

import Logica.Mapa;

public class ControladorDeColisionesParaPersonajeInvencible extends ControladorDeColisionesParaPersonajeJugable {

	public ControladorDeColisionesParaPersonajeInvencible(Mapa mapa) {
		super(mapa);
	}

	public boolean procesarEfectosColisionEnemigosYDevolverDeteccion(int x, int y, int anchoJugador, int altoJugador) {
		super.procesarEfectosColisionEnemigosYDevolverDeteccion(x, y, anchoJugador, altoJugador); //Se procesan los efectos de colisionar
		return false; // Se devuelve falso para que durante su tiempo de invencibilidad pueda atravesar a los enemigos al moverse
	}


}
