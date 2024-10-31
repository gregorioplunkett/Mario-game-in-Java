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
	private CopyOnWriteArrayList<Vacio> bloquesvacio;
	
	private Mover_Jugador moverjugador;

	public Mapa(){
		MisEnemigos = new CopyOnWriteArrayList<>();
		MisPlataformas = new CopyOnWriteArrayList<>();
		PowerUps = new CopyOnWriteArrayList<>();
		piso = new ArrayList<>();
		BolasDeFuego = new CopyOnWriteArrayList<>();
		bloquesvacio = new CopyOnWriteArrayList<>();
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
		
		System.out.println("Resetear: Antes de eliminar");
	    System.out.println("Enemigos: " + MisEnemigos.size());
	    System.out.println("PowerUps: " + PowerUps.size());
	    System.out.println("Plataformas: " + MisPlataformas.size());
		    
		List<Enemigo> enemigosAEliminar = new ArrayList<>(MisEnemigos);
	    List<PowerUp> powerUpsAEliminar = new ArrayList<>(PowerUps);
	    List<Plataforma> plataformasAEliminar = new ArrayList<>(MisPlataformas);
	    
	    for (Enemigo enemigo : enemigosAEliminar) {
	    	System.out.println("Mi observer es: " +enemigo.getObserver() + "y soy un bloque: "+enemigo.getClass());
	        QuitarEnemigo(enemigo);
	    }
	    for (PowerUp powerUp : powerUpsAEliminar) {
	    	System.out.println("Mi observer es: " +powerUp.getObserver() + "y soy un bloque: "+powerUp.getClass());
	        EliminarPowerUp(powerUp);
	    }
	    
	    for (Plataforma plataforma : plataformasAEliminar) {
	        EliminarPlataforma(plataforma);
	    }
	    
	    piso.clear();
	    bloquesvacio.clear();
	    
	    
	    moverjugador.reiniciarPosicion();
		personajeJugable.setEstadoDelPersonaje(new PersonajePequeño(personajeJugable));
		
		// this.getControladorDeVistas().setMapa(this);     CAPAZ HAY QUE USAR ALGO DE ESTO PARA QUE DESPAWNEEN LOS BLOQUES QUE QUEDAN
		//	this.getControladorDeVistas().notify();
		
		System.out.println("Resetear: Después de eliminar");
	    System.out.println("Enemigos: " + MisEnemigos.size());
	    System.out.println("PowerUps: " + PowerUps.size());
	    System.out.println("Plataformas: " + MisPlataformas.size());
	    
	}
	
	public void AgregarVacio(Vacio vacio) {
		bloquesvacio.add(vacio);
	}
	
	public void AgregarPersonajeJugable(PersonajeJugable p){
		personajeJugable = p;
	}
	
	public void AgregarEnemigo(Enemigo EnemigoObtenido){
		MisEnemigos.add(EnemigoObtenido);
	}
	
	public void AgregarPiso(BloquePiso bloquepiso){
		piso.add(bloquepiso);
	}

	public void AgregarPlataforma(Plataforma PlataformaObtenida){
		MisPlataformas.add(PlataformaObtenida);
	}
	
	public void agregarBolaDeFuego(BolaDeFuego BolaDeFuegoRecibida) {
		BolasDeFuego.add(BolaDeFuegoRecibida);
	}
	
	public void AgregarPowerUp(PowerUp PowerUpObtenido){
		PowerUps.add(PowerUpObtenido);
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
