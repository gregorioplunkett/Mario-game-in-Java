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
	
	public PersonajeJugable getPersonajeJugable(int x, int y, int vida) {
		   Sprite spriteDePersonajeJugable = miFabricaSprite.getPersonajeJugable();
		   PersonajeJugable personajejugable = new PersonajeJugable(spriteDePersonajeJugable, x, y, vida);
		   return personajejugable;
	}
	
	public KoopaTroopa getKoopaTroopa(int x, int y) {
		   Sprite spriteKoopaTroopa = miFabricaSprite.getKoopaTroopa();
		   KoopaTroopa koopatroopa = new KoopaTroopa(spriteKoopaTroopa, x, y);
		   return koopatroopa;
	}
	
	public Goomba getGoomba (int x, int y) {
		   Sprite spriteGoomba = miFabricaSprite. getGoomba();
		   Goomba goomba = new Goomba(spriteGoomba, x, y,puntosAsociados);
		   return goomba;
	}
	
	public BuzzyBeetle getBuzzyBeetle(int x, int y) {
		   Sprite spriteBuzzyBeetle = miFabricaSprite.getBuzzyBeetle();
		   BuzzyBeetle buzzybeetle = new BuzzyBeetle(spriteBuzzyBeetle, x, y);
		   return buzzybeetle;
	}
	
	public Lakitu getLakitu (int x, int y) {
		   Sprite spriteLakitu = miFabricaSprite.getLakitu();
		   Lakitu lakitu = new Lakitu(spriteLakitu, x, y);
		   return lakitu;
	}
	
	public Spiny getSpiny(int x, int y) {
		   Sprite spriteSpiny = miFabricaSprite. getSpiny();
		   Spiny spiny = new Spiny (spriteSpiny, x, y);
		   return spiny;
	}
	
	public PiranhaPlant getPiranhaPlant(int x, int y) {
		   Sprite spritePiranhaPlant = miFabricaSprite.getPiranhaPlant();
		   PiranhaPlant piranhaplant = new PiranhaPlant (spritePiranhaPlant, x, y);
		   return piranhaplant;
	}
	
}
