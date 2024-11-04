package Vista;

import javax.swing.JLabel;
import javax.swing.JScrollPane;

public class Camara {

    private JScrollPane miScrollPane;
    private JLabel miFondoDelJuego;
    private int posicionMaximaPersonajeJugable, anchoVista, posicionDeMario, nuevaPosicionScrollBar, maxScroll;
    
    public Camara (JScrollPane scrollPaneRecibido, JLabel fondoDelJuegoRecibido) {
    	miScrollPane = scrollPaneRecibido;
    	miFondoDelJuego = fondoDelJuegoRecibido;
        posicionMaximaPersonajeJugable = 0; 
    }
    
    public void setPosicionMaximaMario() {
    	posicionMaximaPersonajeJugable = 0;
    }

    public void actualizarScrollBar(int posicionActualDePersonajeJugableEnX) {
        anchoVista = obtenerAnchoVista();
        posicionDeMario = posicionActualDePersonajeJugableEnX;
        actualizarElScrollBar();
        
    }

    private void actualizarElScrollBar() {
    	actualizarPosicionMaximaMario();
        nuevaPosicionScrollBar = calcularPosicionScrollBar();
        miScrollPane.getHorizontalScrollBar().setValue(nuevaPosicionScrollBar);
    }
    
    private int obtenerAnchoVista() {
        return miScrollPane.getViewport().getWidth();
    }

    private void actualizarPosicionMaximaMario() {
        if (posicionDeMario > posicionMaximaPersonajeJugable) {
        	posicionMaximaPersonajeJugable = posicionDeMario;
        }
    }

    private int calcularPosicionScrollBar() {
        int nuevaPosicion = 0;
        
        if (posicionMaximaPersonajeJugable >= anchoVista / 2) {
            nuevaPosicion = posicionMaximaPersonajeJugable - (anchoVista / 2);
        }
        
        maxScroll = miFondoDelJuego.getWidth() - anchoVista;
        return Math.min(nuevaPosicion, maxScroll);
    }

    public int getPosicionCamara() {
        return miScrollPane.getHorizontalScrollBar().getValue();
    }

    public void resetearCamara() {
    	miScrollPane.getHorizontalScrollBar().setValue(0);
        setPosicionMaximaMario(); //TODO revisar si esta correcto

    }

}
