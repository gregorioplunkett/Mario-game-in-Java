package Vista;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Input implements KeyListener {
    private PantallaDeJuego panelDeJuegoAsociada;
    private boolean wFuePresionada = false;  

    public Input(PantallaDeJuego miPanelDeJuego) {
        panelDeJuegoAsociada = miPanelDeJuego;
    }

    
    public void keyTyped(KeyEvent e) {
        
    }

    public void keyPressed(KeyEvent e) {
        switch(e.getKeyCode()) {
            case KeyEvent.VK_A:
                panelDeJuegoAsociada.moverAIzquierda(5);
                break;

            case KeyEvent.VK_D:
                panelDeJuegoAsociada.moverADerecha(5);
                break;

            case KeyEvent.VK_W:
                if (!wFuePresionada) {  
                    wFuePresionada = true; 
                    panelDeJuegoAsociada.moverHaciaArriba(80);  
                }
                break;
        }
    }

    public void keyReleased(KeyEvent e) {
        switch(e.getKeyCode()) {
            case KeyEvent.VK_W:
                wFuePresionada = false;  
                break;
        }
    }
}
