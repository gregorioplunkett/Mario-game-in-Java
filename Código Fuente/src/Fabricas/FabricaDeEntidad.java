package Fabricas;

import Entidades.*;
import Vista.*;
import Entidades.PiranhaPlant;

public class FabricaDeEntidad {
	private FabricaDeSprite miFabricaSprite;
	
	public FabricaDeEntidad(FabricaDeSprite fabricaSprite) {
		   miFabricaSprite = fabricaSprite;
	}
	
	public PersonajeJugable getPersonajeJugable(int x, int y) {
		   Sprite spriteDePersonajeJugable = miFabricaSprite.getPersonajeJugablePequeñoOrientacionDerecha();
		   PersonajeJugable personajejugable = new PersonajeJugable(spriteDePersonajeJugable, x, y,32,64, miFabricaSprite);
		   ObserverGrafico observerPersonajeJugable = new ObserverGrafico(personajejugable);
		   personajejugable.setObserver(observerPersonajeJugable);
		   return personajejugable; 
	}
	
	
	public KoopaTroopa getKoopaTroopa(int x, int y) {
		   Sprite spriteKoopaTroopa = miFabricaSprite.getKoopaTroopaCaminandoAizquierda();
		   KoopaTroopa koopaTroopaEnemigo = new KoopaTroopa(spriteKoopaTroopa, x, y,miFabricaSprite);
		   ObserverGrafico observerKoopaTroopa = new ObserverGrafico(koopaTroopaEnemigo);
		   koopaTroopaEnemigo.setObserver(observerKoopaTroopa);
		   return koopaTroopaEnemigo;
	}

	public Goomba getGoomba (int x, int y) {
		   Sprite spriteGoomba = miFabricaSprite.getGoomba();
		   Goomba goombaEnemigo = new Goomba(spriteGoomba, x, y);
		   ObserverGrafico observerGoomba = new ObserverGrafico(goombaEnemigo);
		   goombaEnemigo.setObserver(observerGoomba);
		   return goombaEnemigo; 
	}
	
	public BuzzyBeetle getBuzzyBeetle(int x, int y) {
		   Sprite spriteBuzzyBeetle = miFabricaSprite.getBuzzyBeetleCaminandoAizquierda();
		   BuzzyBeetle buzzyBeetleEnemigo = new BuzzyBeetle(spriteBuzzyBeetle, x, y,miFabricaSprite);
		   ObserverGrafico observerBuzzybeetleIzquierda = new ObserverGrafico(buzzyBeetleEnemigo);
		   buzzyBeetleEnemigo.setObserver(observerBuzzybeetleIzquierda); 
		   return buzzyBeetleEnemigo;
	}
	
	public Lakitu getLakitu(int x, int y) {
		   Sprite spriteLakitu = miFabricaSprite.getLakituOrientacionIzquierda();
		   Lakitu lakituEnemigo = new Lakitu(spriteLakitu, x, y,miFabricaSprite);
		   ObserverGrafico observerLakitu = new ObserverGrafico(lakituEnemigo);
		   lakituEnemigo.setObserver(observerLakitu);
		   return lakituEnemigo;
	}
	
	
	public PiranhaPlant getPiranhaPlant(int x, int y) {
		   Sprite spritePiranhaPlant = miFabricaSprite.getPiranhaPlant();
		   PiranhaPlant piranhaPlantEnemigo = new PiranhaPlant (spritePiranhaPlant, x, y);
		   ObserverGrafico observerPiranhaPlant  = new ObserverGrafico(piranhaPlantEnemigo);
		   piranhaPlantEnemigo.setObserver(observerPiranhaPlant);
		   return piranhaPlantEnemigo;
	}
	
	public Spiny getSpiny(int x, int y) {
	       Sprite spriteSpiny = miFabricaSprite.getSpinyOrientacionIzquierda();
	       Spiny spinyEnemigo = new Spiny (spriteSpiny, x, y,miFabricaSprite);
	       ObserverGrafico observerSpiny = new ObserverGrafico(spinyEnemigo);
	       spinyEnemigo.setObserver(observerSpiny);
	       return spinyEnemigo;
	}
	
	
}
