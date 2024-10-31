package Logica;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import Entidades.*;
import Plataformas.*;
import PowerUps.PowerUp;
import Vista.ControladorDeVistas;
import Vista.PantallaDeJuego;
import Estados.PersonajePequeño;


public class Mapa {
	private CopyOnWriteArrayList<Enemigo> MisEnemigos;
	private CopyOnWriteArrayList<Plataforma> MisPlataformas;
	private PersonajeJugable personajeJugable;
	private CopyOnWriteArrayList<PowerUp> PowerUps;
	private ArrayList<BloquePiso> piso;
	private CopyOnWriteArrayList<BolaDeFuego> BolasDeFuego;
	private ControladorDeVistas miControladorDeVistas;
	
	private Mover_Jugador moverjugador;

	public Mapa(){
		MisEnemigos = new CopyOnWriteArrayList<>();
		MisPlataformas = new CopyOnWriteArrayList<>();
		PowerUps = new CopyOnWriteArrayList<>();
		piso = new ArrayList<>();
		BolasDeFuego = new CopyOnWriteArrayList<>();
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
		    
		System.out.println("La cantidad de enemigos a eliminar son: ++++++++++++++" + MisEnemigos.size());
		System.out.println("La cantidad de PowerUps a eliminar son:++++++++++" + PowerUps.size());
		System.out.println("La cantidad de Plataformas a eliminar son:+++++++++++" + MisPlataformas.size());
		System.out.println("La cantidad de pisos a eliminar son:+++++++++++++" + piso.size());

		
		List<Enemigo> enemigosAEliminar = new ArrayList<>(MisEnemigos);
	    List<PowerUp> powerUpsAEliminar = new ArrayList<>(PowerUps);
	    List<Plataforma> plataformasAEliminar = new ArrayList<>(MisPlataformas);
	    List<BloquePiso> bloquesDePisoAEliminar = new ArrayList<>(piso);

	    for (Enemigo enemigo : enemigosAEliminar) {
	        QuitarEnemigo(enemigo);
	    }
	    
	    for (PowerUp powerUp : powerUpsAEliminar) {
	        EliminarPowerUp(powerUp);
	    }
	    
	    for (Plataforma plataforma : plataformasAEliminar) {
	    	EliminarPlataforma(plataforma);
	    }
	    
	    for(BloquePiso piso : bloquesDePisoAEliminar) {
	    	EliminarBloquesDePiso(piso);
	    }
	    
	    moverjugador.reiniciarPosicion();
		personajeJugable.setEstadoDelPersonaje(new PersonajePequeño(personajeJugable));
		
		
		System.out.println("La cantidad de enemigos a eliminados son--------:" + MisEnemigos.size());
		System.out.println("La cantidad de powerUps a eliminados son-----------:" + PowerUps.size());
		System.out.println("La cantidad de plataforma a eliminados son----------:" + MisPlataformas.size());
		System.out.println("La cantidad de pisos a eliminados son:---------" + piso.size());
	}
	
	public void AgregarPersonajeJugable(PersonajeJugable p){
		personajeJugable = p;
		miControladorDeVistas.registrarObserverGrafico(personajeJugable.getObserver());
	}
	
	public void AgregarEnemigo(Enemigo EnemigoObtenido){
		MisEnemigos.add(EnemigoObtenido);
		miControladorDeVistas.registrarObserverGrafico(EnemigoObtenido.getObserver());
	}
	
	public void AgregarVacio(Vacio vacio) {
		MisPlataformas.add(vacio);
	}
	public void AgregarPiso(BloquePiso bloquepiso){
		piso.add(bloquepiso);
		//miControladorDeVistas.registrarObserverGrafico(bloquepiso.getObserver());
	}

	public void AgregarPlataforma(Plataforma PlataformaObtenida){
		MisPlataformas.add(PlataformaObtenida);
		miControladorDeVistas.registrarObserverGrafico(PlataformaObtenida.getObserver());
	}
	
	public void agregarBolaDeFuego(BolaDeFuego BolaDeFuegoRecibida) {
		BolasDeFuego.add(BolaDeFuegoRecibida);
		miControladorDeVistas.registrarObserverGrafico(BolaDeFuegoRecibida.getObserver());
	}
	
	public void AgregarPowerUp(PowerUp PowerUpObtenido){
		PowerUps.add(PowerUpObtenido);
		miControladorDeVistas.registrarObserverGrafico(PowerUpObtenido.getObserver());
	}	
		
	public void QuitarEnemigo(Enemigo EnemigoObtenido){
		MisEnemigos.remove(EnemigoObtenido);
		miControladorDeVistas.eliminarObserverGrafico(EnemigoObtenido.getObserver());
	}

	public void EliminarPlataforma(Plataforma PlataformaObtenida){
		MisPlataformas.remove(PlataformaObtenida);
		miControladorDeVistas.eliminarObserverGrafico(PlataformaObtenida.getObserver());
	}

	public void EliminarPowerUp(PowerUp PowerUpObtenido){
		PowerUps.remove(PowerUpObtenido);
		miControladorDeVistas.eliminarObserverGrafico(PowerUpObtenido.getObserver());
	}
	
	public void EliminarBolaDeFuego(BolaDeFuego BolaDeFuegoRecibida){
		BolasDeFuego.remove(BolaDeFuegoRecibida);
		miControladorDeVistas.eliminarObserverGrafico(BolaDeFuegoRecibida.getObserver());
	}
	
	public void EliminarBloquesDePiso(BloquePiso BloquePisoRecibido) {
		piso.remove(BloquePisoRecibido);
	}
	
	public PersonajeJugable getPersonajeJugable() {
		return personajeJugable;
	}
	
	public CopyOnWriteArrayList<Enemigo> getEnemigos(){
		return MisEnemigos;
	}	
	
	public CopyOnWriteArrayList<Plataforma> getPlataformas(){
		return MisPlataformas;
	}
	public CopyOnWriteArrayList<PowerUp> getPowerUps(){
		return PowerUps;
	}
	
	public ArrayList<BloquePiso> getBloquePiso(){
		return piso;
	}
	
	public CopyOnWriteArrayList<BolaDeFuego> getBolasDeFuego(){
		return BolasDeFuego;
	}
	
}
