package Entidades;

import Estados.EstadoBuzzyBeetle;
import Estados.EstadoKoopaTroopa;
import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Estados.BBEstadoCaparazon;
import Estados.BBNormal;

public class BuzzyBeetle extends Enemigo{	
	private int vidasBB;	
	private EstadoBuzzyBeetle MiEstado;
	private FabricaDeSprite fabricaSprite;
	
	public BuzzyBeetle(Sprite sprite, int x, int y,int ancho, int alto,FabricaDeSprite fabricasprite) {
		super(sprite, x, y,ancho,alto );
		this.MiEstado = new BBNormal(this);
		vidasBB = 2;
		this.fabricaSprite = fabricasprite;
		
	}


	public void setEstado(EstadoBuzzyBeetle estado){
		MiEstado = estado;
	}


	public void accept(VisitorPersonaje visitor, DireccionColision direccion) {
		visitor.visitarBuzzyBeetle(this,direccion);
	}
	
	public int getVidasBB() {
		return vidasBB;
	}

	public void PerderUnaVida() {
			vidasBB--;
			MiEstado = new BBEstadoCaparazon(this);
			spriteEntidad = fabricaSprite.getBuzzyBeetleModoCaparazon();
		
	}
	
	public FabricaDeSprite getFabricaSpriteBB() {
		return fabricaSprite; 
	}
	
	public EstadoBuzzyBeetle getEstado() {
		return MiEstado;
	}
	
	public void notificarObserver() {
		super.notificarObserver();
	}
	
	
	public void cambiarOrientacion() {
		MiEstado.cambiarOrientacion();
	}


	public boolean estaVivo() {
		boolean vivo = false;
		if (vidasBB>0)
			vivo = true;
		return vivo;
	}
}
