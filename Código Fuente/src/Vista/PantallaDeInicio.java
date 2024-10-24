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


public class PantallaDeInicio extends JPanel {
	
	private ControladorDeVistas ControladorDeVistasAsociado;
	private JLabel ImagenDeFondo;
	private JButton BotonIniciarJuego;
	private JButton BotonIniciarRanking;
	
	
	
	public PantallaDeInicio(ControladorDeVistas controladorDeVistasRecibido) {
		
		ControladorDeVistasAsociado = controladorDeVistasRecibido;
		setSize(1200, 700);
		setLayout(null);
		agregarImagenDeMenuComoFondo();
		agregarBotonDeIniciar();
		agregarBotonDeRanking();
	}
	
	private void agregarBotonDeRanking() {
		BotonIniciarRanking = new JButton();
		decorarBotonRanking();
		registrarOyenteDelBotonRanking();
		add(BotonIniciarRanking);
	}

	private void agregarBotonDeIniciar() {
		BotonIniciarJuego = new JButton();
		decorarBotonIniciar();
		registrarOyenteDelBotonIniciar();
		add(BotonIniciarJuego);
	}

	
	private void decorarBotonIniciar() {
		hacerBotonInvisible(BotonIniciarJuego);										
		BotonIniciarJuego.setBounds(350, 415, 500, 50);
		
	}
	
	private void decorarBotonRanking() {
		hacerBotonInvisible(BotonIniciarRanking);
		BotonIniciarRanking.setBounds(250, 507, 730, 50);
	}
	
	private void registrarOyenteDelBotonRanking() {
		BotonIniciarRanking.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ControladorDeVistasAsociado.SeAccionoElBotonDelRanking();
			}
		});
	}
	
	private void registrarOyenteDelBotonIniciar() {
		BotonIniciarJuego.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ControladorDeVistasAsociado.SeAccionoElBotonDeIniciarJuego();
			}
		});
	}
	
	private void agregarImagenDeMenuComoFondo() {
		ImagenDeFondo = new JLabel();
		ImageIcon IconoDeImagenDeFondo = new ImageIcon(this.getClass().getResource("/Imagenes/MenuDelJuego.png"));
		Image imagenEscalada = IconoDeImagenDeFondo.getImage().getScaledInstance(1200, 700, Image.SCALE_SMOOTH);
		Icon IconoDeimagenEscalado = new ImageIcon(imagenEscalada);
		ImagenDeFondo.setIcon(IconoDeimagenEscalado);
		ImagenDeFondo.setBounds(0,0,1200, 700);
		add(ImagenDeFondo);
	}
	
	protected void hacerBotonInvisible(JButton boton) {
		boton.setOpaque(false);
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
	}
	
}

