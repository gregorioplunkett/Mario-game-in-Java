package Vista;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.event.AdjustmentEvent;
import java.awt.event.AdjustmentListener;
import java.awt.event.KeyAdapter;
import java.awt.image.BufferedImage;
import java.awt.image.RasterFormatException;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;

import Entidades.BuzzyBeetle;
import Entidades.Enemigo;
import Entidades.Goomba;
import Entidades.KoopaTroopa;
import Entidades.Lakitu;
import Entidades.PersonajeJugable;
import Fabricas.Sprite;
import Logica.Mapa;
import Plataformas.BloqueDePregunta;
import Plataformas.BloqueSolido;
import Plataformas.LadrilloSolido;
import Plataformas.Plataforma;
import Plataformas.Tuberia;
import PowerUps.PowerUp;

import java.util.ArrayList;

public class PantallaDeJuego extends JPanel {
    private ControladorDeVistas ControladorDeVistasAsociado;
    private Image FondoDelJuego;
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
    private PantallaDePausa miPantallaDePausa;
    private JScrollBar barraScroll;
    private int desplazamientoScroll = 0;
    
    private JLabel Fondo;
    
    public PantallaDeJuego(ControladorDeVistas controladorDeVistasRecibido) {
        ControladorDeVistasAsociado = controladorDeVistasRecibido;
        agregar_imagen_fondo();
       // agregarPausa();
        setFocusable(true);
        seteoDePosicionDelJugador();
        ReproducirMusicaDelJuego();
        //iniciarEntidadesYenemigos();
    }
    
   
   
    public void paintComponent(Graphics g) {
        super.paintComponent(g); 
        g.drawImage(FondoDelJuego, -LimiteMapIzquierdo, 0, this);
      
//        g.drawImage(FondoDelJuego, -camaraAsociadaAlJugador.getX(), camaraAsociadaAlJugador.getY(), this);
//        ImageIcon imagenSprite = new ImageIcon(SpriteADibujar.getRutaDeSprite());
 //       g.drawImage(imagenSprite.getImage(),100,100,this);
        // Dibujar todas las imágenes desde la lista
//        for (int i = 0; i < imagenesOriginales.size(); i++) {
//            BufferedImage imagen = imagenesOriginales.get(i);
//            int x = posicionesX.get(i);
//            int y = posicionesY.get(i);
//            g.drawImage(imagen, x - camaraAsociadaAlJugador.getX(), y - camaraAsociadaAlJugador.getY(), this);
//        }
        
        //    setComponentZOrder(Fondo, getComponentCount() - 1); 
        //    PersonajeJugable personajeJugable = ControladorDeVistasAsociado.getMapa().getPersonajeJugable();     JLABEL PARA EL JUGADOR
        //    JLabel LabelJugador = new JLabel(new ImageIcon(personajeJugable.getSprite().getRutaDeSprite()));
         //   LabelJugador.setBounds(personajeJugable.getHitBox().getPosX(),personajeJugable.getHitBox().getPosY(),personajeJugable.getHitBox().getAncho(),personajeJugable.getHitBox().getAlto());
        for (Plataforma plataforma : ControladorDeVistasAsociado.getMapa().getPlataformas()) {
        	String rutaImagen = plataforma.getSprite().getRutaDeSprite(); 
            Image imagen = cargarImagen(rutaImagen); 
        	if (imagen != null) { 
                g.drawImage(imagen, plataforma.getX() - LimiteMapIzquierdo, plataforma.getY(), null); 
            }
        	
        	  //	JLabel LabelDePlataforma = new JLabel(new ImageIcon(plataforma.getSprite().getRutaDeSprite()));
            //	int posX = plataforma.getHitBox().getPosX() - LimiteMapIzquierdo;
            //	int posY = plataforma.getHitBox().getPosY();
            //	LabelDePlataforma.setBounds(posX, posY, plataforma.getHitBox().getAncho(), plataforma.getHitBox().getAlto());
            //	Fondo.add(LabelDePlataforma); JLABEL PLATAFORMA
        }
        
        for (PowerUp powerup : ControladorDeVistasAsociado.getMapa().getPowerUps()) {
        	String rutaImagen = powerup.getSprite().getRutaDeSprite();
        	Image imagen = cargarImagen(rutaImagen);
        	if (imagen != null) {
        		g.drawImage(imagen, powerup.getX() - LimiteMapIzquierdo, powerup.getY(), null); 
        	}
        }
        
        for (Enemigo enemigo : ControladorDeVistasAsociado.getMapa().getEnemigos()) {
        	String rutaImagen = enemigo.getSprite().getRutaDeSprite();
        	Image imagen = cargarImagen(rutaImagen);
        	if (imagen != null) {
        		g.drawImage(imagen, enemigo.getX() - LimiteMapIzquierdo, enemigo.getY(), null); 
        	}
        }
    }
    
    public Image cargarImagen(String ruta) {
  
        try {
        	String rutaImagen = "./Recursos";
            return ImageIO.read(new File(rutaImagen + ruta));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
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
    
   /* private void agregarPausa() {
    	miPantallaDePausa = new PantallaDePausa();
    }*/

	private void agregar_imagen_fondo() {
        setLayout(null);
        setFocusable(true);
        ImageIcon icono_imagen = new ImageIcon(this.getClass().getResource("/Imagenes/FondoDelJuego.png"));
        FondoDelJuego = icono_imagen.getImage().getScaledInstance(1500 * 8, 700, Image.SCALE_SMOOTH);
        
        //    Image Tamañoimagen = icono_imagen.getImage().getScaledInstance(1500 * 8, 700, Image.SCALE_SMOOTH);
        //    Fondo = new JLabel(new ImageIcon(Tamañoimagen));         //FONDO JLABEL
        //    Fondo.setBounds(0, 0, 1500 * 8, 700);
        //    add(Fondo);      
        
        LimiteMapIzquierdo = 0;
        LimiteMapDerecho = 11312;
        agregarScrollBarHorizontal();
        repaint();

    }
	
	private void agregarScrollBarHorizontal() {
        barraScroll = new JScrollBar(JScrollBar.HORIZONTAL, 0, 1200, LimiteMapIzquierdo, LimiteMapDerecho);
        barraScroll.setBounds(0, 655, 1200, 20);
        barraScroll.addAdjustmentListener(new AdjustmentListener() {
            public void adjustmentValueChanged(AdjustmentEvent e) {
            	LimiteMapIzquierdo = e.getValue();
                repaint();
            }
        });
              
        this.add(barraScroll);
    }
	
	public void actualizarScrollBar(int posX) {
	    int nuevaPosicion = (posX - (1200 / 2));
	    if (nuevaPosicion < LimiteMapIzquierdo) {
	        nuevaPosicion = LimiteMapIzquierdo;
	    } else if (nuevaPosicion > LimiteMapDerecho - getWidth()) {
	        nuevaPosicion = LimiteMapDerecho - getWidth();
	    }
	    barraScroll.setValue(nuevaPosicion);
	}
    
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