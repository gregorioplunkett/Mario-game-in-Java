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

public class FabricaDeSprite2 {
	private String RutaDeCarpeta;
	
	public  FabricaDeSprite2(String RutaDeCarpeta) {
		this.RutaDeCarpeta = RutaDeCarpeta;
	}
	
	public Sprite getPersonajeJugablePequeñoOrientacionDerecha() { //
		String ruta = "/Imagenes_2/LuigiStanding.png";
        return new Sprite(ruta,25,35);
	} 
	
	public Sprite getPersonajeJugablePequeñoOrientacionIzquierda() { //
		String ruta = "/Imagenes_2/LuigiStandingLeft.png";
		return new Sprite(ruta,25,35);
	}
	
	public Sprite getPersonajeJugableCorriendoAderecha() { //
		String ruta = "/Imagenes_2/Luigi.gif";
		return new Sprite(ruta,30,35);
	}
	
	public Sprite getPersonajeJugableCorriendoAIzquierda() { //
		String ruta = "/Imagenes_2/LuigiLeft.gif";
		return new Sprite(ruta,30,35);
	}
	
	public Sprite getPersonajeJugableSaltoDerecha() {  //
		String ruta = "/Imagenes_2/LuigiJumping.png";
		return new Sprite(ruta,50,50); 
	}
	
	public Sprite getPersonajeJugableSaltoIzquierda() { //
		String ruta = "/Imagenes_2/LuigiJumpingLeft.png";
		return new Sprite(ruta,50,50);
	}
	
	public Sprite getPersonajeJugableFuegoOrientacionIzquierda() { //
		String ruta = "/Imagenes_2/MarioFireL.png";	
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableFuegoOrientacionDerecha() { //			
		String ruta = "/Imagenes_2/MarioFireR.png";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableFuegoCorriendoAizquierda() { //
		String ruta = "/Imagenes_2/MarioFireWalkingL.gif";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableFuegoCorriendoAderecha() { //
		String ruta = "/Imagenes_2/MarioFireWalkingR.gif";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableSuperCorriendoAderecha() { //
		String ruta = "/Imagenes_2/SuperLuigi.gif";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableSuperCorriendoAizquierda() { //
		String ruta = "/Imagenes_2/SuperLuigiLeft.gif";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableSuperOrientacionAizquierda() { //
		String ruta = "/Imagenes_2/SuperLuigiStandingLeft.png";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableSuperOrientacionAderecha() { //
		String ruta = "/Imagenes_2/SuperLuigiStanding.png";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableSuperSaltandoAizquierda() { //
		String ruta = "/Imagenes_2/SuperLuigiJumpingL.png";		
        return new Sprite(ruta,50,50);
	}
	
	public Sprite getPersonajeJugableSuperSaltandoAderecha() { //
		String ruta = "/Imagenes_2/SuperLuigiJumping.png";
		return new Sprite(ruta,50,50);
	}
	
	public Sprite getPersonajeJugableInvencibleOrientacionAizquierda() { //
		String ruta = "/Imagenes_2/MarioInvencibleOrientacionizquierda.gif";
		return new Sprite(ruta,33,70);
	}
	
	public Sprite getPersonajeJugableInvencibleOrientacionAderecha() { //
		String ruta = "/Imagenes_2/MarioInvencibleOrientacionDerecha.gif";	
		return new Sprite(ruta,33,70);
	}
	
	 
	public Sprite getPersonajeJugableInvencibleCorriendoAizquierda() { //
		String ruta = "/Imagenes_2/MarioInvencibleCorriendoAizquierda.png";		//FALTA
		return new Sprite(ruta,33,70);
	}

	
	public Sprite getKoopaTroopaCaminandoAderecha() { //
		String ruta = "/Imagenes_2/KoopaTroopa2.gif"; 
		return new Sprite(ruta,35,47);
	}
	
	public Sprite getKoopaTroopaCaminandoAizquierda() { //
		String ruta = "/Imagenes_2/KoopaTroopaLeft2.gif"; 
		return new Sprite(ruta,35,47);
	}
	
	public Sprite getKoopaTroopaModoCaparazon() { //
		String ruta = "/Imagenes_2/KoopaTroopaCaparazon.png"; 
		return new Sprite(ruta,32,30);
	} 
	
	public Sprite getKoopaTroopaMuerto() { //
		String ruta = "/Imagenes_2/KoopaTroopaCaparazonMuerto.png"; 		
		return new Sprite(ruta,32,30);
	}
	
	public Sprite getGoomba(){  //
		String ruta = "/Imagenes_2/Goomba.gif";
		return new Sprite(ruta,32,32);
	}
	
	public Sprite getGoombaMuerto(){ //
		String ruta = "/Imagenes_2/GoombaMuerto.gif";				
		return new Sprite(ruta,32,32);
	}
	
	public Sprite getBuzzyBeetleCaminandoAizquierda() { //
		String ruta = "/Imagenes_2/BuzzyBeetleIzq2.gif";
		return new Sprite(ruta,30,35);
	}
	
	public Sprite getBuzzyBeetleCaminandoADerecha() { //
		String ruta = "/Imagenes_2/BuzzyBeetle2.gif";
		return new Sprite(ruta,30,35);
	}
	
	public Sprite getBuzzyBeetleModoCaparazon() { //
		String ruta = "/Imagenes_2/BuzzyBeetleCaparazon2.png";
		return new Sprite(ruta,35,40);
	}
	
	public Sprite getLakituOrientacionDerecha() {	//		
		String ruta = "/Imagenes_2/lakitu.gif";
		return new Sprite(ruta,35,50);
	}
	
	public Sprite getLakituOrientacionIzquierda() {		//	
		String ruta = "/Imagenes_2/lakitu.gif";
		return new Sprite(ruta,35,50);
	}
	
	public Sprite getLakituMuerto() {		//	
		String ruta = "/Imagenes_2/lakituMuerto.gif";		
		return new Sprite(ruta,35,50);
	}
	
	public Sprite getSpinyOrientacionDerecha() {		//	
		String ruta = "/Imagenes_2/Spiny.gif";
		return new Sprite(ruta,32,30);
	}
	
	public Sprite getSpinyOrientacionIzquierda() {		//	
		String ruta = "/Imagenes_2/SpinyLeft.gif";
		return new Sprite(ruta,32,30);
	}
	
	public Sprite getSpinyHuevo(){			//
		String ruta = "/Imagenes_2/SpinyHuevo.gif";					
		return new Sprite(ruta,50,50);
	}

	public Sprite getSpinyMuerto(){			//						
		String ruta = "/Imagenes_2/SpinyMuerto.gif";
		return new Sprite(ruta,32,30);
	}
	
	public Sprite getPiranhaPlant() {	//
		String ruta = "/Imagenes_2/PiranaPlant.gif";
		return new Sprite(ruta,30,50);
	}
	
	public Sprite getBloqueDePregunta() {  //
		String ruta = "/Imagenes_2/QuestionBlock.gif";
		return new Sprite(ruta,40,40);
	}
	
	public Sprite getBloqueSolido() {  //
		String ruta = "/Imagenes_2/EmptyBlockBlue.png";
		return new Sprite(ruta,40,40);
	}
	
	public Sprite getBloquePiso() {  //
		String ruta = "no va a tener una ruta a una imagen ya que no tiene sentido";
		return new Sprite(ruta,1200,200);
	}
	
	public Sprite getVacio() {   //
		String ruta = "no va a tener una ruta a una imagen ya que no tiene sentido";
		return new Sprite(ruta,160,40);
	}
	
	public Sprite getTuberia() { //
		String ruta = "/Imagenes_2/Tuberia.gif";
		return new Sprite(ruta,70,90);
	}
	
	public Sprite getLadrilloSolido() { //
		String ruta = "/Imagenes_2/BrickBlockCastle.png"; 
		return new Sprite(ruta,40,40);
	}
	
	public Sprite getBandera() {	//
		String ruta = "/Imagenes_2/FlagFromPoleWater.png";
		return new Sprite(ruta,40,40);
	}
	
	public Sprite getEstrella() {   //
		String ruta = "/Imagenes_2/Estrella2.gif";
		return new Sprite(ruta,33,40);
	}
	
	public Sprite getHongo() { //
		String ruta = "/Imagenes_2/SuperHongo.png";  
		return new Sprite(ruta,35,35);
	}
	
	public Sprite getFlorDeFuego() { //
		String ruta = "/Imagenes_2/FlorDeFuego.png";
		return new Sprite(ruta,35,40);
	}
	
	public Sprite getHongoDeVida() { //
		String ruta = "/Imagenes_2/HongoDeVida2.png";
		return new Sprite(ruta,35,40);
	}
	
	public Sprite getMoneda() { //
		String ruta = "/Imagenes_2/Moneda.gif";
		return new Sprite(ruta,25,35);
	}
	
	public Sprite getBolaDeFuego(){		//	
		String ruta = "/Imagenes_2/BolaDeFuego.gif";
		return new Sprite(ruta,25,20);
	}
}

