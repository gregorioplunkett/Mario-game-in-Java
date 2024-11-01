package Fabricas;

import ControladoraDeColisiones.ControladorDeColisionesBolaDeFuego;
import ControladoraDeColisiones.ControladorDeColisionesParaEnemigo;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable;
import Entidades.*;
import Logica.HitBox;
import Logica.Mapa;
import Vista.*;
import Entidades.PiranhaPlant;




public class FabricaDeEntidad {
	private FabricaDeSprite miFabricaSprite;
	
	public FabricaDeEntidad(FabricaDeSprite fabricaSprite) {
		   miFabricaSprite = fabricaSprite;
	}
	
	public PersonajeJugable getPersonajeJugable(int x, int y, int vida) {
		   Sprite spriteDePersonajeJugable = miFabricaSprite.getPersonajeJugablePequeñoOrientacionDerecha();
		   PersonajeJugable personajejugable = new PersonajeJugable(spriteDePersonajeJugable, x, y,32,64, miFabricaSprite);
		   ObserverGrafico observerPersonajeJugable = new ObserverGrafico(personajejugable);
		   personajejugable.setObserver(observerPersonajeJugable);
		   return personajejugable;
	}
	
	
	public KoopaTroopa getKoopaTroopa(int x, int y) {
		   Sprite spriteKoopaTroopa = miFabricaSprite. getKoopaTroopaCaminandoAizquierda();
		   KoopaTroopa koopatroopaIzquierda = new KoopaTroopa(spriteKoopaTroopa, x, y,40, 40,miFabricaSprite);
		   ObserverGrafico observerKoopaTroopaIzquierda = new ObserverGrafico(koopatroopaIzquierda);
		   koopatroopaIzquierda.setObserver(observerKoopaTroopaIzquierda);
		   return koopatroopaIzquierda;
	}

	public Goomba getGoomba (int x, int y) {
		   Sprite spriteGoomba = miFabricaSprite. getGoomba();
		   Goomba goomba = new Goomba(spriteGoomba, x, y,40,40);
		   ObserverGrafico observerGoomba = new ObserverGrafico(goomba);
		   goomba.setObserver(observerGoomba);
		   return goomba; 
	}
	
	public BuzzyBeetle getBuzzyBeetle(int x, int y) {
		   Sprite spriteBuzzyBeetle = miFabricaSprite.getBuzzyBeetleCaminandoAizquierda();
		   BuzzyBeetle buzzybeetleIzquierda = new BuzzyBeetle(spriteBuzzyBeetle, x, y,40, 40,miFabricaSprite);
		   ObserverGrafico observerBuzzybeetleIzquierda = new ObserverGrafico(buzzybeetleIzquierda);
		   buzzybeetleIzquierda.setObserver(observerBuzzybeetleIzquierda); 
		   return buzzybeetleIzquierda;
	}
	
	public Lakitu getLakitu(int x, int y) {
		   Sprite spriteLakitu = miFabricaSprite.getLakituOrientacionIzquierda();
		   Lakitu lakituIzquierda = new Lakitu(spriteLakitu, x, y, 40, 40,miFabricaSprite);
		   ObserverGrafico observerLakituIzquierda = new ObserverGrafico(lakituIzquierda);
		   lakituIzquierda.setObserver(observerLakituIzquierda);
		   return lakituIzquierda;
	}
	
	
	public PiranhaPlant getPiranhaPlant(int x, int y) {
		   Sprite spritePiranhaPlant = miFabricaSprite.getPiranhaPlant();
		   PiranhaPlant piranhaplant = new PiranhaPlant (spritePiranhaPlant, x, y,70, 70);
		   ObserverGrafico observerPiranhaPlant  = new ObserverGrafico(piranhaplant);
		   piranhaplant.setObserver(observerPiranhaPlant);
		   return piranhaplant;
	}
	
	public Spiny getSpiny(int x, int y) {
        Sprite spriteSpinyIzquierda = miFabricaSprite.getSpinyOrientacionIzquierda();
        Spiny spinyIzquierda = new Spiny (spriteSpinyIzquierda, x, y,40, 40,miFabricaSprite);
        ObserverGrafico observerSpinyIzquierda = new ObserverGrafico(spinyIzquierda);
        spinyIzquierda.setObserver(observerSpinyIzquierda);
        return spinyIzquierda;
	}
	
	
}
