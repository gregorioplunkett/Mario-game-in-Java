package Fabricas;

import Plataformas.BloqueDePregunta;
import Plataformas.BloqueEscalera;
import Plataformas.BloquePiso;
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
	
	public BloqueDePregunta getBloqueDePregunta(int x, int y,PowerUp powerup) {
		   Sprite spriteDeBloqueDePregunta = miFabricaSprite.getBloqueDePregunta();
		   BloqueDePregunta bloquepregunta = new BloqueDePregunta(spriteDeBloqueDePregunta, x, y, powerup);
		   return bloquepregunta;
	}
	
	public BloqueSolido getBloqueSolido(int x, int y) {
		   Sprite spriteDeBloqueSolido = miFabricaSprite.getBloqueSolido();
		   BloqueSolido bloquesolido = new BloqueSolido(spriteDeBloqueSolido, x, y);
		   return bloquesolido;
	}
	
	public Tuberia getTuberia(int x, int y,PiranhaPlant piranhaplant) {
		   Sprite spriteTuberia = miFabricaSprite.getTuberia();
		   Tuberia tuberia = new Tuberia(spriteTuberia, x, y, piranhaplant);
		   return tuberia;
	}
	
	public LadrilloSolido getLadrilloSolido(int x, int y) {
		   Sprite spriteDeLadrilloSolido = miFabricaSprite.getLadrilloSolido();
		   LadrilloSolido ladrilloSolido = new LadrilloSolido(spriteDeLadrilloSolido, x, y);
		   return ladrilloSolido;
	}
	
	public Bandera getBandera(int x, int y) {
		   Sprite spriteDeBandera = miFabricaSprite.getBandera();
		   Bandera bandera = new Bandera(spriteDeBandera, x, y);
		   return bandera;
	}
	
	public Vacio getVacio(int x, int y) {
		   Sprite spriteDeVacio = miFabricaSprite.getVacio();
		   Vacio vacio = new Vacio(spriteDeVacio, x, y);
		   return vacio;
	}
	
	public BloquePiso getBloquePiso(int x, int y) {
		   Sprite spriteDeBloquePiso = miFabricaSprite.getBloquePiso();
		   BloquePiso bloquepiso = new BloquePiso(spriteDeBloquePiso, x, y);
		   return bloquepiso;
	}
	
	public BloqueEscalera getBloqueEscalera(int x, int y) {
		   Sprite spriteDeBloqueEscalera = miFabricaSprite.getBloqueEscalera();
		   BloqueEscalera bloqueescalera = new BloqueEscalera(spriteDeBloqueEscalera, x, y);
		   return bloqueescalera;
	}

}
