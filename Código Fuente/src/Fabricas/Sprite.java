package Fabricas;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.RasterFormatException;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;



public class Sprite {
	
	private String RutaDeImagen;
	
    public Sprite(String rutaObtenida) {
        RutaDeImagen = rutaObtenida;
    }
   
    public String getRutaDeSprite(){
    	return RutaDeImagen;
    }
    
}

