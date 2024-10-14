package Logica;

import java.util.ArrayList;

import Entidades.Enemigo;
import Plataformas.Plataforma;
import PowerUps.PowerUp;
import Entidades.PersonajeJugable;


public class Mapa {
	private ArrayList<Enemigo> MisEnemigos;
	private ArrayList<Plataforma> MisPlataformas;
	private PersonajeJugable personajeJugable;
	private ArrayList<PowerUp> PowerUps;

	public Mapa(){
		MisEnemigos = new ArrayList<>();
		MisPlataformas = new ArrayList<>();
		PowerUps = new ArrayList<>();
		personajeJugable = null;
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
