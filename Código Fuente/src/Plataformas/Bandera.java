package Plataformas;
import Fabricas.Sprite;
import Logica.*;

public class Bandera extends Plataforma {
	private boolean CheckPointCambioDeMapa;
	
	public Bandera(HitBox HitboxPlataforma, int MiLargo, int MiAncho, boolean PuedoRomperPlataforma, int x, int y, Sprite SpriteAsociado){
		super(HitboxPlataforma, MiAncho, MiLargo, x, y, SpriteAsociado, PuedoRomperPlataforma);
	}
	
	public void TransicionMarioEntraAlCastillo() {
		
	}
	
}
