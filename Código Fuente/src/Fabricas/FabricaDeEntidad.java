package Fabricas;

import ControladoraDeColisiones.ControladorDeColisionesBolaDeFuego;
import ControladoraDeColisiones.ControladorDeColisionesParaEnemigo;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable;
import Entidades.*;
import Logica.HitBox;
import Logica.Mapa;
import Vista.*;
import Entidades.PiranhaPlant;




public class FabricaDeEntidad {
	private FabricaDeSprite miFabricaSprite;
	private ControladorDeVistas MiControladorDeVistas;
	private Mapa miMapa;
	
	 
	public FabricaDeEntidad(FabricaDeSprite fabricaSprite, ControladorDeVistas controladorDeVistasRecibido, Mapa mapaRecibido) {
		   miFabricaSprite = fabricaSprite;
		   MiControladorDeVistas = controladorDeVistasRecibido;
		   miMapa = mapaRecibido;
		   
	}
	
	public PersonajeJugable getPersonajeJugable(int x, int y, int vida) {
		   Sprite spriteDePersonajeJugable = miFabricaSprite.getPersonajeJugablePequeñoOrientacionDerecha();

		   PersonajeJugable personajejugable = new PersonajeJugable(spriteDePersonajeJugable, x, y,32,64, miFabricaSprite,this);

		   ObserverGrafico observerPersonajeJugable = new ObserverGrafico(personajejugable);
		   personajejugable.setObserver(observerPersonajeJugable);
		   MiControladorDeVistas.registrarObserverGrafico(observerPersonajeJugable);
		   ControladorDeColisionesParaPersonajeJugable controladorColisionesParaAsignar = new ControladorDeColisionesParaPersonajeJugable(miMapa);
		   personajejugable.getControladorDeMovimientoPersonaje().setControladorDeColisiones(controladorColisionesParaAsignar);
		   personajejugable.setMapa(miMapa);
		   return personajejugable;
	}
	
	
	public KoopaTroopa getKoopaTroopa(int x, int y) {
		   Sprite spriteKoopaTroopa = miFabricaSprite. getKoopaTroopaCaminandoAizquierda();
		   KoopaTroopa koopatroopaIzquierda = new KoopaTroopa(spriteKoopaTroopa, x, y,40, 40,miFabricaSprite);
		   ObserverGrafico observerKoopaTroopaIzquierda = new ObserverGrafico(koopatroopaIzquierda);
		   koopatroopaIzquierda.setObserver(observerKoopaTroopaIzquierda);
		   MiControladorDeVistas.registrarObserverGrafico(observerKoopaTroopaIzquierda);
		   ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(miMapa,koopatroopaIzquierda);
		   koopatroopaIzquierda.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorColisionesParaAsignar);
		   ////////////PROVISORIO////////////
		   koopatroopaIzquierda.setFondo(MiControladorDeVistas.getPantallaDeJuego().getFondo());
		   koopatroopaIzquierda.setMapa(miMapa);
		   ////////////
		   return koopatroopaIzquierda;
	}

	public Goomba getGoomba (int x, int y) {
		   Sprite spriteGoomba = miFabricaSprite. getGoomba();
		   Goomba goomba = new Goomba(spriteGoomba, x, y,40,40);
		   ObserverGrafico observerGoomba = new ObserverGrafico(goomba);
		   goomba.setObserver(observerGoomba);
		   MiControladorDeVistas.registrarObserverGrafico(observerGoomba);
		   ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(miMapa,goomba);
		   goomba.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorColisionesParaAsignar);
		   ////////////PROVISORIO////////////
		   goomba.setFondo(MiControladorDeVistas.getPantallaDeJuego().getFondo());
		   ////////////
		   goomba.setMapa(miMapa);
		   return goomba; 
	}
	
	public BuzzyBeetle getBuzzyBeetle(int x, int y) {
		   Sprite spriteBuzzyBeetle = miFabricaSprite.getBuzzyBeetleCaminandoAizquierda();
		   BuzzyBeetle buzzybeetleIzquierda = new BuzzyBeetle(spriteBuzzyBeetle, x, y,40, 40,miFabricaSprite);
		   ObserverGrafico observerBuzzybeetleIzquierda = new ObserverGrafico(buzzybeetleIzquierda);
		   buzzybeetleIzquierda.setObserver(observerBuzzybeetleIzquierda); 
		   MiControladorDeVistas.registrarObserverGrafico(observerBuzzybeetleIzquierda);
		   ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(miMapa,buzzybeetleIzquierda);
		   buzzybeetleIzquierda.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorColisionesParaAsignar);
		   ////////////PROVISORIO////////////
		   buzzybeetleIzquierda.setFondo(MiControladorDeVistas.getPantallaDeJuego().getFondo());
		   ////////////
		   buzzybeetleIzquierda.setMapa(miMapa);
		   return buzzybeetleIzquierda;
	}
	
	public Lakitu getLakitu(int x, int y) {
		   Sprite spriteLakitu = miFabricaSprite.getLakituOrientacionIzquierda();
		   Lakitu lakituIzquierda = new Lakitu(spriteLakitu, x, y, 40, 40, this);
		   ObserverGrafico observerLakituIzquierda = new ObserverGrafico(lakituIzquierda);
		   lakituIzquierda.setObserver(observerLakituIzquierda);
		   MiControladorDeVistas.registrarObserverGrafico(observerLakituIzquierda);
		   ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(miMapa,lakituIzquierda);
		   lakituIzquierda.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorColisionesParaAsignar);
		   
		   ////////////PROVISORIO////////////
		   lakituIzquierda.setFondo(MiControladorDeVistas.getPantallaDeJuego().getFondo());
		   ////////////
		   lakituIzquierda.setMapa(miMapa);
		   return lakituIzquierda;
	}
	
	
	public PiranhaPlant getPiranhaPlant(int x, int y) {
		   Sprite spritePiranhaPlant = miFabricaSprite.getPiranhaPlant();
		   PiranhaPlant piranhaplant = new PiranhaPlant (spritePiranhaPlant, x, y,70, 70);
		   ObserverGrafico observerPiranhaPlant  = new ObserverGrafico(piranhaplant);
		   piranhaplant.setObserver(observerPiranhaPlant);
		   MiControladorDeVistas.registrarObserverGrafico(observerPiranhaPlant);
		   ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(miMapa , piranhaplant);
		   piranhaplant.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorColisionesParaAsignar);
		   ////////////PROVISORIO////////////
		   piranhaplant.setFondo(MiControladorDeVistas.getPantallaDeJuego().getFondo());
		   //////////// 
		   piranhaplant.setMapa(miMapa);
		   return piranhaplant;
	}
	
	public Spiny getSpiny(int x, int y) {
        Sprite spriteSpinyIzquierda = miFabricaSprite.getSpinyOrientacionIzquierda();
        Spiny spinyIzquierda = new Spiny (spriteSpinyIzquierda, x, y,40, 40,miFabricaSprite);
        ObserverGrafico observerSpinyIzquierda = new ObserverGrafico(spinyIzquierda);
        spinyIzquierda.setObserver(observerSpinyIzquierda);
        MiControladorDeVistas.registrarObserverGrafico(observerSpinyIzquierda);
        ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(miMapa,spinyIzquierda);
        spinyIzquierda.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorColisionesParaAsignar);

        ////////////PROVISORIO////////////
        spinyIzquierda.setFondo(MiControladorDeVistas.getPantallaDeJuego().getFondo());
        ////////////
        spinyIzquierda.setMapa(miMapa);
        return spinyIzquierda;
	}
	
	public BolaDeFuego getBolaDeFuego(int posicionXrecibida, int posicionYrecibida) {
		Sprite SpriteDeBolaDeFuego = miFabricaSprite.getBolaDeFuego();
		BolaDeFuego nuevaBolaDeFuego = new BolaDeFuego(SpriteDeBolaDeFuego, posicionXrecibida, posicionYrecibida, 40, 40);
		ObserverGrafico observerBolaDeFuego = new ObserverGrafico(nuevaBolaDeFuego);
		nuevaBolaDeFuego.setObserver(observerBolaDeFuego);
		MiControladorDeVistas.registrarObserverGrafico(observerBolaDeFuego);
		ControladorDeColisionesBolaDeFuego controladorColisionesParaAsignar = new ControladorDeColisionesBolaDeFuego(miMapa, nuevaBolaDeFuego);
		nuevaBolaDeFuego.getMovimientoDeBolaDeFuego().setControladorDeColisiones(controladorColisionesParaAsignar);
		
		////////////PROVISORIO////////////
		nuevaBolaDeFuego.setFondo(MiControladorDeVistas.getPantallaDeJuego().getFondo());
		/////////////////////////////////
		nuevaBolaDeFuego.setMapa(miMapa);
		return nuevaBolaDeFuego;
	}
	
	
	 
	////////////////////////////////////////////////REEVEER/////////////////////////////////////////////////////////////
	public Mapa getMapa() {
		return miMapa;
	}
	
	public ControladorDeVistas getControladorDeVistas() {
		return MiControladorDeVistas;
	}
	
	
	private ControladorDeColisionesParaPersonajeJugable setearControladorDeColisiones() {
		//Tuve que comentar lo anterior ya que ahora el controladordecolisionesparaenemigos requiere pasar por parametro el enemigo actual que lo usa
		//ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(miMapa);
		ControladorDeColisionesParaPersonajeJugable controladorColisionesParaAsignar = new ControladorDeColisionesParaPersonajeJugable(miMapa);
		return controladorColisionesParaAsignar;
	}
}
