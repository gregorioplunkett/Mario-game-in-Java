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
	private PersonajeJugable personajeJugable;
	private CopyOnWriteArrayList<PowerUp> misPowerUps;
	private CopyOnWriteArrayList<BloquePiso> misPiso;
	private CopyOnWriteArrayList<BolaDeFuego> bolasDeFuego;
	private ControladorDeVistas miControladorDeVistas;
	
	private Mover_Jugador moverjugador;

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
	
	public void setMoverJugador(Mover_Jugador mj) {
		moverjugador = mj;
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
	    
	  //  moverjugador.reiniciarPosicion();
	}
	
	public void agregarPersonajeJugable(PersonajeJugable p){
		personajeJugable = p;
		miControladorDeVistas.registrarObserverGrafico(personajeJugable.getObserver()); //TODO revisar si hacer esto para cada mapa repite los observers de forma innecesaria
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
		//miControladorDeVistas.registrarObserverGrafico(bloquepiso.getObserver());
	}

	public void agregarPlataforma(Plataforma plataformaObtenida){
		misPlataformas.add(plataformaObtenida);
		miControladorDeVistas.registrarObserverGrafico(plataformaObtenida.getObserver());
	}
	
	public void agregarBolaDeFuego(BolaDeFuego bolaDeFuegoRecibida) {
		bolasDeFuego.add(bolaDeFuegoRecibida);
		miControladorDeVistas.registrarObserverGrafico(bolaDeFuegoRecibida.getObserver());
	}
	
	public void agregarPowerUp(PowerUp powerUpObtenido){
		misPowerUps.add(powerUpObtenido);
		miControladorDeVistas.registrarObserverGrafico(powerUpObtenido.getObserver());
	}	
		
	public void quitarEnemigo(Enemigo enemigoObtenido){
		enemigoObtenido.morir();
		misEnemigos.remove(enemigoObtenido);
		miControladorDeVistas.eliminarObserverGrafico(enemigoObtenido.getObserver());
	}

	public void eliminarPlataforma(Plataforma plataformaObtenida){
		misPlataformas.remove(plataformaObtenida);
		miControladorDeVistas.eliminarObserverGrafico(plataformaObtenida.getObserver());
	}

	public void eliminarPowerUp(PowerUp powerUpObtenido){
		misPowerUps.remove(powerUpObtenido);
		miControladorDeVistas.eliminarObserverGrafico(powerUpObtenido.getObserver());
	}
	
	public void eliminarBolaDeFuego(BolaDeFuego bolaDeFuegoRecibida){
		bolasDeFuego.remove(bolaDeFuegoRecibida);
		miControladorDeVistas.eliminarObserverGrafico(bolaDeFuegoRecibida.getObserver());
	}
	
	public void eliminarBloquesDePiso(BloquePiso bloquePisoRecibido) {
		misPiso.remove(bloquePisoRecibido);
	}
	
	public PersonajeJugable getPersonajeJugable() {
		return personajeJugable;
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
