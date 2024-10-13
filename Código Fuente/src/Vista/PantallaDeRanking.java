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

public class PantallaDeRanking extends JPanel {
	private ControladorDeVistas ControladorDeVistasAsociado;
	private Image FondoDePantalla;
	private JButton Regresar;
	public PantallaDeRanking (ControladorDeVistas controladorDeVistasRecibido) {
		ControladorDeVistasAsociado = controladorDeVistasRecibido;
		setLayout(null);
		//agregar_imagen_Fondo();
		Regresar = new JButton("Regresar");
	}
    
}
