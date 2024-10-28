package ControladoraDeColisiones;

import Entidades.BolaDeFuego;

public interface ControladorDeColisiones {

	public boolean buscarYAplicarColision(int x, int y, int ancho, int alto);
	public boolean HayColision2(int x, int y, int ancho, int alto);
	public boolean buscarYAplicarColisionConPlataformas(int x, int y, int ancho, int alto);
	public boolean buscarYAplicarColisionConEnemigos(int x, int y, int ancho, int alto);
	public boolean buscarYAplicarColisionConPowerUps(int x, int y, int ancho, int alto);
	public boolean buscarYAplicarColisionConPiso(int x, int y, int ancho, int alto);
	public boolean hayColisionConPlataformas(int x, int y, int ancho, int alto);
	public boolean hayColisionConEnemigos(int x, int y, int ancho, int alto);
	public boolean hayColisionConPowerUps(int x, int y, int ancho, int alto);
	public boolean hayColisionConPiso(int x, int y, int anchoJugador, int altoJugador);
	public boolean chequeoSoloColisionConPlataformas(int x, int y, int anchoJugador, int altoJugador);
	public boolean chequeoSoloColisionConEnemigos(int x, int y, int anchoJugador, int altoJugador);
	public boolean chequeoSoloColisionConPowerUps(int x, int y, int anchoJugador, int altoJugador);

	
}
