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
    private ControladorDeVistas controladorDeVistasAsociado;
    private JButton modo1;
    private JButton modo2;

    public PantallaDeSeleccionModo(ControladorDeVistas controladorDeVistasRecibido) {
        controladorDeVistasAsociado = controladorDeVistasRecibido;
        setLayout(null);
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        modo1 = new JButton("Modo 1");
        modo1.setBounds(350, 300, 500, 50);
        modo1.addActionListener(e -> iniciarJuegoConModo1());
        add(modo1);

        modo2 = new JButton("Modo 2");
        modo2.setBounds(350, 400, 500, 50);
        modo2.addActionListener(e -> iniciarJuegoConModo2());
        add(modo2);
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
}