package Plataformas;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;
import Logica.*;

public class Bandera extends Plataforma {
	private boolean checkPointCambioDeMapa;
	public boolean EnElSuelo;
	
	public Bandera(Sprite sprite, int x, int y,int ancho,int alto){
		super(sprite,x,y,ancho,alto);
	}
	
	
	public void transicionMarioEntraAlCastillo() {
		
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarBandera(this,direccion);
	}
	
	public void caer() {
		Thread hiloDeCaida = new Thread(() -> {
	        try {
	            while (this.getY() < 520) {
	                this.setPosY(getY() + 10);
	                this.notificarObserver();
	                Thread.sleep(50);
	            }
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	    });
	    hiloDeCaida.start();
	    
	    try {
	        hiloDeCaida.join();
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }
	}
	
//	public void caer() {
//		while(!EnElSuelo) {
//			int posY = this.getY();
//			if (posY < 520) {
//				posY += 1;
//            if (posY >= 520) {
//                posY = 520; 
//            }
 //           this.setPosY(posY);
//            this.notificarObserver();
//			}
//		}
//    }
	
	public boolean EstaEnElSuelo() {
		return EnElSuelo;
	}
	
	public boolean estaRoto() {
		return false;
	}
	
}
