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

import Datos.Ranking.JugadorRanking;

public class PantallaGameOver extends JPanel{
	private ControladorDeVistas controladorDeVistasAsociado;
	private JLabel imagenDeGameOver;
	private JButton botonVolverAlMenu;
	public PantallaGameOver(ControladorDeVistas controladorDeVistasRecibido) {
		this.controladorDeVistasAsociado = controladorDeVistasRecibido;
		this.setLayout(null);
		cargarPantallaDeGameOver();
		
		
	}
	
	private void cargarPantallaDeGameOver() {  
		imagenDeGameOver = new JLabel();
		ImageIcon iconoDeImagenDePausa = new ImageIcon(this.getClass().getResource("/Imagenes/PantallaDeGameOver.png"));
		Image imagenEscalada = iconoDeImagenDePausa.getImage().getScaledInstance(1200, 670, Image.SCALE_SMOOTH);
		Icon iconoDeimagenEscalado = new ImageIcon(imagenEscalada);
		imagenDeGameOver.setIcon(iconoDeimagenEscalado);
		imagenDeGameOver.setBounds(0,0,1200, 670);
		
		this.add(imagenDeGameOver);
		establecerBotonVolverAlMenu();
	}
	
	private void establecerBotonVolverAlMenu() {
		botonVolverAlMenu = new JButton();
		decorarBotonVolverAlMenu();
		registrarOyenteDelBotonVolverAlMenu();
		add(botonVolverAlMenu);
		
	}
	
	private void decorarBotonVolverAlMenu() {
		hacerBotonInvisible(botonVolverAlMenu);										
		botonVolverAlMenu.setBounds(110, 570, 1000, 50);
		
	}
	
	private void hacerBotonInvisible(JButton boton) {
		boton.setOpaque(false);
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
	}
	
	private void registrarOyenteDelBotonVolverAlMenu() {
		botonVolverAlMenu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorDeVistasAsociado.seAccionoElBotonDeIniciarJuego();
			}
		});
	}
	
	
	public void hacerVisible() {
		this.setVisible(true);
	}
	
	public void hacerinvisible() {
		this.setVisible(false);
	}
	
	
	private void reiniciarJuego() {
		controladorDeVistasAsociado.setPantallaDeJuego();
		controladorDeVistasAsociado.mostrarPantallaDeInicio();
	}
}
