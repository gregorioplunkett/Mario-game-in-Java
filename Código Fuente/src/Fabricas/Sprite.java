package Fabricas;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.RasterFormatException;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;



public class Sprite {
	
	private String RutaDeImagen;
	private int MiAncho, MiLargo;
	
    public Sprite(String rutaObtenida,int AnchoRecibido, int LargoRecibido) {
        RutaDeImagen = rutaObtenida;
        MiAncho = AnchoRecibido;
        MiLargo = LargoRecibido;
    }
 
    public void setAncho(int AnchoRecibido) {
    	MiAncho = AnchoRecibido;  
    }
    
    public void setAlto(int LargoRecibido) {
    	MiLargo = LargoRecibido;
    }
    
    public int getAncho() {
    	return MiAncho;
    }
    
    public int getAlto() {
    	return MiLargo;
    }
    
    public String getRutaDeSprite(){
    	return RutaDeImagen;
    }
    
}

