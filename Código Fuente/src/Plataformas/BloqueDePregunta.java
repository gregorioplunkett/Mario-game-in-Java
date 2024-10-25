package Plataformas;

import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;
import Logica.HitBox;
import Logica.VisitorPersonaje;
import PowerUps.PowerUp;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public class BloqueDePregunta extends BloqueSolido{
	private PowerUp PowerUpAsociado;
	private boolean EsGolpeado;
	private FabricaDeSprite fabricasprite;
	
	public BloqueDePregunta(Sprite sprite, int x, int y,int ancho,int alto, PowerUp pu,FabricaDeSprite fabricadesprite){
		super(sprite,x,y,ancho,alto);
		PowerUpAsociado = pu;
		PuedenRomperme = false;
		fabricasprite = fabricadesprite;
	}
	
	public void PasarASolido(){
			this.SoltarPowerUp();
			System.out.println("pasa a solido");
			this.setSprite(fabricasprite.getBloqueSolido());
			//soltar powerup y cambiar la sprite
			observerEntidad.actualizar();
	}

	public PowerUp SoltarPowerUp(){
		PowerUp aux = PowerUpAsociado;
		PowerUpAsociado = null;
		return aux;
	}
	
	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarBloqueDePregunta(this,direccion);
	}
	
	
}
