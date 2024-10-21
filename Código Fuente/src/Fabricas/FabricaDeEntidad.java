package Fabricas;

import Entidades.PersonajeJugable;
import Entidades.KoopaTroopa;
import Entidades.Goomba;
import Entidades.BuzzyBeetle;
import Entidades.Lakitu;
import Entidades.Spiny;
import Logica.HitBox;
import Vista.ObserverGrafico;
import Entidades.PiranhaPlant;
import Estados.EstadoKoopaTroopa;
import Estados.EstadoBuzzyBeetle;



public class FabricaDeEntidad {
	private FabricaDeSprite miFabricaSprite;
	
	public FabricaDeEntidad(FabricaDeSprite fabricaSprite) {
		   miFabricaSprite = fabricaSprite;
	}
	
	public PersonajeJugable getPersonajeJugable(int x, int y, int vida) {
		   Sprite spriteDePersonajeJugable = miFabricaSprite.getPersonajeJugablePequeñoOrientacionDerecha();
		   PersonajeJugable personajejugableDerecha = new PersonajeJugable(spriteDePersonajeJugable, x, y);
		   ObserverGrafico observerPersonajeJugableDerecha = new ObserverGrafico(personajejugableDerecha);
		   personajejugableDerecha.setObserver(observerPersonajeJugableDerecha);
		   return personajejugableDerecha;
	}
	
	
	public KoopaTroopa getKoopaTroopa(int x, int y) {
		   Sprite spriteKoopaTroopa = miFabricaSprite. getKoopaTroopaCaminandoAizquierda();
		   KoopaTroopa koopatroopaIzquierda = new KoopaTroopa(spriteKoopaTroopa, x, y,90);
		   ObserverGrafico observerKoopaTroopaIzquierda = new ObserverGrafico(koopatroopaIzquierda);
		   koopatroopaIzquierda.setObserver(observerKoopaTroopaIzquierda);
		   return koopatroopaIzquierda;
	}

	public Goomba getGoomba (int x, int y) {
		   Sprite spriteGoomba = miFabricaSprite. getGoomba();
		   Goomba goomba = new Goomba(spriteGoomba, x, y,60);
		   return goomba;
	}
	
	public BuzzyBeetle getBuzzyBeetle(int x, int y) {
		   Sprite spriteBuzzyBeetle = miFabricaSprite.getBuzzyBeetleCaminandoAizquierda();
		   BuzzyBeetle buzzybeetleIzquierda = new BuzzyBeetle(spriteBuzzyBeetle, x, y,60);
		   return buzzybeetleIzquierda;
	}
	
	public Lakitu getLakitu(int x, int y) {
		   Sprite spriteLakitu = miFabricaSprite.getLakituOrientacionIzquierda();
		   Lakitu lakituIzquierda = new Lakitu(spriteLakitu, x, y,60);
		   return lakituIzquierda;
	}
	
	public Spiny getSpiny(int x, int y) {
		   Sprite spriteSpinyIzquierda = miFabricaSprite.getSpinyOrientacionIzquierda();
		   Spiny spinyIzquierda = new Spiny (spriteSpinyIzquierda, x, y,60);
		   return spinyIzquierda;
	}
	
	public PiranhaPlant getPiranhaPlant(int x, int y) {
		   Sprite spritePiranhaPlant = miFabricaSprite.getPiranhaPlant();
		   PiranhaPlant piranhaplant = new PiranhaPlant (spritePiranhaPlant, x, y,30);
		   return piranhaplant;
	}
	
	
}

