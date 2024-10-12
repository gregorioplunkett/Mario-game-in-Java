package Vista;

import java.awt.Color;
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

public class PantallaDeJuego extends JPanel{
    private ControladorDeVistas ControladorDeVistasAsociado;
    private Image FondoDelJuego;
    private BufferedImage mario, subMario;
    private int Xposicion = 0;
    private int Yposicion= 0;
   
    
    public PantallaDeJuego(ControladorDeVistas controladorDeVistasRecibido) {
    	ControladorDeVistasAsociado = controladorDeVistasRecibido;
    	
    	
    	setLayout(null);
    	agregar_imagen_fondo();
    	addKeyListener(new Input(this));
    	importarImagen();
    	  Xposicion = 50; // Cerca del borde izquierdo
    	  Yposicion = getHeight() + 555;
    }
 
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
   
        // Dibuja el fondo si está disponible
        if (FondoDelJuego != null) {
            g.drawImage(FondoDelJuego, 0, 0, this);
        }
        
        // Verifica que la imagen de Mario esté cargada antes de dibujarla
        if (mario != null) {
            // Coordenadas del sprite de Mario en la hoja de sprites
            int spriteX = 50;  // Coordenada X del sprite dentro del sprite sheet
            int spriteY = 45;  // Coordenada Y del sprite dentro del sprite sheet
            int spriteWidth = 40;  // Ancho del sprite
            int spriteHeight = 50;  // Alto del sprite
          
            try {
            	
                subMario = mario.getSubimage(spriteX, spriteY, spriteWidth, spriteHeight);
                g.drawImage(subMario, Xposicion, Yposicion, 40, 50, null);
                
            } catch (RasterFormatException e) {
                System.out.println("Las coordenadas de la subimagen están fuera de los límites del sprite");
            }
            
        }
    }
   
    public void importarImagen() {
        InputStream spriteDeMario = getClass().getResourceAsStream("/Imagenes/MarioBros-Sprite.png");
        
        try {
            mario = ImageIO.read(spriteDeMario);
       
        } catch (NullPointerException  | IOException e) {
            System.out.println("La imagen no fue encontrada en la ruta especificada.");
        }
    }
    
    public void moverADerecha(int movimientoX) {
    	Xposicion += movimientoX;
    	repaint();
    }
    
    public void moverAIzquierda(int movimientoX) {
    	Xposicion -= movimientoX;
    	repaint();
    }
    
    public void moverHaciaArriba(int movimientoY) {
    	Yposicion -= movimientoY;
    	repaint();
    }
    
    protected void agregar_imagen_fondo() {
    	ImageIcon icono_imagen = new ImageIcon(this.getClass().getResource("/Imagenes/FondoDelJuego.png"));
        FondoDelJuego = icono_imagen.getImage().getScaledInstance(1500 * 8, 700, Image.SCALE_SMOOTH);
        repaint();
	}
}
