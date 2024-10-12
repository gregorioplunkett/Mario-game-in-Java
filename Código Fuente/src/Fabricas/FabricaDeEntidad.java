package Fabricas;

import Entidades.PersonajeJugable;
import Entidades.KoopaTroopa;
import Entidades.Goomba;
import Entidades.BuzzyBeetle;
import Entidades.Lakitu;
import Entidades.Spiny;
import Logica.HitBox;
import Entidades.PiranhaPlant;
import Estados.EstadoKoopaTroopa;
import Estados.EstadoBuzzyBeetle;



public class FabricaDeEntidad {
	private FabricaDeSprite miFabricaSprite;
	
	public FabricaDeEntidad(FabricaDeSprite fabricaSprite) {
		   miFabricaSprite = fabricaSprite;
	}
	
	public PersonajeJugable getPersonajeJugable(int x, int y, int vida, int puntosDePersonajeJugable) {
		   Sprite spriteDePersonajeJugable = miFabricaSprite.getPersonajeJugable();
		   PersonajeJugable personajejugable = new PersonajeJugable(spriteDePersonajeJugable, x, y, vida, puntosDePersonajeJugable);
		   return personajejugable;
	}
	
	public KoopaTroopa getKoopaTroopa(int x, int y, int puntosAsociados, EstadoKoopaTroopa estadoKoopa) {
		   Sprite spriteKoopaTroopa = miFabricaSprite.getKoopaTroopa();
		   KoopaTroopa koopatroopa = new KoopaTroopa(spriteKoopaTroopa, x, y,puntosAsociados, estadoKoopa);
		   return koopatroopa;
	}
	
	public Goomba getGoomba (int x, int y,int puntosAsociados) {
		   Sprite spriteGoomba = miFabricaSprite. getGoomba();
		   Goomba goomba = new Goomba(spriteGoomba, x, y,puntosAsociados);
		   return goomba;
	}
	
	public BuzzyBeetle getBuzzyBeetle(int x, int y,int puntosAsociados, EstadoBuzzyBeetle estadobuzzy) {
		   Sprite spriteBuzzyBeetle = miFabricaSprite.getBuzzyBeetle();
		   BuzzyBeetle buzzybeetle = new BuzzyBeetle(spriteBuzzyBeetle, x, y, puntosAsociados, estadobuzzy);
		   return buzzybeetle;
	}
	
	public Lakitu getLakitu (int x, int y,int puntosAsociados) {
		   Sprite spriteLakitu = miFabricaSprite.getLakitu();
		   Lakitu lakitu = new Lakitu(spriteLakitu, x, y,puntosAsociados);
		   return lakitu;
	}
	
	public Spiny getSpiny(int x, int y, int puntosAsociados) {
		   Sprite spriteSpiny = miFabricaSprite. getSpiny();
		   Spiny spiny = new Spiny (spriteSpiny, x, y,puntosAsociados);
		   return spiny;
	}
	
	public PiranhaPlant getPiranhaPlant(int x, int y,int puntosAsociados) {
		   Sprite spritePiranhaPlant = miFabricaSprite.getPiranhaPlant();
		   PiranhaPlant piranhaplant = new PiranhaPlant (spritePiranhaPlant, x, y, puntosAsociados);
		   return piranhaplant;
	}
	
}
