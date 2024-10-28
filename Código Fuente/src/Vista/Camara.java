package Vista;

import javax.swing.JLabel;
import javax.swing.JScrollPane;

import Entidades.PersonajeJugable;

public class Camara {

    private JScrollPane scrollPane;
    private JLabel FondoDelJuego;
    private int posicionMaximaMario;



    public Camara (JScrollPane scrollPane, JLabel fondoDelJuego) {

        this.scrollPane = scrollPane;
        this.FondoDelJuego = fondoDelJuego;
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


        int maxScroll = FondoDelJuego.getWidth() - anchoVista;
        nuevaPosicionScrollBar = Math.min(nuevaPosicionScrollBar, maxScroll);


        scrollPane.getHorizontalScrollBar().setValue(nuevaPosicionScrollBar);
    }


    public int getPosicionCamara() {

        return scrollPane.getHorizontalScrollBar().getValue();

    }

    public void resetearCamara() {

        scrollPane.getHorizontalScrollBar().setValue(0);

    }

}
