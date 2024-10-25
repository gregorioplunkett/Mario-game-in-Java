package Fabricas;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.RasterFormatException;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;



public class Sprite {
	
	private String RutaDeImagen;
	private int MiAncho, MiAlto;
	
    public Sprite(String rutaObtenida,int AnchoRecibido, int AltoRecibido) {
        RutaDeImagen = rutaObtenida;
        MiAncho = AnchoRecibido;
        MiAlto = AltoRecibido;
    }
 
    public void setAncho(int AnchoRecibido) {
    	MiAncho = AnchoRecibido;  
    }
    
    public void setAlto(int LargoRecibido) {
    	MiAlto = LargoRecibido;
    }
    
    public int getAncho() {
    	return MiAncho;
    }
    
    public int getAlto() {
    	return MiAlto;
    }
    
    public String getRutaDeSprite(){
    	return RutaDeImagen;
    }
    
}

