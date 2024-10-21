package Vista;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.event.KeyAdapter;
import java.awt.image.BufferedImage;
import java.awt.image.RasterFormatException;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import Entidades.BuzzyBeetle;
import Entidades.Goomba;
import Entidades.KoopaTroopa;
import Entidades.Lakitu;
import Entidades.PersonajeJugable;
import Fabricas.Sprite;
import Logica.Mapa;
import Plataformas.BloqueDePregunta;
import Plataformas.BloqueSolido;
import Plataformas.LadrilloSolido;
import Plataformas.Tuberia;
import java.util.ArrayList;

public class PantallaDeJuego extends JPanel {
    private ControladorDeVistas ControladorDeVistasAsociado;
    private Image FondoDelJuego;
    
    private PersonajeJugable Mario;
    private Sprite spriteMario, SpriteADibujar;
    
    private BufferedImage imagenRecortadaPlataforma,imagenPlataforma,imagenEnemigo,imagenRecortadaEnemigo;
    
    private ArrayList<BufferedImage> imagenesOriginales;
    private ArrayList<Integer> posicionesX; 
    private ArrayList<Integer> posicionesY; 
    private int LimiteMapIzquierdo;
    private int LimiteMapDerecho;
    private int spriteX;  
    private int spriteY;  
    private int spriteWidth;  
    private int spriteHeight;
    private Camara camaraAsociadaAlJugador;
    private Sonido reproductor;
    private KeyAdapter oyenteFlechasLaterales;
    private KeyAdapter oyenteFlechaSaltoPresionada;
    private PersonajeJugable personajeJugable;
    private ObserverGrafico observerGraficoAsociado;
    
    public PantallaDeJuego(ControladorDeVistas controladorDeVistasRecibido) {
        ControladorDeVistasAsociado = controladorDeVistasRecibido;
        agregar_imagen_fondo();
        setFocusable(true);
        seteoDePosicionDelJugador();
        ReproducirMusicaDelJuego();
        //iniciarEntidadesYenemigos();
        
    }
   
    public void paintComponent(Graphics g) {
        super.paintComponent(g); 
        g.drawImage(FondoDelJuego, -camaraAsociadaAlJugador.getX(), camaraAsociadaAlJugador.getY(), this);
      //  ImageIcon imagenSprite = new ImageIcon(SpriteADibujar.getRutaDeSprite());
     //   g.drawImage(imagenSprite.getImage(),100,100,this);
        // Dibujar todas las imágenes desde la lista
//        for (int i = 0; i < imagenesOriginales.size(); i++) {
//            BufferedImage imagen = imagenesOriginales.get(i);
//            int x = posicionesX.get(i);
//            int y = posicionesY.get(i);
//            g.drawImage(imagen, x - camaraAsociadaAlJugador.getX(), y - camaraAsociadaAlJugador.getY(), this);
//        }
        
    }
    
    
    private void seteoDePosicionDelJugador() {
        spriteX = 52;  
        spriteY = 45;  
        camaraAsociadaAlJugador = new Camara(1200, 700); // Tamaño de la ventana de la cámara
        camaraAsociadaAlJugador.seguirPersonajeJugable(50);
    	
    }

    private void ReproducirMusicaDelJuego() {
        reproductor = new Sonido();
        reproductor.IniciarReproducirCancionDelJuego();
    }
    


	private void agregar_imagen_fondo() {
        setLayout(null);
        setFocusable(true);
        ImageIcon icono_imagen = new ImageIcon(this.getClass().getResource("/Imagenes/FondoDelJuego.png"));
        FondoDelJuego = icono_imagen.getImage().getScaledInstance(1500 * 8, 700, Image.SCALE_SMOOTH);
        LimiteMapIzquierdo = 0;
        LimiteMapDerecho = 11312;
        repaint();
    }
    
    
    
  /*  public int getPosXPersonaje() {
    	return hitboxPersonaje.x;
    }
    
    public int getPosYPersonaje() {
    	return hitboxPersonaje.y;
    }
    
    public void setPosXPersonaje(int x) {
    	hitboxPersonaje.setLocation(x, hitboxPersonaje.y);
    }
    
    public void setPosYPersonaje(int y) {
    	hitboxPersonaje.setLocation(hitboxPersonaje.x, y);
    }*/
    
    public int getLimiteMapaDerecho() {
    	return LimiteMapDerecho;
    }
    
    public int getLimiteMapaIzquierdo() {
    	return LimiteMapIzquierdo;
    }
    
    public Camara getCamara() {
    	return camaraAsociadaAlJugador;
    }
    
    
    public Sonido getReproductorSonido() {
    	return reproductor;
    }
    
    
	
}