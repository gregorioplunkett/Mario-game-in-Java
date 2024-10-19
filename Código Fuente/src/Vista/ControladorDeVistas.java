package Vista;
import Logica.Juego;

import java.awt.CardLayout;
import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JScrollPane;

import Logica.Juego;

public class ControladorDeVistas implements ControladorEntreJuegoVista, ControladorVistas{
	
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
	
	public Juego getJuego() {
		return juegoAsociado;
	}

    public void mostrarPantallaDeJuego() {
    	ventanaPrincipal.setContentPane(pantallaJuegoAsociada);
    	refrescar();
    }
    
    public void mostrarPantallaDeInicio() {
    	ventanaPrincipal.setContentPane(pantallaInicioAsociada);
    	refrescar();
    }
    public void mostrarPantallaDeSeleccionDeModo() {
    	ventanaPrincipal.setContentPane(pantallaModoSeleccionAsociada);
    	refrescar();
    }
    public void mostrarPantallaGameOver() {
    	ventanaPrincipal.setContentPane(pantallaGameOverAsociada);
    	refrescar();
    }
    
    public void mostrarPantallaDeRanking() {
    	ventanaPrincipal.setContentPane(pantallaRankingAsociada);
    	refrescar();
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
    
    public void configurarPantallaGameOver() {
		boolean marioSeQuedoSinVidas = ChequearVidasDeMario();
		if(marioSeQuedoSinVidas) {
			configurarVentanaGameOver();
		}
	}
	 
    public PantallaDeJuego getPantallaDeJuego() {
    	return pantallaJuegoAsociada;
    }
    
    private void configurarVentanaJuego() {
        ventanaPrincipal = new JFrame();
        ventanaPrincipal.setSize(1200, 700);
        ventanaPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventanaPrincipal.setLocationRelativeTo(null);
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

    private void refrescar() {
		ventanaPrincipal.revalidate();
		ventanaPrincipal.repaint();
	}

    
    //Metodos de controladorentrejuegovista
	@Override
	public Observer registrarEntidad(EntidadGrafica entidadRecibida) {
		Observer observerEntidad = pantallaJuegoAsociada.incorporar_entidad(entidadRecibida);
		refrescar();																			//Ver el incorporar entidad como hacerlo/resolverlo
		return observerEntidad;
	}

	@Override
	public Observer registrarPowerUp(EntidadGrafica powerUpRecibido) {
		Observer observerPowerUp = pantallaJuegoAsociada.incorporar_entidad(powerUpRecibido);
		refrescar();																			//Ver el incorporar entidad como hacerlo/resolverlo
		return observerPowerUp;
	}

	@Override
	public Observer registrarBloque(EntidadGrafica bloqueRecibido) {
		Observer observerBloque = pantallaJuegoAsociada.incorporar_entidad(bloqueRecibido);
		refrescar();																			//Ver el incorporar entidad como hacerlo/resolverlo
		return observerBloque;
	}

	//Metodos de la interfaz controladorVistas
	@Override
	public void accionarPantallaDeJuego() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void accionarPantallaDeRanking() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void accionarPantallaDeModoJuego() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void accionarCambiarModoJuego(int modo) {
		// TODO Auto-generated method stub
		
	}
}

