package Fabricas;

import PowerUps.Estrella;
import PowerUps.Hongo;
import PowerUps.FlorDeFuego;
import PowerUps.HongoDeVida;
import PowerUps.Moneda;
import Logica.HitBox;

public class FabricaDePowerUp {
	
	private FabricaDeSprite MiFabricaSprite;
	
	public FabricaDePowerUp(FabricaDeSprite FabricaDeSprite) {
		this.MiFabricaSprite = FabricaDeSprite;
	}
	
	
	public Estrella getEstrella(int x, int y) {
		Sprite spriteDeEstrella = MiFabricaSprite.getEstrella();
		Estrella estrella = new Estrella(spriteDeEstrella,x,y);
		return estrella;
	}
	
	public Hongo getHongo(int x, int y) {
		Sprite spriteDeHongo = MiFabricaSprite.getHongo();
		Hongo hongo = new Hongo(spriteDeHongo,x,y);
		return hongo;
	}
	
	public FlorDeFuego getFlorDeFuego(int x, int y) {
		Sprite spriteDeFlorDeFuego = MiFabricaSprite.getFlorDeFuego();
		FlorDeFuego flordefuego = new FlorDeFuego(spriteDeFlorDeFuego,x,y);
		return flordefuego;
	}
	
	public HongoDeVida getHongoDeVida(int x, int y) {
		Sprite spriteDeHongoDeVida = MiFabricaSprite.getHongoDeVida();
		HongoDeVida hongodevida = new HongoDeVida(spriteDeHongoDeVida,x,y);
		return hongodevida;
	}
	
	public Moneda getMoneda(int x, int y) {
		Sprite spriteDeMoneda = MiFabricaSprite.getMoneda();
		Moneda moneda = new Moneda(spriteDeMoneda,x,y);
		return moneda;
	}
	
}
