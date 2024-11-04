package Fabricas;

import Plataformas.BloqueDePregunta;
import Plataformas.BloquePiso;
import Plataformas.BloqueSolido;
import Plataformas.Tuberia;
import Plataformas.LadrilloSolido;
import Plataformas.Bandera;
import Plataformas.Vacio;
import Entidades.PiranhaPlant;
import Logica.Mapa;
import PowerUps.PowerUp;
import Vista.ControladorDeVistas;
import Vista.ObserverGrafico;

public class FabricaDePlataforma {
	
	private FabricaDeSprite miFabricaSprite;

	public FabricaDePlataforma(FabricaDeSprite fabricaSprite) {
		   miFabricaSprite = fabricaSprite;
	}
	
	public BloqueDePregunta getBloqueDePregunta(int x, int y, PowerUp powerUpRecibido) {
		   Sprite spriteDeBloqueDePregunta = miFabricaSprite.getBloqueDePregunta();
		   BloqueDePregunta nuevoBloquePregunta = new BloqueDePregunta(spriteDeBloqueDePregunta, x, y, 40, 40, powerUpRecibido, miFabricaSprite);
		   ObserverGrafico observerBloquePregunta = new ObserverGrafico(nuevoBloquePregunta);
		   nuevoBloquePregunta.setObserver(observerBloquePregunta);
		   return nuevoBloquePregunta;
	}
	
	public BloqueSolido getBloqueSolido(int x, int y) {
		   Sprite spriteDeBloqueSolido = miFabricaSprite.getBloqueSolido();
		   BloqueSolido nuevoBloqueSolido = new BloqueSolido(spriteDeBloqueSolido, x, y, 40, 40);
		   ObserverGrafico observerBloqueSolido = new ObserverGrafico(nuevoBloqueSolido);
		   nuevoBloqueSolido.setObserver(observerBloqueSolido);
		   return nuevoBloqueSolido;
	}
	
	public Tuberia getTuberia(int x, int y,PiranhaPlant piranhaplant) {
		   Sprite spriteTuberia = miFabricaSprite.getTuberia();
		   Tuberia nuevaTuberia = new Tuberia(spriteTuberia, x, y, 65, 90, piranhaplant);
		   ObserverGrafico observerTuberia = new ObserverGrafico(nuevaTuberia);
		   nuevaTuberia.setObserver(observerTuberia); 
		   return nuevaTuberia;
	}
	
	public LadrilloSolido getLadrilloSolido(int x, int y) {
		   Sprite spriteDeLadrilloSolido = miFabricaSprite.getLadrilloSolido();
		   LadrilloSolido nuevoLadrilloSolido = new LadrilloSolido(spriteDeLadrilloSolido, x, y,40,40);
		   ObserverGrafico observerLadrilloSolido = new ObserverGrafico(nuevoLadrilloSolido);
		   nuevoLadrilloSolido.setObserver(observerLadrilloSolido);
		   return nuevoLadrilloSolido;
	}
	
	public Bandera getBandera(int x, int y) {
		   Sprite spriteDeBandera = miFabricaSprite.getBandera();
		   Bandera nuevaBandera = new Bandera(spriteDeBandera, x, y,57,1000);
		   ObserverGrafico observerBandera = new ObserverGrafico(nuevaBandera);
		   nuevaBandera.setObserver(observerBandera);		   
		   return nuevaBandera;
	}
	
	public Vacio getVacio(int x, int y) {
		   Vacio nuevoVacio = new Vacio(null, x, y, 240, 40);
		   return nuevoVacio;
	}
	
	public BloquePiso getBloquePiso(int x, int y) {
		   Sprite spriteDeBloqueSolido = miFabricaSprite.getBloquePiso();
		   BloquePiso nuevoBloquePiso = new BloquePiso(spriteDeBloqueSolido, x, y, 1200, 2000);
		   return nuevoBloquePiso;
	}

}
