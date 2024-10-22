package Plataformas;

import Fabricas.Sprite;
import Logica.HitBox;
import Logica.VisitorPersonaje;
import PowerUps.PowerUp;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public class BloqueDePregunta extends BloqueSolido{
	private PowerUp PowerUpAsociado;
	private boolean EsGolpeado;
	
	public BloqueDePregunta(Sprite sprite, int x, int y,int ancho,int alto, PowerUp pu){
		super(sprite,x,y,ancho,alto);
		PowerUpAsociado = pu;
		PuedenRomperme = false;
	}
	
	public void PasarASolido(){
		if(EsGolpeado){
			this.SoltarPowerUp();
			//soltar powerup y cambiar la sprite
		}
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
