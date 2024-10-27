package Vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class PantallaDeJuego extends JPanel {
    private ControladorDeVistas ControladorDeVistasAsociado;
    private JLabel FondoDelJuego;
    private int LimiteMapIzquierdo;
    private int LimiteMapDerecho;
    private Camara camaraAsociadaAlJugador;
    private Sonido reproductor;
    private PantallaDePausa miPantallaDePausa;
    private JScrollPane  scrollPane;
    private JLabel mensajeCentral;   
    private JLabel puntaje;
    private JLabel vidas;
    private JLayeredPane capasSobrePantalla;
  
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
		
	    capasSobrePantalla = new JLayeredPane();
	    capasSobrePantalla.setLayout(null); 
	    capasSobrePantalla.setBounds(0, 0, 1200, 700); 

		FondoDelJuego = new JLabel(new ImageIcon(imagen_escalada));
		FondoDelJuego.setLayout(null);
		scrollPane = new JScrollPane(FondoDelJuego);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
		scrollPane.setBounds(0, 0, 1200, 700); 
		capasSobrePantalla.add(scrollPane, Integer.valueOf(0)); // pongo en la capa 0 el scrollpane con el fondo
	       
        // Agregar paneles al JLayeredPane
    	agregarPanelPuntaje();
        agregarPanelTimer();
        agregarPanelVidas();
	
		this.add(capasSobrePantalla);
		camaraAsociadaAlJugador = new Camara(scrollPane, FondoDelJuego);			    
    }
	    		
	
	
    private void agregarPanelPuntaje() {
        JPanel panelPuntaje = new JPanel();
        panelPuntaje.setLayout(new FlowLayout(FlowLayout.LEFT));
        panelPuntaje.setOpaque(false);
        panelPuntaje.setBounds(0, 10, 1200, 50);

        puntaje = new JLabel("Puntos: 0");
        puntaje.setFont(new Font("Arial", Font.BOLD, 24));
        puntaje.setForeground(Color.WHITE);
        panelPuntaje.add(puntaje);

        capasSobrePantalla.add(panelPuntaje, Integer.valueOf(1));
    }

    private void agregarPanelTimer() {
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new FlowLayout(FlowLayout.CENTER));
        panelCentral.setOpaque(false);
        panelCentral.setBounds(0, 10, 1200, 50);

        mensajeCentral = new JLabel("Timer");
        mensajeCentral.setFont(new Font("Arial", Font.BOLD, 28));
        mensajeCentral.setForeground(Color.WHITE);
        panelCentral.add(mensajeCentral);

        capasSobrePantalla.add(panelCentral, Integer.valueOf(2));
    }

    private void agregarPanelVidas() {
        JPanel panelVidas = new JPanel();
        panelVidas.setLayout(new FlowLayout(FlowLayout.RIGHT));
        panelVidas.setOpaque(false);
        panelVidas.setBounds(-50, 10, 1200, 50);

        vidas = new JLabel("Vidas: ");
        vidas.setFont(new Font("Arial", Font.BOLD, 24));
        vidas.setForeground(Color.WHITE);
        panelVidas.add(vidas);

        capasSobrePantalla.add(panelVidas, Integer.valueOf(3));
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