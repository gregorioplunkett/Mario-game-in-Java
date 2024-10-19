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
/*
	public void importarImagen() {		//a eliminar?
        InputStream spritesgenerales = getClass().getResourceAsStream("/Imagenes/spriteGenerales.png");
        
        try {
            ImagenSprites = ImageIO.read(spritesgenerales);	
       
        } catch (NullPointerException  | IOException e) {
            System.out.println("La imagen no fue encontrada en la ruta especificada.");
        }
    }
	
/*    
	private JLabel obtenerSprite(int x, int y, int ancho, int alto) {
		try {
			return ImagenSprites.getSubimage(x, y, ancho, alto);
		} catch (RasterFormatException e) {
			System.out.println("Error al recortar la imagen: " + e.getMessage());
			return null;
		}
	}
*/
	
	public Sprite getPersonajeJugablePequeñoOrientacionDerecha() {
		String ruta = "/Imagenes/MarioPequeñoOrientacionDerecha.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPersonajeJugablePequeñoOrientacionIzquierda() {
		String ruta = "/Imagenes/MarioPequeñoOrientacionIzquierda.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPersonajeJugableCorriendoAderecha() {
		String ruta = "/Imagenes/MarioPequeñoCorriendoALaDerecha.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPersonajeJugableCorriendoAIzquierda() {
		String ruta = "/Imagenes/MarioPequeñoCorriendoALaIzquierda.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPersonajeJugableSaltoDerecha() {
		String ruta = "/Imagenes/MarioPequeñoSaltandoADerecha.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPersonajeJugableSaltoIzquierda() {
		String ruta = "/Imagenes/MarioPequeñoSaltandoAizquierda.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPersonajeJugableFuegoOrientacionIzquierda() {
		String ruta = "/Imagenes/MarioFuegoSaltandoAizquierda.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPersonajeJugableFuegoOrientacionDerecha() {
		String ruta = "/Imagenes/MarioFuegoSaltandoAderecha.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPersonajeJugableFuegoCorriendoAizquierda() {
		String ruta = "/Imagenes/MarioFuegoCorriendoAizquierda.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPersonajeJugableFuegoCorriendoAderecha() {
		String ruta = "/Imagenes/MarioFuegoCorriendoAderecha.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPersonajeJugableSuperCorriendoAderecha() {
		String ruta = "/Imagenes/SuperMarioCorriendoAderecha.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPersonajeJugableSuperCorriendoAizquierda() {
		String ruta = "/Imagenes/SuperMarioCorriendoAizquierda.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPersonajeJugableSuperOrientacionAizquierda() {
		String ruta = "/Imagenes/SuperMarioOrientacionIzquierda.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPersonajeJugableSuperOrientacionAderecha() {
		String ruta = "/Imagenes/SuperMarioOrientacionDerecha.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPersonajeJugableSuperSaltandoAizquierda() {
		String ruta = "/Imagenes/SuperMarioSaltandoAizquierda.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPersonajeJugableSuperSaltandoAderecha() {
		String ruta = "/Imagenes/SuperMarioSaltandoAderecha.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPersonajeJugableInvencibleOrientacionAizquierda() {
		String ruta = "/Imagenes/MarioInvencibleOrientacionizquierda.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPersonajeJugableInvencibleOrientacionAderecha() {
		String ruta = "/Imagenes/MarioInvencibleOrientacionDerecha.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
//	public Sprite getPersonajeJugableInvencibleCorriendoAizquierda() {
//		String ruta = "/Imagenes/MarioInvencibleCorriendoAizquierda.png";
//        return new Sprite(ruta,0,0,0,0);
//	}
//	
//	public Sprite getPersonajeJugableInvencibleCorriendoAderecha() {
//	String ruta = "/Imagenes/MarioInvencibleCorriendoAderecha.png";
//    return new Sprite(ruta,0,0,0,0);
//}
//	public Sprite getPersonajeJugableInvencibleSaltandoAizquierda() {
//	String ruta = "/Imagenes/MarioInvencibleSaltandoAizquierda.png";
//    return new Sprite(ruta,0,0,0,0);
//}
//
//public Sprite getPersonajeJugableInvencibleCorriendoAderecha() {
//String ruta = "/Imagenes/MarioInvencibleSaltandoAderecha.png";
//return new Sprite(ruta,0,0,0,0);
//}
	
	
	public Sprite getKoopaTroopaCaminandoAderecha() {
		String ruta = "/Imagenes/KoopaTroopaCaminandoAderecha.gif"; 
		return new Sprite(ruta,0,6,0,0);
	}
	
	public Sprite getKoopaTroopaCaminandoAizquierda() {
		String ruta = "/Imagenes/KoopaTroopaCaminandoAizquierda.gif"; 
		return new Sprite(ruta,0,6,0,0);
	}
	
	public Sprite getKoopaTroopaModoCaparazon() {
		String ruta = "/Imagenes/KoopaTroopaCaparazon.gif"; 
		return new Sprite(ruta,0,6,0,0);
	}
	
	public Sprite getKoopaTroopaMuerto() {
		String ruta = "/Imagenes/KoopaTroopaMuerto.gif"; 
		return new Sprite(ruta,0,6,0,0);
	}
	
	public Sprite getGoomba() {
		String ruta = "/Imagenes/Goomba.gif";
        return new Sprite(ruta,8,7,0,0);
	}
	
	public Sprite getGoombaMuerto() {
		String ruta = "/Imagenes/GoombaMuerto.gif";
        return new Sprite(ruta,8,7,0,0);
	}
	
	public Sprite getBuzzyBeetleCaminandoAizquierda() {
		String ruta = "/Imagenes/BuzzyBeetleCaminandoAIzquierda.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getBuzzyBeetleCaminandoADerecha() {
		String ruta = "/Imagenes/BuzzyBeetleCaminandoADerecha.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getBuzzyBeetleModoCaparazon() {
		String ruta = "/Imagenes/BuzzyBeetleCaparazon.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getLakituOrientacionDerecha() {			
		String ruta = "/Imagenes/LakituOrientacionDerecha.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getLakituOrientacionIzquierda() {			
		String ruta = "/Imagenes/LakituOrientacionIzquierda.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getLakituMuerto() {			
		String ruta = "/Imagenes/LakituOMuerto.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	
	
	
	public Sprite getSpinyOrientacionDerecha() {			
		String ruta = "/Imagenes/SpinyOrientacionDerecha.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getSpinyOrientacionIzquierda() {			
		String ruta = "/Imagenes/SpinyOrientacionIzquierda.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getSpinyHuevo(){			
		String ruta = "/Imagenes/SpinyHuevo.gif";
        return new Sprite(ruta,0,0,0,0);
	}

	public Sprite getSpinyMuerto(){			
		String ruta = "/Imagenes/SpinyMuerto.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPiranhaPlant() {	
		String ruta = "/Imagenes/PiranhaPlant.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getBloqueDePregunta() {
		String ruta = "/Imagenes/BloqueDePregunta.gif";
        return new Sprite(ruta,7,27,0,0);
	}
	
	public Sprite getBloqueSolido() {
		String ruta = "/Imagenes/BloqueSolido.png";
        return new Sprite(ruta,7,20,0,0);
	}
	
	public Sprite getTuberia() {
		String ruta = "/Imagenes/Tuberia.png";
        return new Sprite(ruta,14,20,0,0);
	}
	
	public Sprite getLadrilloSolido() {
		String ruta = "/Imagenes/BloqueDeLadrillo.png"; 
        return new Sprite(ruta,0,27,0,0);
	}
	
	public Sprite getBandera() {	
		String ruta = "/Imagenes/BanderaFinDelMapa.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getEstrella() {
		String ruta = "/Imagenes/Estrella.gif";
        return new Sprite(ruta,26,0,0,0);
	}
	
	public Sprite getHongo() {
		String ruta = "/Imagenes/SuperHongo.png";  
        return new Sprite(ruta,7,0,0,0);
	}
	
	public Sprite getFlorDeFuego() {
		String ruta = "/Imagenes/FlorDeFuego.png";
        return new Sprite(ruta,20,0,0,0);
	}
	
	public Sprite getHongoDeVida() {
		String ruta = "/Imagenes/HongoDeVida.png";
        return new Sprite(ruta,14,0,0,0);
	}
	
	public Sprite getMoneda() {
		String ruta = "/Imagenes/Moneda.gif";
		return new Sprite(ruta,1,0,0,0);
	}
	
	public Sprite getBolaDeFuego(){			
		String ruta = "/Imagenes/BolaDeFuego.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	
}
