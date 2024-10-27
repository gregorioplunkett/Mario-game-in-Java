package Vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyAdapter;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import Entidades.PersonajeJugable;

public class PantallaDeJuego extends JPanel {
    private ControladorDeVistas ControladorDeVistasAsociado;
    private JLabel FondoDelJuego;
    private int LimiteMapIzquierdo;
    private int LimiteMapDerecho;
    private Camara camaraAsociadaAlJugador;
    private Sonido reproductor;
    private PantallaDePausa miPantallaDePausa;
    private JScrollPane  scrollPane;
    
    private JLabel puntaje;
  
    public PantallaDeJuego(ControladorDeVistas controladorDeVistasRecibido) {
    	setLayout(new BorderLayout());
        ControladorDeVistasAsociado = controladorDeVistasRecibido;
        agregar_imagen_fondo();
        // agregarPausa();
        setFocusable(true);
        ReproducirMusicaDelJuego();
        //iniciarEntidadesYenemigos();            
    }
       
    public void paintComponent(Graphics g) {    	
        super.paintComponent(g);     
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
	    ImageIcon icono_imagen = new ImageIcon(getClass().getClassLoader().getResource("./"+"/Imagenes/FondoDelJuego2.png"));
	    //ImageIcon icono_imagen = new ImageIcon(this.getClass().getResource("/Imagenes/FondoDelJuego2.png"));
	    Image imagen_escalada = icono_imagen.getImage().getScaledInstance(1500 * 8, 700, Image.SCALE_SMOOTH);
	   
	    FondoDelJuego = new JLabel(new ImageIcon(imagen_escalada));
	    FondoDelJuego.setLayout(null);
	    FondoDelJuego.setBounds(0, 0, 1500 * 8, 700); 
	    
	    puntaje = new JLabel("Puntos: ");
	    puntaje.setFont(new Font("Arial", Font.BOLD, 24));
	    puntaje.setForeground(Color.WHITE);
	    puntaje.setBounds(10, 10, 200, 30);
	    FondoDelJuego.add(puntaje);

	    scrollPane = new JScrollPane(FondoDelJuego);
	    scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
	    scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
	    scrollPane.setBounds(0, 0, 1200, 700);
	    this.add(scrollPane, BorderLayout.CENTER);
	    camaraAsociadaAlJugador = new Camara(scrollPane, FondoDelJuego);
	    
    }
	    		
	public void actualizarScrollBar(int posicionActualDeMarioEnX) {
        camaraAsociadaAlJugador.actualizarScrollBar(posicionActualDeMarioEnX);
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
    
}