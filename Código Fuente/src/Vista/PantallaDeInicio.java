package Vista;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;


public class PantallaDeInicio extends JPanel {	
	private ControladorDeVistas controladorDeVistasAsociado;
	private JLabel imagenDeFondo;
	private JButton botonIniciarJuego;
	private JButton botonIniciarRanking;
		
	public PantallaDeInicio(ControladorDeVistas controladorDeVistasRecibido) {		
		inicializarPantallaDeInicio(controladorDeVistasRecibido);
		agregarImagenDeMenuComoFondo();
		agregarBotonDeIniciar();
		agregarBotonDeRanking();
	}
	
	private void inicializarPantallaDeInicio(ControladorDeVistas controladorDeVistasRecibido) {
		controladorDeVistasAsociado = controladorDeVistasRecibido;
		setSize(ConstantesDeVistas.PantallaDeJuegoAncho, ConstantesDeVistas.PantallaDeJuegoLargo);
		setLayout(null);
	}
	private void agregarBotonDeRanking() {
		botonIniciarRanking = new JButton(); 
		decorarBotonRanking();
		registrarOyenteDelBotonRanking();
		add(botonIniciarRanking);
	}

	private void agregarBotonDeIniciar() {
		botonIniciarJuego = new JButton();
		decorarBotonIniciar();
		registrarOyenteDelBotonIniciar();
		add(botonIniciarJuego);
	}
	
	private void decorarBotonIniciar() {
		hacerBotonInvisible(botonIniciarJuego);										
		botonIniciarJuego.setBounds(350, 415, 500, 50);
		
	}
	
	private void decorarBotonRanking() {
		hacerBotonInvisible(botonIniciarRanking);
		botonIniciarRanking.setBounds(250, 507, 730, 50);
	}
	
	private void registrarOyenteDelBotonRanking() {
		botonIniciarRanking.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorDeVistasAsociado.seAccionoElBotonDelRanking();
			}
		});
	}
	
	private void registrarOyenteDelBotonIniciar() {
		botonIniciarJuego.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorDeVistasAsociado.seAccionoElBotonDeIniciarJuego();
			}
		});
	}
	
	private void agregarImagenDeMenuComoFondo() {
		imagenDeFondo = new JLabel();
		ImageIcon IconoDeImagenDeFondo = new ImageIcon(this.getClass().getResource("/ImagenesModoOriginal/MenuDelJuego.png"));
		Image imagenEscalada = IconoDeImagenDeFondo.getImage().getScaledInstance(ConstantesDeVistas.PantallaDeJuegoAncho, ConstantesDeVistas.PantallaDeJuegoLargo, Image.SCALE_SMOOTH);
		Icon IconoDeimagenEscalado = new ImageIcon(imagenEscalada);
		imagenDeFondo.setIcon(IconoDeimagenEscalado);
		imagenDeFondo.setBounds(0,0,1200, 700);
		add(imagenDeFondo);
	}
	
	private void hacerBotonInvisible(JButton boton) {
		boton.setOpaque(false);
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
	}
	
}

