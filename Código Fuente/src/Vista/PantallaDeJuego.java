package Vista;

import java.awt.Graphics;
import java.awt.Image;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import Fabricas.Sprite;
import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class PantallaDeJuego extends JPanel{
    private ControladorDeVistas ControladorDeVistasAsociado;
    private JLabel FondoDelJuego;
    
    public PantallaDeJuego(ControladorDeVistas controladorDeVistasRecibido) {
    	ControladorDeVistasAsociado = controladorDeVistasRecibido;
    	setLayout(null);
    	agregar_imagen_fondo();
    	
    	
    	addKeyListener(new KeyListener() {

            @Override
            public void keyTyped(KeyEvent e) {
                System.out.println("Tecla tipeada: " + e.getKeyChar());
            }

            @Override
            public void keyPressed(KeyEvent e) {
                System.out.println("Tecla presionada: " + KeyEvent.getKeyText(e.getKeyCode()));
            }

            @Override
            public void keyReleased(KeyEvent e) {
                System.out.println("Tecla liberada: " + KeyEvent.getKeyText(e.getKeyCode()));
            }
        });
    	
    }
    
    public void paintComponent(Graphics g) {
    	super.paintComponent(g);
    }
    
   
    
    protected void agregar_imagen_fondo() {
		FondoDelJuego = new JLabel();
		ImageIcon icono_imagen = new ImageIcon(this.getClass().getResource("/Imagenes/FondoDelJuego.png"));
		Image imagen_escalada = icono_imagen.getImage().getScaledInstance(1500 * 8, 700, Image.SCALE_SMOOTH);
		Icon icono_imagen_escalado = new ImageIcon(imagen_escalada);
		FondoDelJuego.setIcon(icono_imagen_escalado);
		FondoDelJuego.setBounds(0,0, 1500 * 8 , 700);
		add(FondoDelJuego);
		revalidate();
        repaint();
	}
}
