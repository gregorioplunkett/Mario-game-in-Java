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

	public void importarImagen() {
        InputStream spritesgenerales = getClass().getResourceAsStream("/Imagenes/spriteGenerales.png");
        
        try {
            ImagenSprites = ImageIO.read(spritesgenerales);
       
        } catch (NullPointerException  | IOException e) {
            System.out.println("La imagen no fue encontrada en la ruta especificada.");
        }
    }
    
	private BufferedImage obtenerSprite(int x, int y, int ancho, int alto) {
		try {
			return ImagenSprites.getSubimage(x, y, ancho, alto);
		} catch (RasterFormatException e) {
			System.out.println("Error al recortar la imagen: " + e.getMessage());
			return null;
		}
	}

	public Sprite getPersonajeJugable() {
		//BufferedImage sprite = obtenerSprite(0, 0, 32, 32);  // Cambia las coordenadas según la hoja de sprites
        return new Sprite("Sprite",0,0,0,0);
	}
	public Sprite getKoopaTroopa() {
		//BufferedImage sprite = obtenerSprite(0, 6, 8, 8); 
		return new Sprite("Sprite",0,6,0,0);
	}
	public Sprite getGoomba() {
		//BufferedImage sprite = obtenerSprite(8, 7, 7, 8); 
        return new Sprite("Sprite",8,7,0,0);
	}
	public Sprite getBuzzyBeetle() {	//no esta en spriteGenerales
		//BufferedImage sprite = obtenerSprite(0, 0, 32, 32); 
        return new Sprite("Sprite",0,0,0,0);
	}
	public Sprite getLakitu() {			//no esta en sprite generales
		//BufferedImage sprite = obtenerSprite(0, 0, 32, 32); 
        return new Sprite("Sprite",0,0,0,0);
	}
	public Sprite getSpiny() {			//no esta en spriteGenerales
		//BufferedImage sprite = obtenerSprite(0, 0, 32, 32);  
        return new Sprite("Sprite",0,0,0,0);
	}
	public Sprite getPiranhaPlant() {	//no esta en spriteGenerales
		//BufferedImage sprite = obtenerSprite(0, 0, 32, 32); 
        return new Sprite("Sprite",0,0,0,0);
	}
	public Sprite getBloqueDePregunta() {
		//BufferedImage sprite = obtenerSprite(7, 27, 7, 7);  
        return new Sprite("Sprite",7,27,0,0);
	}
	public Sprite getBloqueSolido() {
		//BufferedImage sprite = obtenerSprite(7, 20, 7, 7);  
        return new Sprite("Sprite",7,20,0,0);
	}
	public Sprite getTuberia() {
		//BufferedImage sprite = obtenerSprite(14, 20, 10, 14); 
        return new Sprite("Sprite",14,20,0,0);
	}
	public Sprite getLadrilloSolido() {
		//BufferedImage sprite = obtenerSprite(0, 27, 7, 7);  
        return new Sprite("Sprite",0,27,0,0);
	}
	public Sprite getBandera() {	//no esta en spriteGenerales
		//BufferedImage sprite = obtenerSprite(0, 0, 32, 32);  
        return new Sprite("Sprite",0,0,0,0);
	}
	public Sprite getVacio() {
		//BufferedImage sprite = obtenerSprite(0, 0, 32, 32);  
        return new Sprite("Sprite",0,0,0,0);
	}
	public Sprite getEstrella() {
		//BufferedImage sprite = obtenerSprite(26, 0, 6, 8); 
        return new Sprite("Sprite",26,0,0,0);
	}
	public Sprite getHongo() {
		//BufferedImage sprite = obtenerSprite(7, 0, 7, 7);  
        return new Sprite("Sprite",7,0,0,0);
	}
	public Sprite getFlorDeFuego() {
		//BufferedImage sprite = obtenerSprite(20, 0, 9, 6);  
        return new Sprite("Sprite",20,0,0,0);
	}
	public Sprite getHongoDeVida() {
		//BufferedImage sprite = obtenerSprite(14, 0, 7, 7);  
        return new Sprite("Sprite",14,0,0,0);
	}
	public Sprite getMoneda() {
		//BufferedImage sprite = obtenerSprite(1, 0, 4, 6); 
		return new Sprite("Sprite",1,0,0,0);
	}
	public Sprite getBloquePiso() {
		//BufferedImage sprite = obtenerSprite(1, 0, 4, 6); 
		return new Sprite("Sprite",1,0,0,0);
	}	
	public Sprite getBloqueEscalera() {
		//BufferedImage sprite = obtenerSprite(1, 0, 4, 6); 
		return new Sprite("Sprite",1,0,0,0);
	}		
}
