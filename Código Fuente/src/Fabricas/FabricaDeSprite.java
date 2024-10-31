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
	private String RutaDeCarpeta;
	
	public FabricaDeSprite(String RutaDeCarpeta) {
		this.RutaDeCarpeta = RutaDeCarpeta;
	}
	
	public Sprite getPersonajeJugablePequeñoOrientacionDerecha() { //
		String ruta = RutaDeCarpeta + "MarioPequeñoOrientacionDerecha.png";
        return new Sprite(ruta,25,35);
	} 
	
	public Sprite getPersonajeJugablePequeñoOrientacionIzquierda() { //
		String ruta = RutaDeCarpeta + "MarioPequeñoOrientacionIzquierda.png";
		return new Sprite(ruta,25,35);
	}
	
	public Sprite getPersonajeJugableCorriendoAderecha() { //
		String ruta = RutaDeCarpeta + "MarioPequeñoCorriendoALaDerecha.gif";
		return new Sprite(ruta,30,35);
	}
	
	public Sprite getPersonajeJugableCorriendoAIzquierda() { //
		String ruta = RutaDeCarpeta + "MarioPequeñoCorriendoAizquierda.gif";
		return new Sprite(ruta,30,35);
	}
	
	public Sprite getPersonajeJugableSaltoDerecha() { //
		String ruta = RutaDeCarpeta + "MarioPequeñoSaltandoADerecha.png";
		return new Sprite(ruta,50,50); 
	}
	
	public Sprite getPersonajeJugableSaltoIzquierda() {  //
		String ruta = RutaDeCarpeta + "MarioPequeñoSaltandoAizquierda.png";
		return new Sprite(ruta,50,50);
	}
	
	public Sprite getPersonajeJugableFuegoOrientacionIzquierda() { //
		String ruta = RutaDeCarpeta + "MarioFuegoOrientacionAizquierda.png";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableFuegoOrientacionDerecha() {  //
		String ruta = RutaDeCarpeta + "MarioFuegoOrientacionAderecha.png";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableFuegoCorriendoAizquierda() {  //
		String ruta = RutaDeCarpeta + "SuperMarioFuegoCorriendoAIzquierda.gif";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableFuegoCorriendoAderecha() { //
		String ruta = RutaDeCarpeta + "MarioFuegoCorriendoAderecha.gif";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableSuperCorriendoAderecha() { //
		String ruta = RutaDeCarpeta + "SuperMarioCorriendoAderecha.gif";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableSuperCorriendoAizquierda() { //
		String ruta = RutaDeCarpeta + "SuperMarioCorriendoAizquierda.gif";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableSuperOrientacionAizquierda() { //
		String ruta = RutaDeCarpeta + "SuperMarioOrientacionIzquierda.png";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableSuperOrientacionAderecha() { //
		String ruta = RutaDeCarpeta + "SuperMarioOrientacionDerecha.png";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableSuperSaltandoAizquierda() { //
		String ruta = RutaDeCarpeta + "SuperMarioSaltandoAizquierda.png";
        return new Sprite(ruta,50,50);
	}
	
	public Sprite getPersonajeJugableSuperSaltandoAderecha() { //
		String ruta = RutaDeCarpeta + "SuperMarioSaltandoAderecha.png";
		return new Sprite(ruta,50,50);
	}
	
	public Sprite getPersonajeJugableInvencibleOrientacionAizquierda() { //
		String ruta = RutaDeCarpeta + "MarioInvencibleOrientacionizquierda.gif";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableInvencibleOrientacionAderecha() { //
		String ruta = RutaDeCarpeta + "MarioInvencibleOrientacionDerecha.gif";
		return new Sprite(ruta,33,70);
	}
	
	 
	public Sprite getPersonajeJugableInvencibleCorriendoAizquierda() { //
		String ruta = RutaDeCarpeta + "MarioInvencibleCorriendoAizquierda.png";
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
	
	
	public Sprite getKoopaTroopaCaminandoAderecha() { //
		String ruta = RutaDeCarpeta + "KoopaTroopaCaminandoAderecha.gif"; 
		return new Sprite(ruta,35,47);
	}
	
	public Sprite getKoopaTroopaCaminandoAizquierda() { //
		String ruta = RutaDeCarpeta + "KoopaTroopaCaminandoAizquierda.gif"; 
		return new Sprite(ruta,35,47);
	}
	
	public Sprite getKoopaTroopaModoCaparazon() {  //
		String ruta = RutaDeCarpeta + "KoopaTroopaCaparazon.png"; 
		return new Sprite(ruta,32,30);
	} 
	
	public Sprite getKoopaTroopaMuerto() { //
		String ruta = RutaDeCarpeta + "KoopaTroopaMuerto.gif"; 
		return new Sprite(ruta,32,30);
	}
	
	public Sprite getGoomba(){ //
		String ruta = RutaDeCarpeta + "Goomba.gif";
		return new Sprite(ruta,32,32);
	}
	
	public Sprite getGoombaMuerto(){ //
		String ruta = RutaDeCarpeta + "GoombaMuerto.gif";
		return new Sprite(ruta,32,32);
	}
	
	public Sprite getBuzzyBeetleCaminandoAizquierda() { //
		String ruta = RutaDeCarpeta + "BuzzyBeetleCaminandoAIzquierda.gif";
		return new Sprite(ruta,30,35);
	}
	
	public Sprite getBuzzyBeetleCaminandoADerecha() { //
		String ruta = RutaDeCarpeta + "BuzzyBeetleCaminandoADerecha.gif";
		return new Sprite(ruta,30,35);
	}
	
	public Sprite getBuzzyBeetleModoCaparazon() { //
		String ruta = RutaDeCarpeta + "BuzzyBeetleCaparazon.png";
		return new Sprite(ruta,35,40);
	}
	
	public Sprite getLakituOrientacionDerecha() {			//
		String ruta = RutaDeCarpeta + "LakituOrientacionDerecha.gif";
		return new Sprite(ruta,35,50);
	}
	
	public Sprite getLakituOrientacionIzquierda() {			//
		String ruta = RutaDeCarpeta + "LakituOrientacionIzquierda.gif";
		return new Sprite(ruta,35,50);
	}
	
	public Sprite getLakituMuerto() {			//
		String ruta = RutaDeCarpeta + "LakituOMuerto.gif";
		return new Sprite(ruta,35,50);
	}
	
	public Sprite getSpinyOrientacionDerecha() {			//
		String ruta = RutaDeCarpeta + "SpinyOrientacionDerecha.gif";
		return new Sprite(ruta,32,30);
	}
	
	public Sprite getSpinyOrientacionIzquierda() {			//
		String ruta = RutaDeCarpeta + "SpinyOrientacionIzquierda.gif";
		return new Sprite(ruta,32,30);
	}
	
	public Sprite getSpinyHuevo(){			//
		String ruta = RutaDeCarpeta + "SpinyHuevo.gif";
		return new Sprite(ruta,50,50);
	}

	public Sprite getSpinyMuerto(){			//
		String ruta = RutaDeCarpeta + "SpinyMuerto.gif";
		return new Sprite(ruta,32,30);
	}
	
	public Sprite getPiranhaPlant() {	   //
		String ruta = RutaDeCarpeta + "PiranaPlant.gif";
		return new Sprite(ruta,30,50);
	}
	
	public Sprite getBloqueDePregunta() { //
		String ruta = RutaDeCarpeta + "BloqueDePregunta.gif";
		return new Sprite(ruta,40,40);
	}
	
	public Sprite getBloqueSolido() { //
		String ruta = RutaDeCarpeta + "BloqueSolido.png";
		return new Sprite(ruta,40,40);
	}
	
	public Sprite getBloquePiso() { //
		String ruta = "no va a tener una ruta a una imagen ya que no tiene sentido";
		return new Sprite(ruta,1200,200);
	}
	
	public Sprite getVacio() {  //
		String ruta = "no va a tener una ruta a una imagen ya que no tiene sentido";
		return new Sprite(ruta,160,40);
	}
	
	public Sprite getTuberia() {   //
		String ruta = RutaDeCarpeta + "Tuberia.png";
		return new Sprite(ruta,70,90);
	}
	
	public Sprite getLadrilloSolido() {  //
		String ruta = RutaDeCarpeta + "BloqueDeLadrillo.png"; 
		return new Sprite(ruta,40,40);
	}
	
	public Sprite getBandera() {	//
		String ruta = RutaDeCarpeta + "BanderaFinDelMapa.png";
		return new Sprite(ruta,40,40);
	}
	
	public Sprite getEstrella() {
		String ruta = RutaDeCarpeta + "Estrella.gif";
		return new Sprite(ruta,33,40);
	}
	
	public Sprite getHongo() { //
		String ruta = RutaDeCarpeta + "SuperHongo.png";  
		return new Sprite(ruta,35,35);
	}
	
	public Sprite getFlorDeFuego() { //
		String ruta = RutaDeCarpeta + "FlorDeFuego.gif";
		return new Sprite(ruta,35,40);
	}
	
	public Sprite getHongoDeVida() { //
		String ruta = RutaDeCarpeta + "HongoDeVida.png";
		return new Sprite(ruta,35,40);
	}
	
	public Sprite getMoneda() { //
		String ruta = RutaDeCarpeta + "Moneda.gif";
		return new Sprite(ruta,25,35);
	}
	
	public Sprite getBolaDeFuego(){			//
		String ruta = RutaDeCarpeta + "BolaDeFuego.gif";
		return new Sprite(ruta,25,20);
	}
	
	public Sprite getFondoDeJuego() {
		String ruta = RutaDeCarpeta + "FondoDelJuego2.png";
		return new Sprite(ruta,25,20);
	}
}
