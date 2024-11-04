package Logica;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import Entidades.*;
import Plataformas.*;
import PowerUps.PowerUp;
import Vista.ControladorDeVistas;


public class Mapa {
	private CopyOnWriteArrayList<Enemigo> misEnemigos;
	private CopyOnWriteArrayList<Plataforma> misPlataformas;
	private PersonajeJugable miPersonajeJugable;
	private CopyOnWriteArrayList<PowerUp> misPowerUps;
	private CopyOnWriteArrayList<BloquePiso> misPiso;
	private CopyOnWriteArrayList<BolaDeFuego> bolasDeFuego;
	private ControladorDeVistas miControladorDeVistas;	
	private Mover_Jugador  miMoverJugador;

	public Mapa(){
		misEnemigos = new CopyOnWriteArrayList<>();
		misPlataformas = new CopyOnWriteArrayList<>();
		misPowerUps = new CopyOnWriteArrayList<>();
		misPiso = new CopyOnWriteArrayList<>();
		bolasDeFuego = new CopyOnWriteArrayList<>();
	}
	
	
	public void setControladorDeVistas(ControladorDeVistas controladorDeVistasRecibido) {
		miControladorDeVistas = controladorDeVistasRecibido;
	}
	
	public ControladorDeVistas getControladorDeVistas() {
		return miControladorDeVistas; 
	}
	
	public void setMoverJugador(Mover_Jugador moverJugadorRecibido) {
		miMoverJugador = moverJugadorRecibido;
	}
	 
	public void resetear() {
		List<Enemigo> enemigosAEliminar = new ArrayList<>(misEnemigos);
	    List<PowerUp> powerUpsAEliminar = new ArrayList<>(misPowerUps);
	    List<Plataforma> plataformasAEliminar = new ArrayList<>(misPlataformas);
	    List<BloquePiso> bloquesDePisoAEliminar = new ArrayList<>(misPiso);

	    for (Enemigo enemigo : enemigosAEliminar) {
	        quitarEnemigo(enemigo);
	    }
	    
	    for (PowerUp powerUp : powerUpsAEliminar) {
	        eliminarPowerUp(powerUp);
	    }
	    
	    for (Plataforma plataforma : plataformasAEliminar) {
	    	eliminarPlataforma(plataforma);
	    }
	    
	    for(BloquePiso piso : bloquesDePisoAEliminar) {
	    	eliminarBloquesDePiso(piso);
	    }
	    
	    miMoverJugador.reiniciarPosicion();
	}
	
	public void agregarPersonajeJugable(PersonajeJugable p){
		miPersonajeJugable = p;
		miControladorDeVistas.registrarObserverGrafico(miPersonajeJugable.getObserver());
	}
	
	public void agregarEnemigo(Enemigo enemigoObtenido){
		misEnemigos.add(enemigoObtenido);
		miControladorDeVistas.registrarObserverGrafico(enemigoObtenido.getObserver());
	}
	
	public void agregarVacio(Vacio vacio) {
		misPlataformas.add(vacio);
	}
	public void agregarPiso(BloquePiso bloquepiso){
		misPiso.add(bloquepiso);
	}

	public void agregarPlataforma(Plataforma plataformaObtenida){
		misPlataformas.add(plataformaObtenida);
		miControladorDeVistas.registrarObserverGrafico(plataformaObtenida.getObserver());
	}
	
	public void agregarBolaDeFuego(BolaDeFuego bolaDeFuegoRecibida) {
		bolasDeFuego.add(bolaDeFuegoRecibida);
		miControladorDeVistas.registrarObserverGrafico(bolaDeFuegoRecibida.getObserver());
	}
	
	public void agregarPowerUp(PowerUp powerUpRecibido){
		misPowerUps.add(powerUpRecibido);
		miControladorDeVistas.registrarObserverGrafico(powerUpRecibido.getObserver());
	}	
		
	public void quitarEnemigo(Enemigo enemigoRecibido){
		enemigoRecibido.morir();
		misEnemigos.remove(enemigoRecibido);
		miControladorDeVistas.eliminarObserverGrafico(enemigoRecibido.getObserver());
	}

	public void eliminarPlataforma(Plataforma plataformaRecibido){
		misPlataformas.remove(plataformaRecibido);
		miControladorDeVistas.eliminarObserverGrafico(plataformaRecibido.getObserver());
	}

	public void eliminarPowerUp(PowerUp powerUpRecibido){
		misPowerUps.remove(powerUpRecibido);
		miControladorDeVistas.eliminarObserverGrafico(powerUpRecibido.getObserver());
	}
	
	public void eliminarBolaDeFuego(BolaDeFuego bolaDeFuegoRecibida){
		bolasDeFuego.remove(bolaDeFuegoRecibida);
		miControladorDeVistas.eliminarObserverGrafico(bolaDeFuegoRecibida.getObserver());
	}
	
	public void eliminarBloquesDePiso(BloquePiso bloquePisoRecibido) {
		misPiso.remove(bloquePisoRecibido);
	}
	
	public PersonajeJugable getPersonajeJugable() {
		return miPersonajeJugable;
	}
	
	public CopyOnWriteArrayList<Enemigo> getEnemigos(){
		return misEnemigos;
	}	
	
	public CopyOnWriteArrayList<Plataforma> getPlataformas(){
		return misPlataformas;
	}
	public CopyOnWriteArrayList<PowerUp> getPowerUps(){
		return misPowerUps;
	}
	
	public CopyOnWriteArrayList<BloquePiso> getBloquePiso(){
		return misPiso;
	}
	
	public CopyOnWriteArrayList<BolaDeFuego> getBolasDeFuego(){
		return bolasDeFuego;
	}
	
}
