package Plataformas;

import javax.swing.JLabel;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;

import Logica.HitBox;
import Logica.VisitorPersonaje;
import Vista.ObserverGrafico;

public class LadrilloSolido extends BloqueSolido {
	//protected JLabel miFondo;
	
	public LadrilloSolido(Sprite sprite, int x, int y,int ancho, int alto){
		super(sprite,x,y,ancho,alto);
		PuedenRomperme = true;
	}

//    public void Destruirse(){                               NO ES NECESARIO, BORRAR
//    	estaroto = true;
//    	miFondo.remove((ObserverGrafico) observerEntidad);
//    	
//    	
//    	 new java.util.Timer().schedule(new java.util.TimerTask() {
//             public void run() {
//                 setAncho(0);
//                 setAlto(0);
//             }
//         }, 100);
//
//    //    this.setAncho(0);
//    //   this.setAlto(0);
 //   }
    
	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarLadrilloSolido(this,direccion);
	}
	
//	public void setFondo(JLabel fondoRecibido) {
//		miFondo = fondoRecibido;
//	}
	
	public JLabel getFondo() {
		return miFondo;
	}
	
	public boolean EstaRoto() {
		
		return estaroto;
	}
	
	public void notificarobserver() {
		super.notificarObserver();
	}
}
