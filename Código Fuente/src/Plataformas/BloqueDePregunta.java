package Plataformas;

import Fabricas.Sprite;
import Logica.HitBox;
import PowerUps.PowerUp;

public class BloqueDePregunta extends BloqueSolido{
	private PowerUp PowerUpAsociado;
	private boolean EsGolpeado;
	
	public BloqueDePregunta(HitBox HitboxPlataforma, int MiLargo, int MiAncho, boolean PuedoRomperPlataforma, int x, int y, Sprite SpriteAsociado, PowerUp MiPowerUp, boolean fueGolpeado){
		super(HitboxPlataforma, MiAncho, MiLargo, x, y, SpriteAsociado, fueGolpeado);
		PowerUpAsociado = MiPowerUp;
		EsGolpeado = fueGolpeado;
	}
	
	public void PasarASolido(){
		if(EsGolpeado){
			//soltar powerup y cambiar la sprite
		}
	}

	public PowerUp SoltarPowerUp(){
		PowerUp aux = PowerUpAsociado;
		PowerUpAsociado = null;
		return aux;
	}
}
