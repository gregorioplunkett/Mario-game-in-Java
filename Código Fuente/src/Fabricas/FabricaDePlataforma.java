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
	
	public FabricaDePlataforma(FabricaDeSprite fabricaSprite) {
		   miFabricaSprite = fabricaSprite;
	}
	
	public BloqueDePregunta getBloqueDePregunta(int x, int y,PowerUp powerup) {
		   Sprite spriteDeBloqueDePregunta = miFabricaSprite.getBloqueDePregunta();
		   BloqueDePregunta bloquepregunta = new BloqueDePregunta(spriteDeBloqueDePregunta, x, y,40,40, powerup,miFabricaSprite);
		   ObserverGrafico observerBloquePregunta = new ObserverGrafico(bloquepregunta);
		   bloquepregunta.setObserver(observerBloquePregunta);
		   return bloquepregunta;
	}
	
	public BloqueSolido getBloqueSolido(int x, int y) {
		   Sprite spriteDeBloqueSolido = miFabricaSprite.getBloqueSolido();
		   BloqueSolido bloquesolido = new BloqueSolido(spriteDeBloqueSolido, x, y,40,40);
		   ObserverGrafico observerBloqueSolido = new ObserverGrafico(bloquesolido);
		   bloquesolido.setObserver(observerBloqueSolido);
		   return bloquesolido;
	}
	
	public Tuberia getTuberia(int x, int y,PiranhaPlant piranhaplant) {
		   Sprite spriteTuberia = miFabricaSprite.getTuberia();
		   Tuberia tuberia = new Tuberia(spriteTuberia, x, y,57,200 ,piranhaplant);
		   ObserverGrafico observerTuberia = new ObserverGrafico(tuberia);
		   tuberia.setObserver(observerTuberia); 
		   return tuberia;
	}
	
	public LadrilloSolido getLadrilloSolido(int x, int y) {
		   Sprite spriteDeLadrilloSolido = miFabricaSprite.getLadrilloSolido();
		   LadrilloSolido ladrilloSolido = new LadrilloSolido(spriteDeLadrilloSolido, x, y,40,40);
		   ObserverGrafico observerLadrilloSolido = new ObserverGrafico(ladrilloSolido);
		   ladrilloSolido.setObserver(observerLadrilloSolido);
		   return ladrilloSolido;
	}
	
	public Bandera getBandera(int x, int y) {
		   Sprite spriteDeBandera = miFabricaSprite.getBandera();
		   Bandera bandera = new Bandera(spriteDeBandera, x, y,57,1000);
		   ObserverGrafico observerBandera = new ObserverGrafico(bandera);
		   bandera.setObserver(observerBandera);		   
		   return bandera;
	}
	
	public Vacio getVacio(int x, int y) {
		   Vacio vacio = new Vacio(null, x, y,240,40);
		   System.out.println("EL VACIO ESTA EN X:"+" "+x+","+" "+"Y:"+" "+y);
		//   ObserverGrafico observerVacio = new ObserverGrafico(vacio);
		//   vacio.setObserver(observerVacio);
		   return vacio;
	}
	
	public BloquePiso getBloquePiso(int x, int y) {
		   Sprite spriteDeBloqueSolido = miFabricaSprite.getBloquePiso();
		   BloquePiso bloquepiso = new BloquePiso(spriteDeBloqueSolido, x, y, 1200,2000);
		//   ObserverGrafico observerPiso = new ObserverGrafico(bloquepiso);
		//   bloquepiso.setObserver(observerPiso);
		   //bloquepiso.setMapa(miMapa);
		   return bloquepiso;
	}

}
