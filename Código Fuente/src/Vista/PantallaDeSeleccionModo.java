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


public class PantallaDeSeleccionModo extends JPanel {
	private ControladorDeVistas ControladorDeVistasAsociado;
	private Image FondoDePantalla;
	private JButton Modo1;
	private JButton Modo2;
	public PantallaDeSeleccionModo(ControladorDeVistas controladorDeVistasRecibido) {
		ControladorDeVistasAsociado = controladorDeVistasRecibido;
		setLayout(null);
		//agregar_imagen_Fondo();
		Modo1 = new JButton("Modo Normal");
		Modo2 = new JButton("Modo Alternativo");
	}
}