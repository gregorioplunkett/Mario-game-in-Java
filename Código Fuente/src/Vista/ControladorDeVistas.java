package Vista;

import Logica.Juego;
import Logica.Mapa;
import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JPanel;
import Datos.Ranking;

public class ControladorDeVistas  implements ControladorEntreJuegoVista {
    
    private PantallaDeRanking pantallaRankingAsociada;
    private PantallaDeInicio pantallaInicioAsociada;
    private PantallaDeSeleccionModo pantallaModoSeleccionAsociada;
    private PantallaGameOver pantallaGameOverAsociada;
    private PantallaDeJuego pantallaJuegoAsociada;
    private Sonido sonidoAsociado;
    private JFrame ventanaPrincipal;
    private Mapa miMapa;
    private Ranking miRanking;
    private Juego miJuego;
    
    public ControladorDeVistas(Juego juegoRecibido) {
    	setearJuego(juegoRecibido);
        seteoDeRanking();
        seteoDePantallas();
        configurarVentanaJuego();
        
    }
        
    private void setearJuego(Juego juegoRecibido) {
        miJuego = juegoRecibido;
        sonidoAsociado = new Sonido();
    }
    private void seteoDeRanking() {
        miRanking = new Ranking("src/Datos/archivoRanking.txt");
        pantallaRankingAsociada = new PantallaDeRanking(this, miRanking);
    }
    
    private void seteoDePantallas() {
        pantallaInicioAsociada = new PantallaDeInicio(this);
        pantallaModoSeleccionAsociada = new PantallaDeSeleccionModo(this);
        pantallaJuegoAsociada = new PantallaDeJuego(this);
        pantallaGameOverAsociada = new PantallaGameOver(this);
        pantallaJuegoAsociada.setLayout(null); //TODO ver si esto se puede poner en el constructor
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
    
    public void setMapa(Mapa mapa) {
    	miMapa = mapa;
    }
    
    public void setPantallaDeJuego() {
    	pantallaJuegoAsociada = new PantallaDeJuego(this);
    }
    
    public void setRanking(Ranking rankingRecibido){
    	pantallaRankingAsociada = new PantallaDeRanking(this, rankingRecibido);
    }
    
    public PantallaDeJuego getPantallaDeJuego() {
    	return pantallaJuegoAsociada;
    }
    
    public Juego getJuego() {
    	return miJuego;
    }
    
    
    public Mapa getMapa() {
        return miMapa;
    }
    
    public Ranking getRanking() {
        return miRanking;
    }
    
    public void mostrarPantallaDeJuego() {
        actualizarContenido(pantallaJuegoAsociada);
    }
    
    public void mostrarPantallaDeInicio() {
        actualizarContenido(pantallaInicioAsociada);
        setRanking(miRanking);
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
    
    private void refrescar() {
        ventanaPrincipal.revalidate();
        ventanaPrincipal.repaint();
    }

    public void iniciarModoDeJuegoSeleccionado(String modo) {
        if(modo == "modo 1") {
        	miJuego.inicializarModo1();
        } else if(modo == "modo 2") {
        	miJuego.inicializarModo2();
        }
       
        actualizarContenido(pantallaJuegoAsociada);
    }
    
    public void seAccionoElBotonDeIniciarJuego() { 
        actualizarContenido(pantallaModoSeleccionAsociada);
    }

    public void seAccionoElBotonDelRanking() { 
        actualizarContenido(pantallaRankingAsociada);
    }
     
    public void configurarPantallaGameOver(){
		
    	actualizarContenido(pantallaGameOverAsociada);
  	
    }
    
    
    public void registrarObserverGrafico(ObserverGrafico observer) { 
//    	observer.setOpaque(true);
//		observer.setBackground(Color.GREEN);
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
    
    public void resetearCamaraYScrollbar() {
    	this.pantallaJuegoAsociada.getCamara().resetearCamara();
    	this.pantallaJuegoAsociada.getCamara().setPosicionMaximaMario();
    	this.pantallaJuegoAsociada.actualizarScrollBar(miMapa.getPersonajeJugable().getX());	
    	this.pantallaJuegoAsociada.actualizarVida(this.miMapa.getPersonajeJugable().getVidasDelPersonajeJugable());
    }

}