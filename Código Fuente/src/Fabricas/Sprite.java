package Fabricas;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.RasterFormatException;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;



public class Sprite {
    //private BufferedImage imagen;
	private String imagen;
    private int x, y;
    
    public Sprite(String imagen, int x, int y) {
        this.imagen = imagen;
        this.x = x;
        this.y = y;
    }
    
    public void dibujar(Graphics g) {
        //g.drawImage(imagen, x, y, null);  // Dibuja la imagen en la posición (x, y)
    }
    
    //public BufferedImage getImagen() {
        //return imagen;
    //}
    
    public void setPosicion(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
}

