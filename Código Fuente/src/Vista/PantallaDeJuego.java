package Vista;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.image.BufferedImage;
import java.awt.image.RasterFormatException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.Timer;

import Entidades.Enemigo;
import Entidades.Goomba;
import Entidades.KoopaTroopa;
import Logica.Mapa;
import Plataformas.BloqueDePregunta;
import Plataformas.BloqueSolido;
import Plataformas.LadrilloSolido;
import Plataformas.Plataforma;
import Plataformas.Tuberia;

import java.util.ArrayList;

public class PantallaDeJuego extends JPanel {
    private ControladorDeVistas ControladorDeVistasAsociado;
    private Image FondoDelJuego;
    private BufferedImage mario, subMario;
    private BufferedImage imagenRecortadaPlataforma,imagenPlataforma,imagenEnemigo,imagenRecortadaEnemigo;
    private ArrayList<BufferedImage> imagenesOriginales;
    private ArrayList<Integer> posicionesX; 
    private ArrayList<Integer> posicionesY; 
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
    private ObserverGrafico observerGraficoAsociado;
    
    public PantallaDeJuego(ControladorDeVistas controladorDeVistasRecibido) {
        ControladorDeVistasAsociado = controladorDeVistasRecibido;
        agregar_imagen_fondo();
        addKeyListener(new Input(this));
        importarImagen();
        seteoDePosicionDelJugador();
        SetVistaDeMarioEnMovimiento();
        ReproducirMusicaDelJuego();
        iniciarEntidadesYenemigos();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g); 

        g.drawImage(FondoDelJuego, -camaraAsociadaAlJugador.getX(), camaraAsociadaAlJugador.getY(), this);

        // Dibujar todas las imágenes desde la lista
        for (int i = 0; i < imagenesOriginales.size(); i++) {
            BufferedImage imagen = imagenesOriginales.get(i);
            int x = posicionesX.get(i);
            int y = posicionesY.get(i);
            g.drawImage(imagen, x - camaraAsociadaAlJugador.getX(), y - camaraAsociadaAlJugador.getY(), this);
        }

        SetVistaDeMarioEnMovimiento();
        try {
            subMario = mario.getSubimage(spriteX, spriteY, spriteWidth, spriteHeight);
            g.drawImage(subMario, Xposicion - camaraAsociadaAlJugador.getX(), Yposicion - camaraAsociadaAlJugador.getY(), 40, 50, null);
        } catch (RasterFormatException e) {
            System.out.println("Las coordenadas de la subimagen están fuera de los límites del sprite");
        }
    }

    public Observer incorporarEntidad(EntidadGrafica EntidadRecibida) {
		ObserverGrafico observerEntidad = new ObserverGrafico(EntidadRecibida);
		imagenDeEntidad.add(observerEntidad);	
		return observerEntidad;
	}
	
	public Observer incorporarPowerUP(EntidadGrafica PowerUpRecibido) {
		ObserverGrafico observerPowerUP = new ObserverGrafico(PowerUpRecibido);
		imagenDePowerUp.add(observerPowerUP);	
		return observerPowerUP;
	}
	
	public Observer incorporar_silueta(EntidadGrafica BloqueRecibido) {
		ObserverGrafico observerBloque = new ObserverGrafico(BloqueRecibido);
		imagenDeBloque.add(observerBloque);	
		return observerBloque;
	}
    
    private void seteoDePosicionDelJugador() {
        Xposicion = 50; 
        Yposicion = 557;
        spriteX = 52;  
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
        } catch (NullPointerException | IOException e) {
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
        Timer subirTimer = new Timer(-100, new ActionListener() { 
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
    
    private void iniciarEntidadesYenemigos() {
    	imagenesOriginales = new ArrayList<BufferedImage>();
    	posicionesX = new ArrayList<Integer>();
    	posicionesY = new ArrayList<Integer>();
    	Mapa mapaActualJuego = ControladorDeVistasAsociado.getJuego().getMapaDelJuego();    
			try {
				for (LadrilloSolido elemento : mapaActualJuego.getPlataformasLadrillos()) {
					agregarImagenDeBloqueDeLadrillo("src/Imagenes/spriteGenerales.png", elemento.getX(), elemento.getY());
				}
				
				for (BloqueDePregunta elemento : mapaActualJuego.getPlataformasBloquePregunta()) {
					agregarImagenDeBloqueBloqueDePregunta("src/Imagenes/spriteGenerales.png", elemento.getX(), elemento.getY());
				}
								
				for (Goomba elemento : mapaActualJuego.getEnemigosGoomba()) {
					agregarImagenDeGoomba("src/Imagenes/spriteGenerales.png", elemento.getX(), elemento.getY());
				}
				
				for (KoopaTroopa elemento : mapaActualJuego.getEnemigosKoopa()) {
					agregarImagenKoopaTroopa("src/Imagenes/spriteGenerales.png", elemento.getX(), elemento.getY());
				}
				
				for (BloqueSolido elemento : mapaActualJuego.getPlataformasBloqueSolido()) {
					agregarImagenDeBloqueBloqueSolido("src/Imagenes/spriteGenerales.png", elemento.getX(), elemento.getY());
				}
				
				for (Tuberia elemento : mapaActualJuego.getPlataformasTuberia()) {
					agregarTuberia("src/Imagenes/spriteGenerales.png", elemento.getX(), elemento.getY());
				}
				
				
			} catch (Exception e) {
				e.printStackTrace();
			}           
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
    
    private void agregarImagenDeBloqueDeLadrillo(String rutaImagen, int x, int y) {
        try {
            imagenPlataforma = ImageIO.read(new File(rutaImagen));
            imagenRecortadaPlataforma = imagenPlataforma.getSubimage(0, 0, 50, 45); 
            imagenesOriginales.add(imagenRecortadaPlataforma); 
            posicionesX.add(x); 
            posicionesY.add(y); 
        } catch (IOException e) {
            System.out.println("Error al cargar la imagen: " + e.getMessage());
        }
    }
    
    private void agregarImagenDeGoomba(String rutaImagen, int x, int y) {
        try {
            imagenEnemigo= ImageIO.read(new File(rutaImagen));
            imagenRecortadaEnemigo = imagenEnemigo.getSubimage(48, 145, 47, 47); 
            imagenesOriginales.add(imagenRecortadaEnemigo); 
            posicionesX.add(x); 
            posicionesY.add(y); 
        } catch (IOException e) {
            System.out.println("Error al cargar la imagen: " + e.getMessage());
        }
    }
    
    private void agregarImagenKoopaTroopa(String rutaImagen, int x, int y) {
        try {
            imagenEnemigo= ImageIO.read(new File(rutaImagen));
            imagenRecortadaEnemigo = imagenEnemigo.getSubimage(0, 145, 47, 60); 
            imagenesOriginales.add(imagenRecortadaEnemigo); 
            posicionesX.add(x); 
            posicionesY.add(y); 
        } catch (IOException e) {
            System.out.println("Error al cargar la imagen: " + e.getMessage());
        }
    }
    
    private void agregarImagenDeBloqueBloqueDePregunta(String rutaImagen, int x, int y) {
        try {
            imagenPlataforma = ImageIO.read(new File(rutaImagen));
            imagenRecortadaPlataforma = imagenPlataforma.getSubimage(47, 0, 50, 45); 
            imagenesOriginales.add(imagenRecortadaPlataforma); 
            posicionesX.add(x); 
            posicionesY.add(y); 
        } catch (IOException e) {
            System.out.println("Error al cargar la imagen: " + e.getMessage());
        }
    }
    
    private void agregarImagenDeBloqueBloqueSolido(String rutaImagen, int x, int y) {
        try {
            imagenPlataforma = ImageIO.read(new File(rutaImagen));
            imagenRecortadaPlataforma = imagenPlataforma.getSubimage(0, 49, 50, 45); 
            imagenesOriginales.add(imagenRecortadaPlataforma); 
            posicionesX.add(x); 
            posicionesY.add(y); 
        } catch (IOException e) {
            System.out.println("Error al cargar la imagen: " + e.getMessage());
        }
    }
    
    private void agregarTuberia(String rutaImagen, int x, int y) {
        try {
            imagenPlataforma = ImageIO.read(new File(rutaImagen));
            imagenRecortadaPlataforma = imagenPlataforma.getSubimage(96, 0, 96, 100); 
            imagenesOriginales.add(imagenRecortadaPlataforma); 
            posicionesX.add(x); 
            posicionesY.add(y); 
        } catch (IOException e) {
            System.out.println("Error al cargar la imagen: " + e.getMessage());
        }
    }
    
    public int getPosXPersonaje() {
    	return Xposicion;
    }
    
    public int getPosYPersonaje() {
    	return Yposicion;
    }
    
    public void setPosXPersonaje(int x) {
    	Xposicion = x;
    }
    
    public void setPosYPersonaje(int y) {
    	Yposicion = y;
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

	
}

