package Plataformas;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Entidades.PiranhaPlant;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class Tuberia extends Plataforma{
	private PiranhaPlant miPiranha;
	private Timer tiempoDeSubidaPiranha;
	private Timer tiempoDeBajadaPiranha;
	private boolean subiendo = true;
	
	public Tuberia(Sprite sprite, int x, int y,int ancho,int alto, PiranhaPlant piranhaPlantAsociada) {
		super(sprite,x,y,ancho,alto);
		miPiranha = piranhaPlantAsociada;
		crearPiranha();
	}

	public boolean tengoPiranha(){
		return miPiranha != null;
	}
	
	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarTuberia(this,direccion);
	}

	public boolean estaRoto() {
		return false;
	}

	
	private void crearPiranha() {
	    int desplazamiento = 10;  
	    int limiteSuperior = this.getY() - 50;  
	    int limiteInferior = this.getY(); 
	    
	    if (tengoPiranha()) {
	    	miPiranha.setPosX(getX() + 15);
	        tiempoDeSubidaPiranha = new Timer(1000, new ActionListener() {
	            public void actionPerformed(ActionEvent e) {               
	            	
	            	if (miPiranha.estaVivo() == false) {	
	            		tiempoDeSubidaPiranha.stop();
	                }
	            	
	                if (subiendo) {
	                    miPiranha.setPosY(miPiranha.getY() - desplazamiento);
	                    if (miPiranha.getY() <= limiteSuperior) {
	                        subiendo = false; 
	                    }
	                } else {
	                    miPiranha.setPosY(miPiranha.getY() + desplazamiento);
	                    if (miPiranha.getY() >= limiteInferior) {
	                        subiendo = true; 
	                    }
	                }
	            }
	        });
	        tiempoDeSubidaPiranha.start();
	    }
	}

}
	

 