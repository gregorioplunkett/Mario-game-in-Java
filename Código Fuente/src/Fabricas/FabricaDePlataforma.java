package Fabricas;

import Plataformas.BloqueDePregunta;
import Plataformas.BloquePiso;
import Plataformas.BloqueSolido;
import Plataformas.Tuberia;
import Plataformas.LadrilloSolido;
import Plataformas.Bandera;
import Plataformas.Vacio;
import Entidades.PiranhaPlant;
import Logica.HitBox;
import Logica.Mapa;
import PowerUps.PowerUp;
import Vista.ControladorDeVistas;
import Vista.Observer;
import Vista.ObserverGrafico;

public class FabricaDePlataforma {
	
	private FabricaDeSprite miFabricaSprite;
	private ControladorDeVistas MiControladorDeVistas;
	private Mapa miMapa;
	
	public FabricaDePlataforma(FabricaDeSprite fabricaSprite, ControladorDeVistas controladorvista, Mapa mapaRecibido) {
		   miFabricaSprite = fabricaSprite;
		   MiControladorDeVistas = controladorvista;
		   miMapa = mapaRecibido;
	}
	
	public BloqueDePregunta getBloqueDePregunta(int x, int y,PowerUp powerup) {
		   Sprite spriteDeBloqueDePregunta = miFabricaSprite.getBloqueDePregunta();
		   BloqueDePregunta bloquepregunta = new BloqueDePregunta(spriteDeBloqueDePregunta, x, y,40,40, powerup,this);
		   ObserverGrafico observerBloquePregunta = new ObserverGrafico(bloquepregunta);
		   bloquepregunta.setObserver(observerBloquePregunta);
		   MiControladorDeVistas.registrarObserverGrafico(observerBloquePregunta);
		   ////////////PROVISORIO////////////
		   bloquepregunta.setFondo(MiControladorDeVistas.getPantallaDeJuego().getFondo());
		   ////////////
		   bloquepregunta.setMapa(miMapa);
		   return bloquepregunta;
	}
	
	public BloqueSolido getBloqueSolido(int x, int y) {
		   Sprite spriteDeBloqueSolido = miFabricaSprite.getBloqueSolido();
		   BloqueSolido bloquesolido = new BloqueSolido(spriteDeBloqueSolido, x, y,40,40);
		   ObserverGrafico observerBloqueSolido = new ObserverGrafico(bloquesolido);
		   bloquesolido.setObserver(observerBloqueSolido);
		   MiControladorDeVistas.registrarObserverGrafico(observerBloqueSolido);
		   ////////////PROVISORIO////////////
		   bloquesolido.setFondo(MiControladorDeVistas.getPantallaDeJuego().getFondo());
		   ////////////
		   bloquesolido.setMapa(miMapa);
		   return bloquesolido;
	}
	
	public Tuberia getTuberia(int x, int y,PiranhaPlant piranhaplant) {
		   Sprite spriteTuberia = miFabricaSprite.getTuberia();
		   Tuberia tuberia = new Tuberia(spriteTuberia, x, y,57,57 ,piranhaplant);
		   ObserverGrafico observerTuberia = new ObserverGrafico(tuberia);
		   tuberia.setObserver(observerTuberia); 
		   MiControladorDeVistas.registrarObserverGrafico(observerTuberia);
		   ////////////PROVISORIO////////////
		   tuberia.setFondo(MiControladorDeVistas.getPantallaDeJuego().getFondo());
		   ////////////
		   tuberia.setMapa(miMapa);
		   return tuberia;
	}
	
	public LadrilloSolido getLadrilloSolido(int x, int y) {
		   Sprite spriteDeLadrilloSolido = miFabricaSprite.getLadrilloSolido();
		   LadrilloSolido ladrilloSolido = new LadrilloSolido(spriteDeLadrilloSolido, x, y,40,40);
		   ObserverGrafico observerLadrilloSolido = new ObserverGrafico(ladrilloSolido);
		   ladrilloSolido.setObserver(observerLadrilloSolido);
		   MiControladorDeVistas.registrarObserverGrafico(observerLadrilloSolido);
		   ////////////PROVISORIO////////////
		   ladrilloSolido.setFondo(MiControladorDeVistas.getPantallaDeJuego().getFondo());
		   ////////////
		   ladrilloSolido.setMapa(miMapa);
		   return ladrilloSolido;
	}
	
	public Bandera getBandera(int x, int y) {
		   Sprite spriteDeBandera = miFabricaSprite.getBandera();
		   Bandera bandera = new Bandera(spriteDeBandera, x, y,57,57);
		   ObserverGrafico observerBandera = new ObserverGrafico(bandera);
		   bandera.setObserver(observerBandera);
		   MiControladorDeVistas.registrarObserverGrafico(observerBandera);
		   ////////////PROVISORIO////////////
		   bandera.setFondo(MiControladorDeVistas.getPantallaDeJuego().getFondo());
		   ////////////
		   bandera.setMapa(miMapa);
		   return bandera;
	}
	
	public Vacio getVacio(int x, int y) {
		   Sprite spriteDeVacio = miFabricaSprite.getVacio();
		   Vacio vacio = new Vacio(spriteDeVacio, x, y,160,40);
		   vacio.setMapa(miMapa);
		   return vacio;
	}
	
	public BloquePiso getBloquePiso(int x, int y) {
		   Sprite spriteDeBloqueSolido = miFabricaSprite.getBloquePiso();
		   BloquePiso bloquepiso = new BloquePiso(spriteDeBloqueSolido, x, y, 11312,200);
		   bloquepiso.setMapa(miMapa);
		   return bloquepiso;
	}

}
