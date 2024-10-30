package Vista;

import Logica.Mapa;
import java.awt.Color;
import javax.swing.JFrame;
import Datos.Ranking;


public class ControladorDeVistas implements ControladorEntreJuegoVista{
	
	private PantallaDeRanking pantallaRankingAsociada;
	private PantallaDeInicio pantallaInicioAsociada;
	private PantallaDeSeleccionModo pantallaModoSeleccionAsociada;
	private PantallaGameOver pantallaGameOverAsociada;
	private PantallaDeJuego pantallaJuegoAsociada;
	private Sonido sonidoAsociado;
	private JFrame ventanaPrincipal;
	private Mapa mapaJuego;
	private Ranking miRanking;
	private PantallaDePausa miPantallaDePausa;
	
	public ControladorDeVistas() {
		miRanking = new Ranking("src/Datos/archivoRanking.txt");
		pantallaRankingAsociada = new PantallaDeRanking(this, miRanking);
		pantallaInicioAsociada = new PantallaDeInicio(this);
		pantallaModoSeleccionAsociada = new PantallaDeSeleccionModo(this);
		pantallaGameOverAsociada = new PantallaGameOver(this);
		pantallaJuegoAsociada = new PantallaDeJuego(this);
		miPantallaDePausa = new PantallaDePausa(pantallaJuegoAsociada);
		pantallaJuegoAsociada.setLayout(null);
		sonidoAsociado = new Sonido();
		
		configurarVentanaJuego();
		pantallaJuegoAsociada.requestFocus();
	}
		
	public void setMapa(Mapa mapa) {
		mapaJuego = mapa;
	}
	
	public Mapa getMapa() {
		return mapaJuego;
	}
	
	public Ranking getRanking() {
		return miRanking;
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
	
    public void seAccionoElEscapeParaPausa() {
    	miPantallaDePausa.hacerVisible();
    }
    
    public void seAccionoElEscapeContinuarJuego() {
    	miPantallaDePausa.hacerinvisible();
    }
    
    public void iniciarJuegoModo(String modo) {
        System.out.println("Modo seleccionado: " + modo);      //FALTARIA VER COMO USAR LAS FABRICAS DE SPRITES EN CADA MODO

        ventanaPrincipal.getContentPane().removeAll(); 
        ventanaPrincipal.add(pantallaJuegoAsociada);
        ventanaPrincipal.revalidate(); 
        ventanaPrincipal.repaint(); 
        pantallaJuegoAsociada.requestFocusInWindow(); 
    }
    
	public void seAccionoElBotonDeIniciarJuego() {
        ventanaPrincipal.getContentPane().removeAll(); 
        ventanaPrincipal.add(pantallaModoSeleccionAsociada);
        ventanaPrincipal.revalidate();  
        ventanaPrincipal.repaint(); 
        pantallaJuegoAsociada.requestFocusInWindow();
    }

    public void seAccionoElBotonDelRanking() {
        ventanaPrincipal.getContentPane().removeAll(); 
        ventanaPrincipal.add(pantallaRankingAsociada); 
        ventanaPrincipal.revalidate(); 
        ventanaPrincipal.repaint(); 
        pantallaJuegoAsociada.requestFocusInWindow();
    }
    
    public void configurarPantallaGameOver() {
		//boolean marioSeQuedoSinVidas = ChequearVidasDeMario();
		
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
    }


    private void refrescar() {
		ventanaPrincipal.revalidate();
		ventanaPrincipal.repaint();
	}
    
	public void registrarObserverGrafico(ObserverGrafico observer) {
		//cambiar para ver la imagen, cambie para que sea vean las hitbox
		//observer.setOpaque(true);
		//observer.setBackground(Color.GREEN);
		pantallaJuegoAsociada.getFondo().add(observer);
		pantallaJuegoAsociada.repaint();
		pantallaJuegoAsociada.revalidate();
		
	}
	
	public void eliminarObserverGrafico(ObserverGrafico observer) {
		if(observer != null) {
		pantallaJuegoAsociada.getFondo().remove(observer);
		pantallaJuegoAsociada.repaint();
		pantallaJuegoAsociada.revalidate();
		}
	}
	
}

