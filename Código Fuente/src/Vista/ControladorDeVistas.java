package Vista;

import Logica.Juego;
import Logica.Mapa;
import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JPanel;
import Datos.Ranking;
import Fabricas.FabricaOriginal;
import Fabricas.FabricaSecundaria;

public class ControladorDeVistas  implements ControladorEntreJuegoVista {
    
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
    private Juego miJuego;
    
    public ControladorDeVistas(Juego juego) {
        miJuego = juego;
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
    
    public Juego getJuego() {
    	return miJuego;
    }
    
    public void setPantallaDeJuego() {
    	pantallaJuegoAsociada = new PantallaDeJuego(this);
    }
    
    
    public Mapa getMapa() {
        return mapaJuego;
    }
    
    public Ranking getRanking() {
        return miRanking;
    }
    
    public void mostrarPantallaDeJuego() {
        actualizarContenido(pantallaJuegoAsociada);
    }
    
    public void mostrarPantallaDeInicio() {
        actualizarContenido(pantallaInicioAsociada);
    }

    public void mostrarPantallaDeSeleccionDeModo() {
        actualizarContenido(pantallaModoSeleccionAsociada);
    }

    public void mostrarPantallaGameOver() {
        actualizarContenido(pantallaGameOverAsociada);
    }
    
    public void mostrarPantallaDeRanking() {
        actualizarContenido(pantallaRankingAsociada);
    }
    
    private void actualizarContenido(JPanel panel) {
        ventanaPrincipal.setContentPane(panel);
        refrescar();
        panel.requestFocusInWindow();
    }
    
	public void seAccionoElEscapeParaPausa() {
		miPantallaDePausa.hacerVisible();
	}
	
	public void seAccionoElEscapeContinuarJuego() {
		miPantallaDePausa.hacerinvisible();
	}

    public void iniciarJuegoModo(String modo) { //
        System.out.println("Modo seleccionado: " + modo);

        if(modo == "modo 1") {
        	miJuego.inicializarModo1();
        	System.out.println("Modo seleccionado: " + modo); 
        } else if(modo == "modo 2") {
        	miJuego.inicializarModo2();
        	System.out.println("Modo seleccionado: " + modo); 
        }
        
        actualizarContenido(pantallaJuegoAsociada);
    }
    
    public void seAccionoElBotonDeIniciarJuego() { //
        actualizarContenido(pantallaModoSeleccionAsociada);
    }

    public void seAccionoElBotonDelRanking() { //
        actualizarContenido(pantallaRankingAsociada);
    }
    
    public void configurarPantallaGameOver() {
		//boolean marioSeQuedoSinVidas = ChequearVidasDeMario();		
  	}
    public PantallaDeJuego getPantallaDeJuego() {
    	return pantallaJuegoAsociada;
    }
    
    private void configurarVentanaJuego() {
        ventanaPrincipal = new JFrame("Super Mario Bros - Comision 11");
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
    	/*if(pantallaJuegoAsociada.getFondo()==null) {
    		System.out.println("es NULO");
    	}
    	else {
    		System.out.println("NO ES NULO");
    	}*/
    	if(observer==null) {
    		System.out.println("es nulo el observer");
    	}
    	pantallaJuegoAsociada.getFondo().add(observer);
        pantallaJuegoAsociada.repaint();
        pantallaJuegoAsociada.revalidate();
    }
    
    public void eliminarObserverGrafico(ObserverGrafico observer) { 
         if(observer!=null) {
            pantallaJuegoAsociada.getFondo().remove(observer);
            pantallaJuegoAsociada.repaint();
            pantallaJuegoAsociada.revalidate();
         }
    }
}
