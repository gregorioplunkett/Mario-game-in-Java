package Logica;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

import Entidades.BuzzyBeetle;
import Entidades.Enemigo;
import Entidades.Goomba;
import Entidades.KoopaTroopa;
import Entidades.Lakitu;
import Plataformas.BloqueDePregunta;
import Plataformas.BloquePiso;
import Plataformas.BloqueSolido;
import Plataformas.LadrilloSolido;
import Plataformas.Plataforma;
import Plataformas.Tuberia;
import PowerUps.PowerUp;
import Vista.PantallaDeJuego;
import Entidades.PersonajeJugable;


public class Mapa {
	private CopyOnWriteArrayList<Enemigo> MisEnemigos;
	private ArrayList<Plataforma> MisPlataformas;
	private PersonajeJugable personajeJugable;
	private ArrayList<PowerUp> PowerUps;
	private ArrayList<BloquePiso> piso;
	
	private PantallaDeJuego pantallaJuego;

	public Mapa(){
		MisEnemigos = new CopyOnWriteArrayList<>();
		MisPlataformas = new ArrayList<>();
		PowerUps = new ArrayList<>();
		piso = new ArrayList<>();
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
	
	public void AgregarPiso(BloquePiso bloquepiso){
		piso.add(bloquepiso);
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
	
	public CopyOnWriteArrayList<Enemigo> getEnemigos(){
		return MisEnemigos;
	}	
	public ArrayList<Plataforma> getPlataformas(){
		return MisPlataformas;
	}
	public ArrayList<PowerUp> getPowerUps(){
		return PowerUps;
	}
	
	public ArrayList<BloquePiso> getBloquePiso(){
		return piso;
	}
	
	
}
