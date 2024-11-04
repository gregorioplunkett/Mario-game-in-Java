package Plataformas;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import PowerUps.PowerUp;

public class BloqueDePregunta extends BloqueSolido{
	private PowerUp powerUpAsociado;
	private boolean fueGolpeado;
	
	public BloqueDePregunta(Sprite spriteBloqueDePregunta, int x, int y, int ancho, int alto, PowerUp powerUpContenido, FabricaDeSprite fabricaSpriteRecibida){
		super(spriteBloqueDePregunta, x, y, ancho, alto);
		powerUpAsociado = powerUpContenido;
		fueGolpeado = false;
		fabricaSprite = fabricaSpriteRecibida;
	}
	
	public void pasarABloqueSolido(){
		fueGolpeado = true; 
		soltarPowerUpContenido(); 
		spriteEntidad= fabricaSprite.getBloqueSolido();
		notificarObserver();
	}
	

	private PowerUp soltarPowerUpContenido(){		
		PowerUp powerUpContenido = powerUpAsociado;
		
		if(powerUpContenido != null) {
			powerUpContenido.setPosY(powerUpContenido.getY() + 960);
			powerUpContenido.notificarObserver();
		}
		
		powerUpAsociado = null;
		return powerUpContenido;
	}
	
	public void accept(VisitorPersonaje visitor, DireccionColision direccion) {
		visitor.visitarBloqueDePregunta(this,direccion);
	}	
	
	public boolean fueGolpeadoBloqueDePregunta() {
		return fueGolpeado;
	}
}
