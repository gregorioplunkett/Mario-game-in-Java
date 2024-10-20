package Fabricas;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.RasterFormatException;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;



public class Sprite {
	
	private String RutaDeImagen;
    private int posicionX, posicionY, Ancho, Largo;
   
    public Sprite(String rutaObtenida, int x, int y, int ancho, int largo) {
        RutaDeImagen = rutaObtenida;
        posicionX = x;
        posicionY= y;
        Ancho = ancho;
        Largo = largo;
    }
    
    public void setPosicion(int x, int y) {
    	posicionX = x;
    	posicionY = y;
    }
    
    public int getX() {
        return posicionX;
    }
    
    public int getY() {
        return posicionY;
    }
    
    public int getAncho() {
    	return Ancho;
    }
    
    public int getAltura() {
    	return Largo;
    }
    
    public String getRutaDeSprite(){
    	return RutaDeImagen;
    }
}

