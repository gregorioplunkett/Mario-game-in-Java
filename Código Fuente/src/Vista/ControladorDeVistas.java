package Vista;
import Logica.Juego;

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
		pantallaRankingAsociada = new PantallaDeRanking();
		pantallaInicioAsociada = new PantallaDeInicio();
		pantallaModoSeleccionAsociada = new PantallaDeSeleccionModo();
		pantallaGameOverAsociada = new PantallaGameOver();
		pantallaJuegoAsociada = new PantallaDeJuego(this);
		sonidoAsociado = new Sonido();
		juegoAsociado = miJuego;
		configurarVentanaJuego();
		
	}
	
	public void configurarVentanaJuego() {
		ventanaPrincipal = new JFrame();
    	ventanaPrincipal.setSize(1500, 700);
        ventanaPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventanaPrincipal.setLocationRelativeTo(null);
        ventanaPrincipal.setVisible(true);
        ventanaPrincipal.add(pantallaJuegoAsociada); 
        ventanaPrincipal.setVisible(true); 
        configurarScrollBar();
        
	}
	public void configurarScrollBar() {
        JScrollPane scrollPane = new JScrollPane(pantallaJuegoAsociada);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER); 
        ventanaPrincipal.add(scrollPane);
        pantallaJuegoAsociada.setPreferredSize(new Dimension(12000, 9000));
        ventanaPrincipal.setVisible(true); 
	}
}
