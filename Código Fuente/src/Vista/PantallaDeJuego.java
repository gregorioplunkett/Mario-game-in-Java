package Vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.MediaTracker;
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
    private JLabel FondoDelJuego;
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
    private JScrollPane  scrollPane;
    private int desplazamientoScroll = 0;
    

    
    public PantallaDeJuego(ControladorDeVistas controladorDeVistasRecibido) {
    	setLayout(new BorderLayout());
        ControladorDeVistasAsociado = controladorDeVistasRecibido;
        agregar_imagen_fondo();
       // agregarPausa();
        setFocusable(true);
        seteoDePosicionDelJugador();
        ReproducirMusicaDelJuego();
        //iniciarEntidadesYenemigos();
        
     
    }
    
   public void setCosas() {
	   personajeJugable = ControladorDeVistasAsociado.getMapa().getPersonajeJugable();
	   
   }
   
    public void paintComponent(Graphics g) {
        super.paintComponent(g); 
//        g.setColor(Color.GREEN);
//        g.drawRect(personajeJugable.getHitBox().getPosX(),personajeJugable.getHitBox().getPosY(), personajeJugable.getHitBox().getAncho(), personajeJugable.getHitBox().getAlto());
//        g.fillRect(personajeJugable.getHitBox().getPosX(),personajeJugable.getHitBox().getPosY(), personajeJugable.getHitBox().getAncho(), personajeJugable.getHitBox().getAlto());

        
//      
////        g.drawImage(FondoDelJuego, -camaraAsociadaAlJugador.getX(), camaraAsociadaAlJugador.getY(), this);
////        ImageIcon imagenSprite = new ImageIcon(SpriteADibujar.getRutaDeSprite());
// //       g.drawImage(imagenSprite.getImage(),100,100,this);
//        // Dibujar todas las imágenes desde la lista
////        for (int i = 0; i < imagenesOriginales.size(); i++) {
////            BufferedImage imagen = imagenesOriginales.get(i);
////            int x = posicionesX.get(i);
////            int y = posicionesY.get(i);
////            g.drawImage(imagen, x - camaraAsociadaAlJugador.getX(), y - camaraAsociadaAlJugador.getY(), this);
////        }
//        
//        
//        for (Plataforma plataforma : ControladorDeVistasAsociado.getMapa().getPlataformas()) {
//        	String rutaImagen = plataforma.getSprite().getRutaDeSprite(); 
//            Image imagen = cargarImagen(rutaImagen); 
//        	if (imagen != null) { 
//                g.drawImage(imagen, plataforma.getX() - LimiteMapIzquierdo, plataforma.getY(), null); 
//            }
//        }
//        
//        for (PowerUp powerup : ControladorDeVistasAsociado.getMapa().getPowerUps()) {
//        	String rutaImagen = powerup.getSprite().getRutaDeSprite();
//        	Image imagen = cargarImagen(rutaImagen);
//        	if (imagen != null) {
//        		g.drawImage(imagen, powerup.getX() - LimiteMapIzquierdo, powerup.getY(), null); 
//        	}
//        }
//        
//        for (Enemigo enemigo : ControladorDeVistasAsociado.getMapa().getEnemigos()) {
//        	String rutaImagen = enemigo.getSprite().getRutaDeSprite();
//        	Image imagen = cargarImagen(rutaImagen);
//        	if (imagen != null) {
//        		g.drawImage(imagen, enemigo.getX() - LimiteMapIzquierdo, enemigo.getY(), null); 
//        	}
//        }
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
        //camaraAsociadaAlJugador.seguirPersonajeJugable(50);
    	
    }

    private void ReproducirMusicaDelJuego() {
        reproductor = new Sonido();
        reproductor.IniciarReproducirCancionDelJuego();
    }
    
   /* private void agregarPausa() {
    	miPantallaDePausa = new PantallaDePausa();
    }*/

	private void agregar_imagen_fondo() {
		LimiteMapIzquierdo = 0;
	    LimiteMapDerecho = 11312;
	    ImageIcon icono_imagen = new ImageIcon(this.getClass().getResource("/Imagenes/FondoDelJuego.png"));
	    Image imagen_escalada = icono_imagen.getImage().getScaledInstance(1500 * 8, 700, Image.SCALE_SMOOTH);
	   
	    FondoDelJuego = new JLabel(new ImageIcon(imagen_escalada));
	    FondoDelJuego.setLayout(null);
	    FondoDelJuego.setBounds(0, 0, 1500 * 8, 700); //Imagen de fondo tiene 12000 x 700 ancho y alto

	    scrollPane = new JScrollPane(FondoDelJuego);
	    scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
	    scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
	    scrollPane.setBounds(0, 0, 1200, 700); // en el tercer valor le doy el ancho de la ventana que coincidira con la ventaja JFrame y el alto 700 que coincidira con el Jframe tmb
	    this.add(scrollPane, BorderLayout.CENTER);
    }
	    
	
	
	public void actualizarScrollBar(int posicionActualDeMarioEnX) {
	    // Definir el ancho de la vista del JScrollPane
	    int anchoVista = scrollPane.getViewport().getWidth(); //le pido el ancho al scrollpane que es 1200
	    int posicionDeMario = posicionActualDeMarioEnX;
	    int nuevaPosicionScrollBar = 0;

	    // Si Mario pasa la mitad del ancho de la ventana como asi tambien la de scrollpane
	    if (posicionDeMario >= anchoVista / 2) {
	    	
	        nuevaPosicionScrollBar = posicionDeMario - (anchoVista / 2); // 601 - 600 = 1
	                                                                     // el scrollpane avanza a la posicion 1  
	    }

	    // Limito la posicion del scroll para que no se salga del rango 10800
	    int maxScroll = FondoDelJuego.getWidth() - anchoVista; //12000 - 1200 = 10800
	    nuevaPosicionScrollBar = Math.min(nuevaPosicionScrollBar, maxScroll);
//	    System.out.println("Posicion del fondo" + maxScroll);
//	    System.out.println("Posicion del fondo" + nuevaPosicionScrollBar);
//	    System.out.println("Posicion de Mario " + posicionDeMario);


	    scrollPane.getHorizontalScrollBar().setValue(nuevaPosicionScrollBar);
	}
	
	public JLabel getFondo() {
		return FondoDelJuego;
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
    
   
    
    
    
    
//    private void agregarScrollBarHorizontal() {
//        barraScroll = new JScrollBar(JScrollBar.HORIZONTAL, 0, 1200, LimiteMapIzquierdo, LimiteMapDerecho);
//        barraScroll.setBounds(0, 0, 1200, 20);
//        barraScroll.addAdjustmentListener(new AdjustmentListener() {
//            public void adjustmentValueChanged(AdjustmentEvent e) {
//                LimiteMapIzquierdo = e.getValue();
//                repaint();
//            }
//        });
//
//        this.add(barraScroll);
//    }
//
//    public void actualizarScrollBar(int posX) {
//        int nuevaPosicion = (posX - (1200 / 2)) + 100;
//        if (nuevaPosicion < LimiteMapIzquierdo) {
//            nuevaPosicion = LimiteMapIzquierdo;
//        } else if (nuevaPosicion > LimiteMapDerecho - getWidth()) {
//            nuevaPosicion = LimiteMapDerecho - getWidth();
//        }
//        barraScroll.setValue(nuevaPosicion);
//    }
    
    
    /* private void agregarPausa() {
	miPantallaDePausa = new PantallaDePausa();
	}*/
    
	
}