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
		Estrella estrella = new Estrella();
	}
	public Estrella get_Estrella(int x, int y) {
		Sprite spriteDeEstrella = MiFabricaSprite.get_Estrella();
		Estrella estrella = new Estrella(x,y,spriteDeEstrella);
		return estrella;
	}
	public Hongo getHongo(int x, int y) {
		Sprite spriteDeHongo = MiFabricaSprite.get_Hongo();
		Hongo hongo = new Hongo(x,y,spriteDeHongo);
		return hongo;
	}
	public FlorDeFuego get_FlorDeFuego(int x, int y) {
		Sprite spriteDeFlorDeFuego = MiFabricaSprite.get_FlorDeFuego();
		FlorDeFuego flordefuego = new FlorDeFuego(x,y,spriteDeFlorDeFuego);
		return flordefuego;
	}
	public HongoDeVida get_HongoDeVida(int x, int y) {
		Sprite spriteDeHongoDeVida = MiFabricaSprite.get_HongoDeVida();
		HongoDeVida hongodevida = new HongoDeVida(x,y,spriteDeHongoDeVida);
		return hongodevida;
	}
	public Moneda get_Moneda(int x, int y) {
		Sprite spriteDeMoneda = MiFabricaSprite.get_Moneda();
		Moneda moneda = new Moneda(x,y,spriteDeMoneda);
		return moneda;
	}
	
}
