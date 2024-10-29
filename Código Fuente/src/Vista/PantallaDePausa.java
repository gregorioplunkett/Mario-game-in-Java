package Vista;

import java.awt.Image;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class PantallaDePausa extends JLabel {

	private JLabel imagenPausa;
	private int posicionX, posicionY, ancho, largo;
	private ControladorDeVistas miControladorDeVistas;
	private PantallaDeJuego miPantallaDeJuego;
	
	
	public PantallaDePausa(PantallaDeJuego pantalla) {
		miPantallaDeJuego = pantalla;
		cargarPantallaDePausa();
	}
	
	
	private void cargarPantallaDePausa() {
		imagenPausa = new JLabel();
		ImageIcon iconoDeImagenDePausa = new ImageIcon(this.getClass().getResource("/Imagenes/Pausa.png"));
		Image imagenEscalada = iconoDeImagenDePausa.getImage().getScaledInstance(1200, 700, Image.SCALE_SMOOTH);
		Icon iconoDeimagenEscalado = new ImageIcon(imagenEscalada);
		imagenPausa.setIcon(iconoDeimagenEscalado);
		imagenPausa.setBounds(0,0,1200, 700);
		miPantallaDeJuego.add(imagenPausa);
		imagenPausa.setVisible(false);
	}
	
	public void hacerVisible() {
		this.setVisible(true);
	}
	
	public void hacerinvisible() {
		this.setVisible(false);
	}
}

