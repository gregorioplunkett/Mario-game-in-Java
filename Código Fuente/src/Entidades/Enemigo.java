package Entidades;
import Fabricas.Sprite;
import Logica.ObjetoColisionable;


public abstract class Enemigo extends Entidad implements ObjetoColisionable{
	protected int PuntosAsociados;
	boolean EstaVivo = true;
	
	public Enemigo(Sprite sprite, int x, int y,int ancho, int alto,int PuntosAsociados) {
		super(sprite, x, y,ancho,alto);
	    this.PuntosAsociados = PuntosAsociados;
	}
	

	public void QuitarPuntosaPJ(int cant){
		//falta
	}

	public int obtenerPuntos(){
		return PuntosAsociados;
	}
	
	public void morir() {
        this.EstaVivo = false;
    }

    public boolean estaVivo() {
        return EstaVivo;
    }
    
    public void notificarobserver() {
		super.notificarObserver();
	}
    
}
