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
	
	public PersonajeJugable getPersonajeJugable(int x, int y, int vida, HitBox hitbox, EstadoPersonaje estadopersonaje, int puntosDePersonajeJugable) {
		   Sprite spriteDePersonajeJugable = miFabricaSprite.getPersonajeJugable();
		   PersonajeJugable personajejugable = new PersonajeJugable(spriteDePersonajeJugable, x, y, vida, hitbox, estadopersonaje, puntosDePersonajeJugable);
		   return personajejugable;
	}
	
	public KoopaTroopa getKoopaTroopa(int x, int y, HitBox hitbox, int puntosAsociados, EstadoKoopaTroopa estadoKoopa) {
		   Sprite spriteKoopaTroopa = miFabricaSprite.getKoopaTroopa();
		   KoopaTroopa koopatroopa = new KoopaTroopa(spriteKoopaTroopa, x, y, hitbox, puntosAsociados, estadoKoopa);
		   return koopatroopa;
	}
	
	public Goomba getGoomba (int x, int y, HitBox hitbox, int puntosAsociados) {
		   Sprite spriteGoomba = miFabricaSprite. getGoomba();
		   Goomba goomba = new Goomba(spriteGoomba, x, y, hitbox, puntosAsociados);
		   return goomba;
	}
	
	public BuzzyBeetle getBuzzyBeetle(int x, int y, HitBox hitbox, int puntosAsociados, EstadoBuzzyBeetle estadobuzzy) {
		   Sprite spriteBuzzyBeetle = miFabricaSprite.getBuzzyBeetle();
		   BuzzyBeetle buzzybeetle = new BuzzyBeetle(spriteBuzzyBeetle, x, y, hitbox, puntosAsociados, estadobuzzy);
		   return buzzybeetle;
	}
	
	public Lakitu getLakitu (int x, int y, HitBox hitbox, int puntosAsociados) {
		   Sprite spriteLakitu = miFabricaSprite.getLakitu();
		   Lakitu lakitu = new Lakitu(spriteLakitu, x, y, hitbox, puntosAsociados);
		   return lakitu;
	}
	
	public Spiny getSpiny(int x, int y, HitBox hitbox, int puntosAsociados) {
		   Sprite spriteSpiny = miFabricaSprite. getSpiny();
		   Spiny spiny = new Spiny (spriteSpiny, x, y, hitbox, puntosAsociados);
		   return spiny;
	}
	
	public PiranhaPlant getPiranhaPlant(int x, int y, HitBox hitbox, int puntosAsociados) {
		   Sprite spritePiranhaPlant = miFabricaSprite.getPiranhaPlant();
		   PiranhaPlant piranhaplant = new PiranhaPlant (spritePiranhaPlant, x, y, hitbox, puntosAsociados);
		   return piranhaplant;
	}
	
}
