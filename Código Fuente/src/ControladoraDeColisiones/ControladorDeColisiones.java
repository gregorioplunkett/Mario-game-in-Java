package ControladoraDeColisiones;

public interface ControladorDeColisiones {

	public boolean HayColision(int xDeEnemigo, int yDeEnemigo, int anchoEnemigo, int altoEnemigo);
	public boolean HayColision2(int xDeEnemigo, int yDeEnemigo, int anchoEnemigo, int altoEnemigo);
	public boolean hayColisionConPlataformas(int x, int y, int anchoJugador, int altoJugador);
	public boolean hayColisionConEnemigos(int x, int y, int anchoJugador, int altoJugador);
	public boolean hayColisionConPowerUps(int x, int y, int anchoJugador, int altoJugador);
	public boolean hayColisionConPiso(int x, int y, int anchoJugador, int altoJugador);
	public boolean chequeoSoloColisionConPlataformas(int x, int y, int anchoJugador, int altoJugador);
	public boolean chequeoSoloColisionConEnemigos(int x, int y, int anchoJugador, int altoJugador);
	public boolean chequeoSoloColisionConPowerUps(int x, int y, int anchoJugador, int altoJugador);

	
}
