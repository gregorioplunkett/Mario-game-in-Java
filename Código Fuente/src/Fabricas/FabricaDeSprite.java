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
	
	public Sprite getPersonajeJugableDerecha() {
		String ruta = "/Imagenes/MarioStanding.png";
        return new Sprite(ruta,0,0,0,0);
	}
	public Sprite getPersonajeJugableIzquierda() {
		String ruta = "/Imagenes/MarioStandingLeft.png";
        return new Sprite(ruta,0,0,0,0);
	}
	public Sprite getPersonajeJugableDerechaGif() {
		String ruta = "/Imagenes/Mario.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	public Sprite getPersonajeJugableIzquierdaGif() {
		String ruta = "/Imagenes/MarioLeft.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	public Sprite getPersonajeJugableSaltoDerecha() {
		String ruta = "/Imagenes/MarioJumping.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPersonajeJugableSaltoIzquierda() {
		String ruta = "/Imagenes/MarioJumpingLeft.png";
        return new Sprite(ruta,0,0,0,0);
	}
	
	
	public Sprite getKoopaTroopaDerecha() {
		String ruta = "/Imagenes/KoopaTroopaGreen.gif"; 
		return new Sprite(ruta,0,6,0,0);
	}
	public Sprite getKoopaTroopaIzquierda() {
		String ruta = "/Imagenes/KoopaTroopaLeft.gif"; 
		return new Sprite(ruta,0,6,0,0);
	}
	
	public Sprite getGoomba() {
		String ruta = "/Imagenes/LittleGoomba.gif";
        return new Sprite(ruta,8,7,0,0);
	}
	
	public Sprite getBuzzyBeetleDerecha() {
		String ruta = "/Imagenes/BuzzyBeetle.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	public Sprite getBuzzyBeetleIzquierda() {
		String ruta = "/Imagenes/BuzzyBeetleLeft.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getLakituDerecha() {			
		String ruta = "/Imagenes/Lakitu.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	public Sprite getLakituIzquierda() {			
		String ruta = "/Imagenes/lakituLeft.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getSpinyDerecha() {			
		String ruta = "/Imagenes/Spiny.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	public Sprite getSpinyIzquierda() {			
		String ruta = "/Imagenes/SpinyLeft.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getPiranhaPlant() {	
		String ruta = "/Imagenes/PiranhaPlant.gif";
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getBloqueDePregunta() {
		String ruta = "/Imagenes/QuestionBlock.gif";
        return new Sprite(ruta,7,27,0,0);
	}
	
	public Sprite getBloqueSolido() {
		String ruta = "/Imagenes/EmptyBlock.png";
        return new Sprite(ruta,7,20,0,0);
	}
	public Sprite getTuberia() {
		String ruta = "/Imagenes/Pipeline.png";
        return new Sprite(ruta,14,20,0,0);
	}
	public Sprite getLadrilloSolido() {
		tring ruta = "/Imagenes/BrickBlockBrown.png"; 
        return new Sprite(ruta,0,27,0,0);
	}
	public Sprite getBandera() {	
		String ruta = "/Imagenes/FlagFromPole.png";
        return new Sprite(ruta,0,0,0,0);
	}
	public Sprite getVacio() {
		String ruta = "/Imagenes/nose.png";			//Sprite de vacio?
        return new Sprite(ruta,0,0,0,0);
	}
	
	public Sprite getEstrella() {
		String ruta = "/Imagenes/Starman.gif";
        return new Sprite(ruta,26,0,0,0);
	}
	public Sprite getHongo() {
		String ruta = "/Imagenes/MagicMushroom.png";  
        return new Sprite(ruta,7,0,0,0);
	}
	public Sprite getFlorDeFuego() {
		String ruta = "/Imagenes/FireFlower.png";
        return new Sprite(ruta,20,0,0,0);
	}
	public Sprite getHongoDeVida() {
		String ruta = "/Imagenes/1upMushroom.png";
        return new Sprite(ruta,14,0,0,0);
	}
	public Sprite getMoneda() {
		String ruta = "/Imagenes/CoinForBlueBG.gif";
		return new Sprite(ruta,1,0,0,0);
	}
	
	public Sprite getBloquePiso() {
		String ruta = "/Imagenes/nose.png";		//falta
		return new Sprite(ruta,1,0,0,0);
	}	
	public Sprite getBloqueEscalera() {
		String ruta = "/Imagenes/nose.png";			//falta
		return new Sprite(ruta,1,0,0,0);
	}		
}
