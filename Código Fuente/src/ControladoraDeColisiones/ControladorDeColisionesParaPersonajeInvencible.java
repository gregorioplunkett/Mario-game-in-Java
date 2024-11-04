package ControladoraDeColisiones;

import Logica.Mapa;

public class ControladorDeColisionesParaPersonajeInvencible extends ControladorDeColisionesParaPersonajeJugable {

	public ControladorDeColisionesParaPersonajeInvencible(Mapa mapa) {
		super(mapa);
	}

	public boolean buscarYAplicarColisionConEnemigos(int x, int y, int anchoJugador, int altoJugador) {
	//	super.buscarYAplicarColisionConEnemigos(x, y, anchoJugador, altoJugador); implicito? es necesario?
		return false;
	}


}
