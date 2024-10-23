package Logica;

import java.util.ArrayList;
import java.util.Iterator;

import Entidades.BuzzyBeetle;
import Entidades.Enemigo;
import Entidades.Goomba;
import Entidades.KoopaTroopa;
import Entidades.Lakitu;
import Plataformas.BloqueDePregunta;
import Plataformas.BloqueSolido;
import Plataformas.LadrilloSolido;
import Plataformas.Plataforma;
import Plataformas.Tuberia;
import PowerUps.PowerUp;
import Vista.PantallaDeJuego;
import Entidades.PersonajeJugable;


public class Mapa {
	private ArrayList<Enemigo> MisEnemigos;
	private ArrayList<Plataforma> MisPlataformas;
	private PersonajeJugable personajeJugable;
	private ArrayList<PowerUp> PowerUps;
	
	private PantallaDeJuego pantallaJuego;

	public Mapa(){
		MisEnemigos = new ArrayList<>();
		MisPlataformas = new ArrayList<>();
		PowerUps = new ArrayList<>();
	}
	
	
	public void setPantallaJuego(PantallaDeJuego pantallajuego) {
		pantallaJuego = pantallajuego;
	}
	
	public  PantallaDeJuego getPantallaJuego() {
		return pantallaJuego;
	}
	
	public void AgregarPersonajeJugable(PersonajeJugable p){
		personajeJugable = p;
	}
	
	public void AgregarEnemigo(Enemigo EnemigoObtenido){
		MisEnemigos.add(EnemigoObtenido);
	}

	public void AgregarPlataforma(Plataforma PlataformaObtenida){
		MisPlataformas.add(PlataformaObtenida);
	}
	
	public void AgregarPowerUp(PowerUp PowerUpObtenido){
		PowerUps.add(PowerUpObtenido);
	}
	
	public void QuitarEnemigo(Enemigo EnemigoObtenido){
		MisEnemigos.remove(EnemigoObtenido);
	}

	public void EliminarPlataforma(Plataforma PlataformaObtenida){
		MisPlataformas.remove(PlataformaObtenida);
	}

	public void EliminarPowerUp(PowerUp PowerUpObtenido){
		PowerUps.remove(PowerUpObtenido);
	}
	
	
	public void ActualizarPowerUps() {
		Iterator<PowerUp> iterador = PowerUps.iterator();
		while(iterador.hasNext()) {
			PowerUp powerup = iterador.next();
			if(powerup.FueUsado()) {
				iterador.remove();
			}
		}
	}
	
	public void ActualizarPlataformas() {
		Iterator<Plataforma> iterador = MisPlataformas.iterator();
		while(iterador.hasNext()) {
			Plataforma plataformas = iterador.next();
			if(plataformas.EstaRoto()) {
				iterador.remove();
			}
		}
	}
	
	public void ActualizarEnemigos() {
		Iterator<Enemigo> iterador = MisEnemigos.iterator();
	    while (iterador.hasNext()) {
	        Enemigo enemigo = iterador.next();
	        if (enemigo.estaVivo()==false) {
	            iterador.remove();
	        }
	    }
	}
	
	
	public PersonajeJugable getPersonajeJugable() {
		return personajeJugable;
	}
	
	public ArrayList<Enemigo> getEnemigos(){
		return MisEnemigos;
	}	
	public ArrayList<Plataforma> getPlataformas(){
		return MisPlataformas;
	}
	public ArrayList<PowerUp> getPowerUps(){
		return PowerUps;
	}
	
	
	
}
