package Vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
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
import javax.swing.SwingUtilities;

import Fuente.ManagerFuente;
import Logica.TimerListener;

public class PantallaDeJuego extends JPanel implements TimerListener {
	private ControladorDeVistas controladorDeVistasAsociado;
    private JLabel fondoDelJuego;
    private int limiteMapIzquierdo;
    private int limiteMapDerecho;
    private Camara camaraAsociadaAlJugador;
    private Sonido reproductor;
    private JScrollPane  scrollPane;
    private JLabel puntaje;
    private JLabel vidas;
    private JLabel nivelActual;
    private JLabel monedasActuales;
    private JLayeredPane capasSobrePantalla;
    private JLabel timerLabel;
    private int tiempoRestante;
    private ManagerFuente managerFuente;
    
    public PantallaDeJuego(ControladorDeVistas controladorDeVistasRecibido) {
    	setLayout(new BorderLayout());
        controladorDeVistasAsociado = controladorDeVistasRecibido;
        setFocusable(true);
        reproductor = new Sonido();  
        managerFuente = new ManagerFuente();
        tiempoRestante = 350;
    }
       
    public void paintComponent(Graphics g) {    	
        super.paintComponent(g);     
   }
    
  /*  public Image cargarImagen(String ruta) { 
        try {
        	String rutaImagen = "./Recursos";
            return ImageIO.read(new File(rutaImagen + ruta));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }*/

    public void inicializarFondo() {
    	if(fondoDelJuego==null)    		
    		agregarImagenFondo();
    }
    
    public void eliminarFondo() {
        if (scrollPane != null) {
        	scrollPane.remove(fondoDelJuego);
        	fondoDelJuego = null;
            this.remove(scrollPane );  
            scrollPane  = null;        
            revalidate();            
            repaint();                       
        } 
    }
    
	public void agregarImagenFondo() {		
		limiteMapIzquierdo = 0;
	    limiteMapDerecho = 11312;
	    crearYEstablecerFondoDelJuego();
	    crearYEstablecerCapasSobrePantalla();
		/*fondoDelJuego = new JLabel(new ImageIcon(imagen_escalada)); TODO ver si hace falta tenerlo aca otra vez
		fondoDelJuego.setLayout(null);*/
	    crearYEstablecerScrollPane();
		agregarPanelesACapasSobrePantalla();
		camaraAsociadaAlJugador = new Camara(scrollPane, fondoDelJuego);			    
    }
	
	private void crearYEstablecerFondoDelJuego() {
		String rutaFondo = controladorDeVistasAsociado.getJuego().getFabricaSprite().getFondoDeJuego().getRutaDeSprite();  //TODO hacer que se pase la ruta del constructor
	    ImageIcon icono_imagen = new ImageIcon(getClass().getClassLoader().getResource("./"+ rutaFondo));
	    Image imagen_escalada = icono_imagen.getImage().getScaledInstance(1500 * 8, 700, Image.SCALE_SMOOTH);
	    fondoDelJuego = new JLabel(new ImageIcon(imagen_escalada));
	    fondoDelJuego.setLayout(null);
	    fondoDelJuego.setBounds(0, 0, 1500 * 8, 700);   //TODO por que esto es asi?
	}
	
	private void crearYEstablecerScrollPane() {
		scrollPane = new JScrollPane(fondoDelJuego);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
		scrollPane.setBounds(0, 0, 1200, 700); 
		capasSobrePantalla.add(scrollPane, Integer.valueOf(0)); //TODO por que hace falta el value of
	}
	
	private void crearYEstablecerCapasSobrePantalla() {
		 capasSobrePantalla = new JLayeredPane();
		 capasSobrePantalla.setLayout(null); 
		 capasSobrePantalla.setBounds(0, 0, 1200, 700); 
		 this.add(capasSobrePantalla);
	}
	
	private void agregarPanelesACapasSobrePantalla() {
		agregarPanelPuntaje();
        agregarPanelTimer();
        agregarPanelVidas();
        agregarPanelNivel(); 
        agregarPanelMonedas();
	}
	
    private void agregarPanelPuntaje() {
        JPanel panelPuntaje = new JPanel();
        panelPuntaje.setLayout(new FlowLayout(FlowLayout.LEFT));
        panelPuntaje.setOpaque(false);
        panelPuntaje.setBounds(0, 10, 1200, 50);

        puntaje = new JLabel("Puntos: 0");
        puntaje.setFont(managerFuente.getFont(22));
        puntaje.setForeground(Color.WHITE);
        panelPuntaje.add(puntaje);

        capasSobrePantalla.add(panelPuntaje, Integer.valueOf(1));
    }
    
    private void agregarPanelMonedas() {
        JPanel panelMoneda = new JPanel();
        panelMoneda.setLayout(new FlowLayout(FlowLayout.LEFT));
        panelMoneda.setOpaque(false);
        panelMoneda.setBounds(0, 45, 1200, 50); 

        monedasActuales = new JLabel("Monedas: ");
        monedasActuales.setFont(managerFuente.getFont(22));
        monedasActuales.setForeground(Color.WHITE);
        panelMoneda.add(monedasActuales);


        capasSobrePantalla.add(panelMoneda, Integer.valueOf(1)); 
    }
    
    private void agregarPanelNivel() {
        JPanel panelNivel = new JPanel();
        panelNivel.setLayout(new FlowLayout(FlowLayout.CENTER));
        panelNivel.setOpaque(false);
        panelNivel.setBounds(0, 45, 1200, 50); 

        nivelActual = new JLabel("Nivel actual: ");
        nivelActual.setFont(managerFuente.getFont(22));
        nivelActual.setForeground(Color.WHITE);
        panelNivel.add(nivelActual);


        capasSobrePantalla.add(panelNivel, Integer.valueOf(4)); 
    }

    private void agregarPanelTimer() {
       	timerLabel = new JLabel();
        timerLabel.setText("Timer: "+ tiempoRestante);
        timerLabel.setFont(managerFuente.getFont(22));
        timerLabel.setForeground(Color.WHITE);
        timerLabel.setBounds(50, 30, 100, 40);
        timerLabel.setVisible(true);
        
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new FlowLayout(FlowLayout.CENTER)); // lo pongo en el medio
        panelCentral.setOpaque(false); // hago transparente el panel
        panelCentral.setBounds(0, 10, 1200, 50); 
        panelCentral.add(timerLabel);
        
        capasSobrePantalla.add(panelCentral, Integer.valueOf(2));
    }

    private void agregarPanelVidas() {
        JPanel panelVidas = new JPanel();
        panelVidas.setLayout(new FlowLayout(FlowLayout.RIGHT));
        panelVidas.setOpaque(false);
        panelVidas.setBounds(-50, 10, 1200, 50);
        
        vidas = new JLabel("Vidas: ");
        vidas.setFont(managerFuente.getFont(22));
        vidas.setForeground(Color.WHITE);
        panelVidas.add(vidas);

        capasSobrePantalla.add(panelVidas, Integer.valueOf(3));
    }
	
	public void actualizarScrollBar(int posicionActualDeMarioEnX) {
        camaraAsociadaAlJugador.actualizarScrollBar(posicionActualDeMarioEnX);
    }
	
	public JLabel getFondo() {
		return fondoDelJuego;
	}
	
    public int getLimiteMapaDerecho() {
    	return limiteMapDerecho;
    }

    public int getLimiteMapaIzquierdo() {
    	return limiteMapIzquierdo;
    }
    
    public Camara getCamara() {
    	return camaraAsociadaAlJugador;
    }
    
    public Sonido getReproductorSonido() {
    	return reproductor;
    }
    public void onTimeChange(int segundosRestantes) {
        SwingUtilities.invokeLater(() -> {
            tiempoRestante = segundosRestantes;
            if (timerLabel != null) {
                timerLabel.setText(String.format("%d s", segundosRestantes));
            }
            repaint();
        });
    }
    
    public ControladorDeVistas getControladorDeVistas() {
    	return controladorDeVistasAsociado;
    }
    
    public void actualizarPuntaje(int nuevosPuntos) {
        puntaje.setText("Puntos: " + nuevosPuntos);
    }
    
    public void actualizarVida(int nuevaVida) {
    	vidas.setText("Vidas: " + nuevaVida);
    }
    
    public void actualizarMonedas(int moneda) {
    	monedasActuales.setText("Monedas: " + moneda);
    }
    
    public void actualizarNivel(int nivel) {
    	nivel++;
    	nivelActual.setText("Nivel actual: " + nivel);
    }
    
    public int getTiempoRestante() {
        return tiempoRestante;
    }
}