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
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;


public class PantallaDeSeleccionModo extends JPanel {
    private ControladorDeVistas controladorDeVistasAsociado;
    private JButton BotonModo1;
    private JButton BotonModo2;
    private JLabel imagenDeModo;

    public PantallaDeSeleccionModo(ControladorDeVistas controladorDeVistasRecibido) {
        controladorDeVistasAsociado = controladorDeVistasRecibido;
        setLayout(null);
        agregarImagenDeModo(); 
        agregarBotonModo1();
        agregarBotonModo2();
    }
    
    private void  agregarBotonModo2() {
    	BotonModo2 = new JButton();
		decorarBotonRanking();
		registrarOyenteDelBotonRanking();
		add(BotonModo2);
	}

	private void agregarBotonModo1() {
		BotonModo1 = new JButton();
		decorarBotonIniciar();
		registrarOyenteDelBotonIniciar();
		add(BotonModo1);
	}
	
	private void decorarBotonIniciar() {
		hacerBotonInvisible(BotonModo1);										
		BotonModo1.setBounds(350, 415, 500, 50);
		
	}
	
	private void decorarBotonRanking() {
		hacerBotonInvisible(BotonModo2);
		BotonModo2.setBounds(250, 507, 730, 50);
	}
	
	private void registrarOyenteDelBotonRanking() {
		BotonModo2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorDeVistasAsociado.iniciarJuegoModo("modo 1");
			}
		});
	}
	
	private void registrarOyenteDelBotonIniciar() {
		BotonModo1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorDeVistasAsociado.iniciarJuegoModo("modo 2");
			}
		});
	}
    
    
    public void agregarImagenDeModo() {
    	imagenDeModo = new JLabel();
		ImageIcon IconoDeImagenDeFondo = new ImageIcon(this.getClass().getResource("/Imagenes/SeleccionDeModo.png"));
		Image imagenEscalada = IconoDeImagenDeFondo.getImage().getScaledInstance(1200, 700, Image.SCALE_SMOOTH);
		Icon IconoDeimagenEscalado = new ImageIcon(imagenEscalada);
		imagenDeModo.setIcon(IconoDeimagenEscalado);
		imagenDeModo.setBounds(0,0,1200, 700);
		add(imagenDeModo);
    }
    

    private void iniciarJuegoConModo1() {
        iniciarJuego("modo 1");
    }

    private void iniciarJuegoConModo2() {

        iniciarJuego("modo 2");
    }

    private void iniciarJuego(String modo) {
    	controladorDeVistasAsociado.iniciarJuegoModo(modo);
    }
    
    protected void hacerBotonInvisible(JButton boton) {
		boton.setOpaque(false);
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
	}
}