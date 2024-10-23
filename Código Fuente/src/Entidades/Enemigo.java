package Entidades;
import Fabricas.Sprite;
import Logica.ObjetoColisionable;
import Vista.MovimientoEntidad;


public abstract class Enemigo extends Entidad implements ObjetoColisionable{
	protected int PuntosAsociados;
	boolean EstaVivo = true;  //alguna razon para que sea publico?
	protected MovimientoEntidad controladorDeMovimientoEnemigo;
	
	public Enemigo(Sprite sprite, int x, int y,int ancho, int alto,int PuntosAsociados) {
		super(sprite, x, y,ancho,alto);
	    this.PuntosAsociados = PuntosAsociados;
	    controladorDeMovimientoEnemigo = new MovimientoEntidad(0,0,this.miHitbox);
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
    
    public MovimientoEntidad getControladorDeMovimientoEnemigo() {
		return controladorDeMovimientoEnemigo;
	}
    
}
