package ControladoraDeColisiones;

import java.awt.Rectangle;

public interface ControladorDeColisiones {

	public boolean buscarYAplicarColision(int x, int y, int ancho, int alto);
	public boolean hayColision2(int x, int y, int ancho, int alto);
	public boolean buscarYAplicarColisionConPlataformas(int x, int y, int ancho, int alto);
	public boolean buscarYAplicarColisionConEnemigos(int x, int y, int ancho, int alto);
	public boolean buscarYAplicarColisionConPowerUps(int x, int y, int ancho, int alto);
	public boolean buscarYAplicarColisionConPiso(int x, int y, int ancho, int alto);
	public boolean hayColisionConPlataformas(int x, int y, int ancho, int alto);
	public boolean hayColisionConEnemigos(int x, int y, int ancho, int alto);
	public boolean hayColisionConPowerUps(int x, int y, int ancho, int alto);
	public boolean hayColisionConPiso(int x, int y, int anchoJugador, int altoJugador);

}
