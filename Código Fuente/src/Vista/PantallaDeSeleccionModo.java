package Vista;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
    
    private void  agregarBotonModo1() {
    	BotonModo1 = new JButton();
		decorarBotonModo1();
		registrarOyenteDelModo1();
		add(BotonModo1);
	}

	private void agregarBotonModo2() {
		BotonModo2 = new JButton();
		decorarBotonModo2();
		registrarOyenteDelModo2();
		add(BotonModo2);
	}
	
	private void decorarBotonModo1() {
		hacerBotonInvisible(BotonModo1);										
		BotonModo1.setBounds(300, 470, 500, 50);
		BotonModo1.setToolTipText("Juega a nuestra version del clasico Super Mario ;)");
	}
	
	private void decorarBotonModo2() {
		hacerBotonInvisible(BotonModo2);
		BotonModo2.setBounds(200, 565, 730, 50);
		BotonModo2.setToolTipText("Ayuda a Luigi a escapar del mundo de Castlevania con vida!");
	}
	
	private void registrarOyenteDelModo2() {
		BotonModo2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorDeVistasAsociado.iniciarModoDeJuegoSeleccionado(("modo 2"));
			}
		});
	}
	
	private void registrarOyenteDelModo1() {
		BotonModo1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorDeVistasAsociado.iniciarModoDeJuegoSeleccionado(("modo 1"));
			}
		});
	}
    
    
    public void agregarImagenDeModo() {
    	imagenDeModo = new JLabel();
		ImageIcon IconoDeImagenDeFondo = new ImageIcon(this.getClass().getResource("/ImagenesModoOriginal/SeleccionDeModo.png"));
		Image imagenEscalada = IconoDeImagenDeFondo.getImage().getScaledInstance(1200, 700, Image.SCALE_SMOOTH);
		Icon IconoDeimagenEscalado = new ImageIcon(imagenEscalada);
		imagenDeModo.setIcon(IconoDeimagenEscalado);
		imagenDeModo.setBounds(0,0,1200, 700);
		add(imagenDeModo);
    }
    
    protected void hacerBotonInvisible(JButton boton) {
		boton.setOpaque(false);
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
	}
}