package Logica;

import java.util.ArrayList;

import Entidades.Enemigo;
import Entidades.Goomba;
import Entidades.KoopaTroopa;
import Plataformas.BloqueDePregunta;
import Plataformas.BloqueSolido;
import Plataformas.LadrilloSolido;
import Plataformas.Plataforma;
import Plataformas.Tuberia;
import PowerUps.PowerUp;
import Entidades.PersonajeJugable;


public class Mapa {
	private ArrayList<Enemigo> MisEnemigos;
	private ArrayList<Plataforma> MisPlataformas;
	private PersonajeJugable personajeJugable;
	private ArrayList<PowerUp> PowerUps;
	
	//ListasProvisiorias
	private ArrayList<LadrilloSolido> MisPlataformasLadrillo;
	private ArrayList<BloqueDePregunta> MisPlataformaBloquePregunta;
	private ArrayList<Goomba> MisEnemigosGoomba;
	private ArrayList<KoopaTroopa> MisEnemigosKoopa;
	private ArrayList<BloqueSolido> MisPlataformasBloqueSolido;
	private ArrayList<Tuberia> MisPlataformasTuberia;
	

	public Mapa(){
		MisEnemigos = new ArrayList<>();
		MisPlataformas = new ArrayList<>();
		PowerUps = new ArrayList<>();
		
		//provisorio
		MisPlataformasLadrillo = new ArrayList<>();
		MisPlataformaBloquePregunta = new ArrayList<>();
		MisEnemigosGoomba = new ArrayList<>();
		MisEnemigosKoopa = new ArrayList<>();
		MisPlataformasBloqueSolido = new ArrayList<>();
		MisPlataformasTuberia = new ArrayList<>();
		personajeJugable = null;
	}
	
	public void AgregarPersonajeJugable(PersonajeJugable p){
		personajeJugable = p;
	}
	
	//Metodos Provisorios
	public void AgregarLadrillo(LadrilloSolido ladrilloObtenido){
		MisPlataformasLadrillo.add(ladrilloObtenido);
	}
	
	public void AgregarBloquePregunta(BloqueDePregunta bloquePregunta){
		MisPlataformaBloquePregunta.add(bloquePregunta);
	}
	
	public void AgregarGoomba(Goomba goomba) {
		MisEnemigosGoomba.add(goomba);
	}
	
	public void AgregarKoopa(KoopaTroopa koopa) {
		MisEnemigosKoopa.add(koopa);
	}
	
	public void AgregarBloqueSolido(BloqueSolido bloqueSolido) {
		MisPlataformasBloqueSolido.add(bloqueSolido);
	}
	
	public void AgregarTuberia(Tuberia tuberia) {
		MisPlataformasTuberia.add(tuberia);
	}			
	//
	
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
	
	
	//Metodos Provisorios 
	public ArrayList<LadrilloSolido> getPlataformasLadrillos(){
		return MisPlataformasLadrillo;
	}
	
	public ArrayList<BloqueDePregunta> getPlataformasBloquePregunta(){
		return MisPlataformaBloquePregunta;
	}
	
	public ArrayList<Goomba> getEnemigosGoomba(){
		return MisEnemigosGoomba;
	}
	
	public ArrayList<KoopaTroopa> getEnemigosKoopa(){
		return MisEnemigosKoopa;
	}
	
	public ArrayList<BloqueSolido> getPlataformasBloqueSolido(){
		return MisPlataformasBloqueSolido;
	}
	
	public ArrayList<Tuberia> getPlataformasTuberia(){
		return MisPlataformasTuberia;
	}
}
