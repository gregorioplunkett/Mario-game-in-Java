package Vista;

import javax.swing.JLabel;
import javax.swing.JScrollPane;

public class Camara {

    private JScrollPane scrollPane;
    private JLabel fondoDelJuego;
    private int posicionMaximaMario;

    public Camara (JScrollPane scrollPane, JLabel fondoDelJuego) {
        this.scrollPane = scrollPane;
        this.fondoDelJuego = fondoDelJuego;
        posicionMaximaMario = 0; 
    }
    
    public void setPosicionMaximaMario() {
    	posicionMaximaMario = 0;
    }

    public void actualizarScrollBar(int posicionActualDeMarioEnX) {
        int anchoVista = scrollPane.getViewport().getWidth();
        int posicionDeMario = posicionActualDeMarioEnX;
        if (posicionDeMario > posicionMaximaMario) {
            posicionMaximaMario = posicionDeMario;
        }
        int nuevaPosicionScrollBar = 0;
        if (posicionMaximaMario >= anchoVista / 2) {
            nuevaPosicionScrollBar = posicionMaximaMario - (anchoVista / 2);
        }
        int maxScroll = fondoDelJuego.getWidth() - anchoVista;
        nuevaPosicionScrollBar = Math.min(nuevaPosicionScrollBar, maxScroll);
        scrollPane.getHorizontalScrollBar().setValue(nuevaPosicionScrollBar);
    }

    public int getPosicionCamara() {
        return scrollPane.getHorizontalScrollBar().getValue();
    }

    public void resetearCamara() {
        scrollPane.getHorizontalScrollBar().setValue(0);
        setPosicionMaximaMario(); //TODO revisar si esta correcto
    }

}
