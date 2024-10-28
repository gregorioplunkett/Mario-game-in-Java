package Fabricas;

import PowerUps.Estrella;
import PowerUps.Hongo;
import PowerUps.FlorDeFuego;
import PowerUps.HongoDeVida;
import PowerUps.Moneda;
import Logica.HitBox;
import Logica.Mapa;
import Vista.ControladorDeVistas;
import Vista.ObserverGrafico;

public class FabricaDePowerUp {
	
	private FabricaDeSprite MiFabricaSprite;
	private ControladorDeVistas miControladorDeVistas;
	private Mapa miMapa;
	// TO DO :SETEAR MAPAS
	public FabricaDePowerUp(FabricaDeSprite FabricaDeSprite, ControladorDeVistas controladorDeVistasRecibido, Mapa mapaRecibido) {
		MiFabricaSprite = FabricaDeSprite;
		miControladorDeVistas = controladorDeVistasRecibido ;
		miMapa = mapaRecibido;
	}
	
	
	public Estrella getEstrella(int x, int y) {
		Sprite spriteDeEstrella = MiFabricaSprite.getEstrella();
		Estrella estrella = new Estrella(spriteDeEstrella,x,y,50,50);
		ObserverGrafico observerEstrella =  new ObserverGrafico(estrella);
		estrella.setObserver(observerEstrella);
		miControladorDeVistas.registrarObserverGrafico(observerEstrella);
		////////////PROVISORIO////////////
		estrella.setFondo(miControladorDeVistas.getPantallaDeJuego().getFondo());
	    ////////////
		return estrella;
	}
	
	public Hongo getHongo(int x, int y) {
		Sprite spriteDeHongo = MiFabricaSprite.getHongo();
		Hongo hongo = new Hongo(spriteDeHongo,x,y,50,50);
		ObserverGrafico observerHongo =  new ObserverGrafico(hongo);
		hongo.setObserver(observerHongo);
		miControladorDeVistas.registrarObserverGrafico(observerHongo);
		////////////PROVISORIO////////////
		hongo.setFondo(miControladorDeVistas.getPantallaDeJuego().getFondo());
	    ////////////
		return hongo;
	}
	
	public FlorDeFuego getFlorDeFuego(int x, int y) {
		Sprite spriteDeFlorDeFuego = MiFabricaSprite.getFlorDeFuego();
		FlorDeFuego flordefuego = new FlorDeFuego(spriteDeFlorDeFuego,x,y,50,50);
		ObserverGrafico observerFlorDeFuego =  new ObserverGrafico(flordefuego);
		flordefuego.setObserver(observerFlorDeFuego);
		miControladorDeVistas.registrarObserverGrafico(observerFlorDeFuego);
		////////////PROVISORIO////////////
		flordefuego.setFondo(miControladorDeVistas.getPantallaDeJuego().getFondo());
	    ////////////
		return flordefuego;
	} 
	
	public HongoDeVida getHongoDeVida(int x, int y) {
		Sprite spriteDeHongoDeVida = MiFabricaSprite.getHongoDeVida();
		HongoDeVida hongodevida = new HongoDeVida(spriteDeHongoDeVida,x,y,50,50);
		ObserverGrafico observerHongoDeVida =  new ObserverGrafico(hongodevida);
		hongodevida.setObserver(observerHongoDeVida);
		miControladorDeVistas.registrarObserverGrafico(observerHongoDeVida);
		////////////PROVISORIO////////////
		hongodevida.setFondo(miControladorDeVistas.getPantallaDeJuego().getFondo());
	    ////////////
		return hongodevida;
	}
	
	public Moneda getMoneda(int x, int y) {
		Sprite spriteDeMoneda = MiFabricaSprite.getMoneda();
		Moneda moneda = new Moneda(spriteDeMoneda,x,y,50,50);
		ObserverGrafico observerMoneda =  new ObserverGrafico(moneda);
		moneda.setObserver(observerMoneda);
		miControladorDeVistas.registrarObserverGrafico(observerMoneda);
		////////////PROVISORIO////////////
		moneda.setFondo(miControladorDeVistas.getPantallaDeJuego().getFondo());
	    ////////////
		return moneda;
	}
	
}
