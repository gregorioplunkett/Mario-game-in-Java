package Plataformas;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;
import Logica.HitBox;
import Logica.VisitorPersonaje;
import PowerUps.PowerUp;

public class BloqueDePregunta extends BloqueSolido{
	private PowerUp PowerUpAsociado;
	private boolean EsGolpeado;
	private FabricaDeSprite fabricasprite;
	
	public BloqueDePregunta(Sprite sprite, int x, int y,int ancho,int alto, PowerUp powerup,FabricaDeSprite fabricadesprite){
		super(sprite,x,y,ancho,alto);
		PowerUpAsociado = powerup;
		PuedenRomperme = false;
		fabricasprite = fabricadesprite;
	}
	
	public void PasarASolido(){
			this.SoltarPowerUp();
			this.setSprite(fabricasprite.getBloqueSolido());
			this.notificarObserver();
			
			
	}
	
	public boolean EstaRoto() {
		return false;
	}

	public PowerUp SoltarPowerUp(){		
		PowerUp aux = PowerUpAsociado;
		if(aux!=null) {
		aux.getHitBox().setPosY(aux.getHitBox().getPosY()+950);
		aux.notificarObserver();
		}
		PowerUpAsociado = null;
		return aux;
	}
	
	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarBloqueDePregunta(this,direccion);
	}
	
	
}
