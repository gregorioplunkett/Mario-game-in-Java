package Plataformas;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Entidades.PiranhaPlant;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class Tuberia extends Plataforma {
    private PiranhaPlant miPiranha;
    private Timer tiempoDeSubidaPiranha;
    private boolean estaSubiendo;
    private int desplazamiento, limiteSuperiorDeLaTuberia, limiteInferiorDeLaTuberia;

    public Tuberia(Sprite sprite, int x, int y, int ancho, int alto, PiranhaPlant piranhaPlantAsociada) {
        super(sprite, x, y, ancho, alto);
        miPiranha = piranhaPlantAsociada;
        estaSubiendo = false;
        crearPiranha();
    }

    private void crearPiranha() {
        desplazamiento = 10;  
        limiteSuperiorDeLaTuberia = getY() - 50;  
        limiteInferiorDeLaTuberia = getY(); 

        if (tengoPiranha()) {
            miPiranha.setPosX(getX() + 15);
            tiempoDeSubidaPiranha = new Timer(1000, new ActionListener() {
                public void actionPerformed(ActionEvent e) {               
                    
                	if (!miPiranha.estaVivo()) {    
                        tiempoDeSubidaPiranha.stop();
                    }
                    
                    realizarMovimientoDePiranha(desplazamiento, limiteSuperiorDeLaTuberia, limiteInferiorDeLaTuberia);
                }
            });
            tiempoDeSubidaPiranha.start();
        }
    }

    private void realizarMovimientoDePiranha(int desplazamiento, int limiteSuperior, int limiteInferior) {
        
    	if (estaSubiendo) {
            miPiranha.setPosY(miPiranha.getY() - desplazamiento);
            if (miPiranha.getY() <= limiteSuperior) {
                estaSubiendo = false; 
            }
        } else {
            miPiranha.setPosY(miPiranha.getY() + desplazamiento);
            if (miPiranha.getY() >= limiteInferior) {
                estaSubiendo = true; 
            }    
        }
    }

    public boolean tengoPiranha() {
        return miPiranha != null;
    }

    public void accept(VisitorPersonaje visitor, DireccionColision direccion) {
        visitor.visitarTuberia(this, direccion);
    }
}


 