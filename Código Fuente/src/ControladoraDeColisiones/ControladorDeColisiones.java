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
	
    public abstract boolean procesarEfectosColisionYDevolverDeteccion(int x, int y, int ancho, int alto);
    public abstract boolean procesarEfectosColisionPlataformasYDevolverDeteccion(int x, int y, int ancho, int alto);
    public abstract boolean procesarEfectosColisionEnemigosYDevolverDeteccion(int x, int y, int ancho, int alto);
    public abstract boolean procesarEfectosColisionConPowerUpsYDevolverDeteccion(int x, int y, int ancho, int alto);
    public abstract boolean procesarEfectosColisionConPisoYDevolverDeteccion(int x, int y, int ancho, int alto);
    public abstract boolean hayColisionConPlataformas(int x, int y, int ancho, int alto);
    public abstract boolean hayColisionConEnemigos(int x, int y, int ancho, int alto);
    public abstract boolean hayColisionConPowerUps(int x, int y, int ancho, int alto);
    public abstract boolean hayColisionConPiso(int x, int y, int anchoJugador, int altoJugador);

}