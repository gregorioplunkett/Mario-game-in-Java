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

	public void AgregarEnemigo(Enemigo e){
		MisEnemigos.add(e);
	}

	public void QuitarEnemigo(Enemigo e){
		MisEnemigos.remove(e);
	}

	public void AgregarPlataforma(Plataforma p){
		MisPlataformas.add(p);
	}

	public void EliminarPlataforma(Plataforma p){
		MisPlataformas.remove(p);
	}

	public void AgregarPowerUp(PowerUp pw){
		PowerUps.add(pw);
	}
	
	public void EliminarPowerUp(PowerUp pw){
		PowerUps.remove(pw);
	}
}
