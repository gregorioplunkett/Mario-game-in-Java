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

public class PantallaGameOver extends JPanel{
	private ControladorDeVistas controladorDeVistasAsociado;
	private Image fondoDePantalla;
	public PantallaGameOver(ControladorDeVistas controladorDeVistasRecibido) {
		this.controladorDeVistasAsociado = controladorDeVistasRecibido;
		setLayout(null);
		//agregarImagenFondo();		
	}
}
