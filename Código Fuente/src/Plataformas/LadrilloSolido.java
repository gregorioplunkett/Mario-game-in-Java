package Plataformas;

import javax.swing.JLabel;

import Fabricas.Sprite;

import Logica.HitBox;
import Logica.VisitorPersonaje;
import Vista.ObserverGrafico;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public class LadrilloSolido extends BloqueSolido {
	protected boolean estaroto = false;
	protected JLabel miFondo;
	
	public LadrilloSolido(Sprite sprite, int x, int y,int ancho, int alto){
		super(sprite,x,y,ancho,alto);
		PuedenRomperme = true;
	}

    public void Destruirse(){
    	estaroto = true;
    	System.out.println("mi fondo es: "+miFondo+"miobserver es: "+observerEntidad);
    	miFondo.remove((ObserverGrafico) observerEntidad);

       this.setAncho(0);
       this.setAlto(0);
    }
    public boolean Estaroto() {
    	return estaroto;
    }
    
	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarLadrilloSolido(this,direccion);
	}
	
	public void setFondo(JLabel fondoRecibido) {
		miFondo = fondoRecibido;
	}
	
	public JLabel getFondo() {
		return miFondo;
	}
	
	public void notificarobserver() {
		super.notificarObserver();
	}
}
