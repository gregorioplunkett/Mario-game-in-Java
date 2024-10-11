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
	public Estrella get_Estrella(int x, int y, HitBox hitbox) {
		Sprite spriteDeEstrella = MiFabricaSprite.get_Estrella();
		Estrella estrella = new Estrella(hitbox,x,y,spriteDeEstrella);
		return estrella;
	}
	public Hongo getHongo(int x, int y, HitBox hitbox) {
		Sprite spriteDeHongo = MiFabricaSprite.get_Hongo();
		Hongo hongo = new Hongo(hitbox,x,y,spriteDeHongo);
		return hongo;
	}
	public FlorDeFuego get_FlorDeFuego(int x, int y, HitBox hitbox) {
		Sprite spriteDeFlorDeFuego = MiFabricaSprite.get_FlorDeFuego();
		FlorDeFuego flordefuego = new FlorDeFuego(hitbox,x,y,spriteDeFlorDeFuego);
		return flordefuego;
	}
	public HongoDeVida get_HongoDeVida(int x, int y, HitBox hitbox) {
		Sprite spriteDeHongoDeVida = MiFabricaSprite.get_HongoDeVida();
		HongoDeVida hongodevida = new HongoDeVida(hitbox,x,y,spriteDeHongoDeVida);
		return hongodevida;
	}
	public Moneda get_Moneda(int x, int y, HitBox hitbox) {
		Sprite spriteDeMoneda = MiFabricaSprite.get_Moneda();
		Moneda moneda = new Moneda(hitbox,x,y,spriteDeMoneda);
		return moneda;
	}
	
}
