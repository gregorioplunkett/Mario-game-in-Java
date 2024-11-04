package ControladoraDeColisiones;

import java.util.concurrent.CopyOnWriteArrayList;

import Entidades.Enemigo;
import Entidades.PersonajeJugable;
import Logica.Mapa;
import Plataformas.BloquePiso;
import Plataformas.Plataforma;
import PowerUps.PowerUp;

public abstract class ControladorDeColisiones {
	
	protected CopyOnWriteArrayList<Enemigo> misEnemigos;
	protected CopyOnWriteArrayList<Plataforma> misPlataformas;
	protected CopyOnWriteArrayList<PowerUp> misPowerUps;
	protected PersonajeJugable miPersonajeJugable;
	protected CopyOnWriteArrayList<BloquePiso> miPiso;
	protected Mapa miMapa;
	
	public ControladorDeColisiones(Mapa mapaRecibido) {
        misEnemigos = mapaRecibido.getEnemigos(); 
        misPlataformas = mapaRecibido.getPlataformas();
        misPowerUps = mapaRecibido.getPowerUps();
        miPersonajeJugable = mapaRecibido.getPersonajeJugable();
        miPiso = mapaRecibido.getBloquePiso();
        miMapa = mapaRecibido;
	} 
	
    public abstract boolean buscarYAplicarColision(int x, int y, int ancho, int alto);
    public abstract boolean buscarYAplicarColisionConPlataformas(int x, int y, int ancho, int alto);
    public abstract boolean buscarYAplicarColisionConEnemigos(int x, int y, int ancho, int alto);
    public abstract boolean buscarYAplicarColisionConPowerUps(int x, int y, int ancho, int alto);
    public abstract boolean buscarYAplicarColisionConPiso(int x, int y, int ancho, int alto);
    public abstract boolean hayColisionConPlataformas(int x, int y, int ancho, int alto);
    public abstract boolean hayColisionConEnemigos(int x, int y, int ancho, int alto);
    public abstract boolean hayColisionConPowerUps(int x, int y, int ancho, int alto);
    public abstract boolean hayColisionConPiso(int x, int y, int anchoJugador, int altoJugador);

}