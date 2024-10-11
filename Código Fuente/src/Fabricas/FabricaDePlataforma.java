package Fabricas;

import Plataformas.BloqueDePregunta;
import Plataformas.BloqueSolido;
import Plataformas.Tuberia;
import Plataformas.LadrilloSolido;
import Plataformas.Bandera;
import Plataformas.Vacio;
import Entidades.PiranhaPlant;
import Logica.HitBox;
import PowerUps.PowerUp;

public class FabricaDePlataforma {
	private FabricaDeSprite miFabricaSprite;
	
	public FabricaDePlataforma(FabricaDeSprite fabricaSprite) {
		   miFabricaSprite = fabricaSprite;
	}
	
	public BloqueDePregunta getBloqueDePregunta(int x, int y, HitBox hitbox, int largo, int ancho, PowerUp powerup) {
		   Sprite spriteDeBloqueDePregunta = miFabricaSprite.getBloqueDePregunta();
		   BloqueDePregunta bloquepregunta = new BloqueDePregunta(spriteDeBloqueDePregunta, x, y, hitbox, largo, ancho, powerup);
		   return bloquepregunta;
	}
	
	public BloqueSolido getBloqueSolido(int x, int y, HitBox hitbox, int largo, int ancho) {
		   Sprite spriteDeBloqueSolido = miFabricaSprite.getBloqueSolido();
		   BloqueSolido bloquesolido = new BloqueSolido(spriteDeBloqueSolido, x, y, hitbox, largo, ancho);
		   return bloquesolido;
	}
	
	public Tuberia getTuberia(int x, int y, HitBox hitbox, int largo, int ancho, PiranhaPlant piranhaplant) {
		   Sprite spriteTuberia = miFabricaSprite.getTuberia();
		   Tuberia tuberia = new Tuberia(spriteTuberia, x, y, hitbox, largo, ancho, piranhaplant);
		   return tuberia;
	}
	
	public LadrilloSolido getLadrilloSolido(int x, int y, HitBox hitbox, int largo, int ancho) {
		   Sprite spriteDeLadrilloSolido = miFabricaSprite.getLadrilloSolido();
		   LadrilloSolido ladrilloSolido = new LadrilloSolido(spriteDeLadrilloSolido, x, y, hitbox, largo, ancho);
		   return ladrilloSolido;
	}
	
	public Bandera getBandera(int x, int y, HitBox hitbox, int largo, int ancho) {
		   Sprite spriteDeBandera = miFabricaSprite.getBandera();
		   Bandera bandera = new Bandera(spriteDeBandera, x, y, hitbox, largo, ancho);
		   return bandera;
	}
	
	public Vacio getVacio(int x, int y, HitBox hitbox, int largo, int ancho) {
		   Sprite spriteDeVacio = miFabricaSprite.getVacio();
		   Vacio vacio = new Vacio(spriteDeVacio, x, y, hitbox, largo, ancho);
		   return vacio;
	}
	
	
	
	

}
