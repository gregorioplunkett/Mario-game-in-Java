package Fabricas;


import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.RasterFormatException;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class FabricaDeSprite {
	private BufferedImage ImagenSprites;
	private String RutaDeCarpeta;
	
	public  FabricaDeSprite(String RutaDeCarpeta) {
		this.RutaDeCarpeta = RutaDeCarpeta;
	}
	
	public Sprite getPersonajeJugablePequeñoOrientacionDerecha() {
		String ruta = "/Imagenes/MarioPequeñoOrientacionDerecha.png";
        return new Sprite(ruta,25,35);
	}
	
	public Sprite getPersonajeJugablePequeñoOrientacionIzquierda() {
		String ruta = "/Imagenes/MarioPequeñoOrientacionIzquierda.png";
		return new Sprite(ruta,25,35);
	}
	
	public Sprite getPersonajeJugableCorriendoAderecha() {
		String ruta = "/Imagenes/MarioPequeñoCorriendoALaDerecha.gif";
		return new Sprite(ruta,30,35);
	}
	
	public Sprite getPersonajeJugableCorriendoAIzquierda() {
		String ruta = "/Imagenes/MarioPequeñoCorriendoAizquierda.gif";
		return new Sprite(ruta,30,35);
	}
	
	public Sprite getPersonajeJugableSaltoDerecha() {
		String ruta = "/Imagenes/MarioPequeñoSaltandoADerecha.png";
		return new Sprite(ruta,50,50); 
	}
	
	public Sprite getPersonajeJugableSaltoIzquierda() {
		String ruta = "/Imagenes/MarioPequeñoSaltandoAizquierda.png";
		return new Sprite(ruta,50,50);
	}
	
	public Sprite getPersonajeJugableFuegoOrientacionIzquierda() {
		String ruta = "/Imagenes/MarioFuegoOrientacionAizquierda.png";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableFuegoOrientacionDerecha() {
		String ruta = "/Imagenes/MarioFuegoOrientacionAderecha.png";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableFuegoCorriendoAizquierda() {
		String ruta = "/Imagenes/SuperMarioFuegoCorriendoAIzquierda.gif";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableFuegoCorriendoAderecha() {
		String ruta = "/Imagenes/MarioFuegoCorriendoAderecha.gif";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableSuperCorriendoAderecha() {
		String ruta = "/Imagenes/SuperMarioCorriendoAderecha.gif";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableSuperCorriendoAizquierda() {
		String ruta = "/Imagenes/SuperMarioCorriendoAizquierda.gif";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableSuperOrientacionAizquierda() {
		String ruta = "/Imagenes/SuperMarioOrientacionIzquierda.png";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableSuperOrientacionAderecha() {
		String ruta = "/Imagenes/SuperMarioOrientacionDerecha.png";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableSuperSaltandoAizquierda() {
		String ruta = "/Imagenes/SuperMarioSaltandoAizquierda.png";
        return new Sprite(ruta,50,50);
	}
	
	public Sprite getPersonajeJugableSuperSaltandoAderecha() {
		String ruta = "/Imagenes/SuperMarioSaltandoAderecha.png";
		return new Sprite(ruta,50,50);
	}
	
	public Sprite getPersonajeJugableInvencibleOrientacionAizquierda() {
		String ruta = "/Imagenes/MarioInvencibleOrientacionizquierda.gif";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableInvencibleOrientacionAderecha() {
		String ruta = "/Imagenes/MarioInvencibleOrientacionDerecha.gif";
		return new Sprite(ruta,33,70);
	}
	
	 
	public Sprite getPersonajeJugableInvencibleCorriendoAizquierda() {
		String ruta = "/Imagenes/MarioInvencibleCorriendoAizquierda.png";
		return new Sprite(ruta,33,70);
	}
	
//	public Sprite getPersonajeJugableInvencibleCorriendoAderecha() {
//	String ruta = "/Imagenes/MarioInvencibleCorriendoAderecha.png";
//	return new Sprite(ruta,33,70);
//	}
//	public Sprite getPersonajeJugableInvencibleSaltandoAizquierda() {
//	String ruta = "/Imagenes/MarioInvencibleSaltandoAizquierda.png";
//    return new Sprite(ruta,0,0,0,0);
//	}
//
//	public Sprite getPersonajeJugableInvencibleCorriendoAderecha() {
//	String ruta = "/Imagenes/MarioInvencibleSaltandoAderecha.png";
//	return new Sprite(ruta,0,0,0,0);
//	}
	
	
	public Sprite getKoopaTroopaCaminandoAderecha() {
		String ruta = "/Imagenes/KoopaTroopaCaminandoAderecha.gif"; 
		return new Sprite(ruta,35,47);
	}
	
	public Sprite getKoopaTroopaCaminandoAizquierda() {
		String ruta = "/Imagenes/KoopaTroopaCaminandoAizquierda.gif"; 
		return new Sprite(ruta,35,47);
	}
	
	public Sprite getKoopaTroopaModoCaparazon() {
		String ruta = "/Imagenes/KoopaTroopaCaparazon.png"; 
		return new Sprite(ruta,32,30);
	} 
	
	public Sprite getKoopaTroopaMuerto() {
		String ruta = "/Imagenes/KoopaTroopaMuerto.gif"; 
		return new Sprite(ruta,32,30);
	}
	
	public Sprite getGoomba(){
		String ruta = "/Imagenes/Goomba.gif";
		return new Sprite(ruta,32,32);
	}
	
	public Sprite getGoombaMuerto(){
		String ruta = "/Imagenes/GoombaMuerto.gif";
		return new Sprite(ruta,32,32);
	}
	
	public Sprite getBuzzyBeetleCaminandoAizquierda() {
		String ruta = "/Imagenes/BuzzyBeetleCaminandoAIzquierda.gif";
		return new Sprite(ruta,30,35);
	}
	
	public Sprite getBuzzyBeetleCaminandoADerecha() {
		String ruta = "/Imagenes/BuzzyBeetleCaminandoADerecha.gif";
		return new Sprite(ruta,30,35);
	}
	
	public Sprite getBuzzyBeetleModoCaparazon() {
		String ruta = "/Imagenes/BuzzyBeetleCaparazon.png";
		return new Sprite(ruta,50,50);
	}
	
	public Sprite getLakituOrientacionDerecha() {			
		String ruta = "/Imagenes/LakituOrientacionDerecha.gif";
		return new Sprite(ruta,35,50);
	}
	
	public Sprite getLakituOrientacionIzquierda() {			
		String ruta = "/Imagenes/LakituOrientacionIzquierda.gif";
		return new Sprite(ruta,35,50);
	}
	
	public Sprite getLakituMuerto() {			
		String ruta = "/Imagenes/LakituOMuerto.gif";
		return new Sprite(ruta,35,50);
	}
	
	public Sprite getSpinyOrientacionDerecha() {			
		String ruta = "/Imagenes/SpinyOrientacionDerecha.gif";
		return new Sprite(ruta,32,30);
	}
	
	public Sprite getSpinyOrientacionIzquierda() {			
		String ruta = "/Imagenes/SpinyOrientacionIzquierda.gif";
		return new Sprite(ruta,32,30);
	}
	
	public Sprite getSpinyHuevo(){			
		String ruta = "/Imagenes/SpinyHuevo.gif";
		return new Sprite(ruta,50,50);
	}

	public Sprite getSpinyMuerto(){			
		String ruta = "/Imagenes/SpinyMuerto.gif";
		return new Sprite(ruta,32,30);
	}
	
	public Sprite getPiranhaPlant() {	
		String ruta = "/Imagenes/PiranhaPlant.gif";
		return new Sprite(ruta,30,50);
	}
	
	public Sprite getBloqueDePregunta() {
		String ruta = "/Imagenes/BloqueDePregunta.gif";
		return new Sprite(ruta,40,40);
	}
	
	public Sprite getBloqueSolido() {
		String ruta = "/Imagenes/BloqueSolido.png";
		return new Sprite(ruta,40,40);
	}
	
	public Sprite getBloquePiso() {
		String ruta = "no va a tener una ruta a una imagen ya que no tiene sentido";
		return new Sprite(ruta,1200,200);
	}
	
	public Sprite getVacio() {
		String ruta = "no va a tener una ruta a una imagen ya que no tiene sentido";
		return new Sprite(ruta,160,40);
	}
	
	public Sprite getTuberia() {
		String ruta = "/Imagenes/Tuberia.png";
		return new Sprite(ruta,80,80);
	}
	
	public Sprite getLadrilloSolido() {
		String ruta = "/Imagenes/BloqueDeLadrillo.png"; 
		return new Sprite(ruta,40,40);
	}
	
	public Sprite getBandera() {	
		String ruta = "/Imagenes/BanderaFinDelMapa.png";
		return new Sprite(ruta,40,40);
	}
	
	public Sprite getEstrella() {
		String ruta = "/Imagenes/Estrella.gif";
		return new Sprite(ruta,50,50);
	}
	
	public Sprite getHongo() {
		String ruta = "/Imagenes/SuperHongo.png";  
		return new Sprite(ruta,35,35);
	}
	
	public Sprite getFlorDeFuego() {

		String ruta = "/Imagenes/FlorDeFuego.gif";
		return new Sprite(ruta,35,40);
	}
	
	public Sprite getHongoDeVida() {
		String ruta = "/Imagenes/HongoDeVida.png";
		return new Sprite(ruta,50,50);
	}
	
	public Sprite getMoneda() {
		String ruta = "/Imagenes/Moneda.gif";
		return new Sprite(ruta,50,50);
	}
	
	public Sprite getBolaDeFuego(){			
		String ruta = "/Imagenes/BolaDeFuego.gif";
		return new Sprite(ruta,50,50);
	}
	
}
