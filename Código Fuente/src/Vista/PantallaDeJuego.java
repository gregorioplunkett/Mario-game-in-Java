package Vista;

import Logica.Juego;
import java.awt.Color;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.awt.image.RasterFormatException;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;

import Entidades.PersonajeJugable;

public class PantallaDeJuego extends JPanel{
    private ControladorDeVistas ControladorDeVistasAsociado;
    private Image FondoDelJuego;
    private BufferedImage mario, subMario;
    private int LimiteMapIzquierdo;
    private int LimiteMapDerecho;
    private int Xposicion;
    private int Yposicion;
    private int spriteX;  
    private int spriteY;  
    private int spriteWidth;  
    private int spriteHeight;
    private Camara camaraAsociadaAlJugador;
    private int orientacionPJ;
    private Sonido reproductor;
    private int movimientoY;
    private int posicionDeVuelta;

    public PantallaDeJuego(ControladorDeVistas controladorDeVistasRecibido) {
    	ControladorDeVistasAsociado = controladorDeVistasRecibido;
    	agregar_imagen_fondo();
    	addKeyListener(new Input(this));
    	importarImagen();
    	seteoDePosicionDelJugador();
        SetVistaDeMarioEnMovimiento();
        ReproducirMusicaDelJuego();
    }
 
    public void paintComponent(Graphics g) {
    	
        super.paintComponent(g);
        g.drawImage(FondoDelJuego, -camaraAsociadaAlJugador.getX(), camaraAsociadaAlJugador.getY(), this);
        
        SetVistaDeMarioEnMovimiento();
        
            try {
            	
            	subMario = mario.getSubimage(spriteX, spriteY, spriteWidth, spriteHeight);
                g.drawImage(subMario, Xposicion - camaraAsociadaAlJugador.getX(), Yposicion - camaraAsociadaAlJugador.getY(), 40, 50, null);
                
            } catch (RasterFormatException e) {
                System.out.println("Las coordenadas de la subimagen están fuera de los límites del sprite");
            }
     }
    
    private void seteoDePosicionDelJugador() {
    	Xposicion = 50; 
    	Yposicion = 557;
    	spriteX = 50;  
    	spriteY = 45;  
    	camaraAsociadaAlJugador = new Camara(1200, 700); // Tamaño de la ventana de la cámara
        orientacionPJ = 1;
    }
    
    private void ReproducirMusicaDelJuego() {
    	reproductor = new Sonido();
        reproductor.IniciarReproducirCancionDelJuego();
    }
    
    private void SetVistaDeMarioEnMovimiento() {
    	camaraAsociadaAlJugador.seguirPersonajeJugable(Xposicion);
    	if (mario != null) {

            if (orientacionPJ == 0){ //PersonajeJugable se mueve a la izquierda             
                spriteX = 0;  
            } else{ 
                spriteX = 50; 
            }
            spriteY = 45; 
            spriteWidth = 40;  
            spriteHeight = 50; 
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
    	int nuevaPosicionX = Xposicion + movimientoX;
    	if (nuevaPosicionX < LimiteMapDerecho) {
            Xposicion = nuevaPosicionX;
        }       
        orientacionPJ = 1;
    	repaint();
    }
    
    public void moverAIzquierda(int movimientoX) {
        int nuevaPosicionX = Xposicion - movimientoX;       
        if (nuevaPosicionX > camaraAsociadaAlJugador.getX()) {
            Xposicion = nuevaPosicionX;
        }
        orientacionPJ = 0;
    	repaint();
    }
    
    public void moverHaciaArriba(int movimientoDeSaltoY) {
        movimientoY = movimientoDeSaltoY;
        posicionDeVuelta = Yposicion;
        reproductor.SonidoDeSalto();
        Timer subirTimer = new Timer(5, new ActionListener() { 
            public void actionPerformed(ActionEvent eventoDeSaltoSubida) {
                if (movimientoY > 0) {
                    Yposicion--; // Sube al mario
                    repaint(); // Redibujar el personaje
                    movimientoY--; // Reducir el valor del movimiento
                } else {
                    ((Timer) eventoDeSaltoSubida.getSource()).stop(); // Detener temporizador
                    bajarPersonaje(posicionDeVuelta); // Comenzar la bajada
                }
            }
        });
        subirTimer.start(); // Iniciar el temporizador de subida
    }

    public void bajarPersonaje(int posicionDeVuelta) {
        Timer bajarTimer = new Timer(5, new ActionListener() {
            public void actionPerformed(ActionEvent eventoDeSaltoBajada) {
                if (Yposicion < posicionDeVuelta) {
                    Yposicion++; // Baja al mario
                    repaint(); // Redibujar el personaje
                } else {
                    ((Timer) eventoDeSaltoBajada.getSource()).stop(); // Detener temporizador
                }
            }
        });
        bajarTimer.start(); // Iniciar el temporizador de bajada
    }
    
    protected void agregar_imagen_fondo() {
    	setLayout(null);
    	setFocusable(true);
    	ImageIcon icono_imagen = new ImageIcon(this.getClass().getResource("/Imagenes/FondoDelJuego.png"));
        FondoDelJuego = icono_imagen.getImage().getScaledInstance(1500 * 8, 700, Image.SCALE_SMOOTH);
        LimiteMapIzquierdo = 0;
        LimiteMapDerecho = 11312;
        repaint();
	}
    
    
}
