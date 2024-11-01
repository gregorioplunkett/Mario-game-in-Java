package Plataformas;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.FabricaDePlataforma;
import Fabricas.FabricaDeSprite;
import Fabricas.FabricaOriginal;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import PowerUps.PowerUp;

public class BloqueDePregunta extends BloqueSolido{
	private PowerUp powerUpAsociado;
	private boolean fueGolpeado;
	
	public BloqueDePregunta(Sprite sprite, int x, int y,int ancho,int alto, PowerUp powerup,FabricaDeSprite fabricaSpriteRecibida){
		super(sprite,x,y,ancho,alto);
		powerUpAsociado = powerup;
		fueGolpeado = false;
		fabricaSprite = fabricaSpriteRecibida;
	}
	
	public void pasarASolido(){
		System.out.println("se pasa a solido");
		this.soltarPowerUp(); 
		fueGolpeado = true;
		if(fabricaSprite == null) {
			System.out.println("es nula la fabrica");
		}
		if(fabricaSprite.getBloqueSolido()==null) {
			System.out.println("es nulo el bloque");
		}
		//this.fabricaSprite = new FabricaOriginal();
		this.spriteEntidad= fabricaSprite.getBloqueSolido();
	//	System.out.println(spriteEntidad.getRutaDeSprite());
		this.notificarObserver();
	}
	

	public PowerUp soltarPowerUp(){		
		PowerUp aux = powerUpAsociado;
		if(aux!=null) {
			aux.getHitBox().setPosY(aux.getHitBox().getPosY()+950);
			aux.notificarObserver();
		}
		powerUpAsociado = null;
		return aux;
	}
	
	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarBloqueDePregunta(this,direccion);
	}	
	
	public boolean fueGolpeado() {
		return fueGolpeado;
	}
}
