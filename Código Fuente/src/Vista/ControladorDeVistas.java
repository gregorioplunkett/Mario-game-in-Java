package Vista;
import Logica.Juego;

import java.awt.CardLayout;
import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JScrollPane;

import Logica.Juego;

public class ControladorDeVistas{
	
	private PantallaDeRanking pantallaRankingAsociada;
	private PantallaDeInicio pantallaInicioAsociada;
	private PantallaDeSeleccionModo pantallaModoSeleccionAsociada;
	private PantallaGameOver pantallaGameOverAsociada;
	private PantallaDeJuego pantallaJuegoAsociada;
	private Sonido sonidoAsociado;
	private Juego juegoAsociado;
	private JFrame ventanaPrincipal;
	
	public ControladorDeVistas(Juego miJuego) {
		juegoAsociado = miJuego;
		
		pantallaRankingAsociada = new PantallaDeRanking(this);
		pantallaInicioAsociada = new PantallaDeInicio(this);
		pantallaModoSeleccionAsociada = new PantallaDeSeleccionModo(this);
		pantallaGameOverAsociada = new PantallaGameOver(this);
		pantallaJuegoAsociada = new PantallaDeJuego(this);
		sonidoAsociado = new Sonido();
		configurarVentanaJuego();
		pantallaJuegoAsociada.requestFocus();
		 
	}
	
	public void SeAccionoElBotonDeIniciarJuego() {
        ventanaPrincipal.getContentPane().removeAll(); 
        ventanaPrincipal.add(pantallaJuegoAsociada); 
        ventanaPrincipal.revalidate(); 
        ventanaPrincipal.repaint(); 
        pantallaJuegoAsociada.requestFocusInWindow();
    }

    public void SeAccionoElBotonDelRanking() {
        ventanaPrincipal.getContentPane().removeAll(); 
        ventanaPrincipal.add(pantallaRankingAsociada); 
        ventanaPrincipal.revalidate(); 
        ventanaPrincipal.repaint(); 
        pantallaJuegoAsociada.requestFocusInWindow();
    }
    
    public void  configurarPantallaGameOver() {
		boolean marioSeQuedoSinVidas = ChequearVidasDeMario();
		if(marioSeQuedoSinVidas) {
			configurarVentanaGameOver();
		}
	}
	
    
    private void configurarVentanaJuego() {
        ventanaPrincipal = new JFrame();
        ventanaPrincipal.setSize(1200, 700);
        ventanaPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventanaPrincipal.setLocationRelativeTo(null);

        // Muestra primero la pantalla de inicio
        ventanaPrincipal.add(pantallaInicioAsociada);
        ventanaPrincipal.setVisible(true);
        ventanaPrincipal.setResizable(false);
    }
    
    private void configurarVentanaGameOver() {
        ventanaPrincipal = new JFrame();
        ventanaPrincipal.setSize(1200, 700);
        ventanaPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventanaPrincipal.setLocationRelativeTo(null);
        ventanaPrincipal.add(pantallaGameOverAsociada);
        ventanaPrincipal.setVisible(true);
        ventanaPrincipal.setResizable(false);
        juegoAsociado.TerminarJuego();
    }
	
	private Boolean ChequearVidasDeMario() {
		boolean meQuedeSinVidas = ((juegoAsociado.getMapaDelJuego()).getPersonajeJugable().getVidasDelPersonajeJugable() == 0);
		return meQuedeSinVidas;
	}
	
	public Juego getJuego() {
		return juegoAsociado;
	}
	
	public PantallaDeJuego getPantallaDeJuego() {
		return pantallaJuegoAsociada;
	}
}

