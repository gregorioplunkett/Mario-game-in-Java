package Vista;
import Logica.Juego;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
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
	private Image FondoDelInicio;
	private JButton IniciarJuego;
	private JButton Ranking;
	public PantallaDeInicio(ControladorDeVistas controladorDeVistasRecibido) {
		ControladorDeVistasAsociado = controladorDeVistasRecibido;
		setLayout(null);
		//agregar_imagen_Fondo();
		IniciarJuego = new JButton("Iniciar Juego");
		Ranking = new JButton ("Ranking");
	}
	
}
