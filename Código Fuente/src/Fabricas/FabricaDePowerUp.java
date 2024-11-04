package Fabricas;

import PowerUps.Estrella;
import PowerUps.Hongo;
import PowerUps.FlorDeFuego;
import PowerUps.HongoDeVida;
import PowerUps.Moneda;
import Logica.Mapa;
import Vista.ControladorDeVistas;
import Vista.ObserverGrafico;

public class FabricaDePowerUp {
	
	private FabricaDeSprite MiFabricaSprite;

	public FabricaDePowerUp(FabricaDeSprite FabricaDeSprite) {
		MiFabricaSprite = FabricaDeSprite;
	}
		
	public Estrella getEstrella(int x, int y) {
		Sprite spriteDeEstrella = MiFabricaSprite.getEstrella();
		Estrella nuevaEstrella = new Estrella(spriteDeEstrella, x, y, 35, 40);
		ObserverGrafico observerEstrella =  new ObserverGrafico(nuevaEstrella);
		nuevaEstrella.setObserver(observerEstrella);
		return nuevaEstrella;
	}
	
	public Hongo getHongo(int x, int y) {
		Sprite spriteDeHongo = MiFabricaSprite.getHongo();
		Hongo nuevoHongo = new Hongo(spriteDeHongo, x, y, 35, 40);
		ObserverGrafico observerHongo =  new ObserverGrafico(nuevoHongo);
		nuevoHongo.setObserver(observerHongo);
		return nuevoHongo;
	}
	
	public FlorDeFuego getFlorDeFuego(int x, int y) {
		Sprite spriteDeFlorDeFuego = MiFabricaSprite.getFlorDeFuego();
		FlorDeFuego nuevaFlorDeFuego = new FlorDeFuego(spriteDeFlorDeFuego, x, y, 35, 40);
		ObserverGrafico observerFlorDeFuego =  new ObserverGrafico(nuevaFlorDeFuego);
		nuevaFlorDeFuego.setObserver(observerFlorDeFuego);
		return nuevaFlorDeFuego;
	} 
	
	public HongoDeVida getHongoDeVida(int x, int y) {
		Sprite spriteDeHongoDeVida = MiFabricaSprite.getHongoDeVida();
		HongoDeVida nuevoHongoDeVida = new HongoDeVida(spriteDeHongoDeVida, x, y, 35, 40);
		ObserverGrafico observerHongoDeVida =  new ObserverGrafico(nuevoHongoDeVida);
		nuevoHongoDeVida.setObserver(observerHongoDeVida);
		return nuevoHongoDeVida;
	}
	
	public Moneda getMoneda(int x, int y) {
		Sprite spriteDeMoneda = MiFabricaSprite.getMoneda();
		Moneda nuevaMoneda = new Moneda(spriteDeMoneda, x, y, 20, 40);
		ObserverGrafico observerMoneda =  new ObserverGrafico(nuevaMoneda);
		nuevaMoneda.setObserver(observerMoneda);
		return nuevaMoneda;
	}
	
}
