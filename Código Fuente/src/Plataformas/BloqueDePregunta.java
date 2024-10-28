package Plataformas;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.FabricaDePlataforma;
import Fabricas.Sprite;
import Logica.HitBox;
import Logica.VisitorPersonaje;
import PowerUps.PowerUp;

public class BloqueDePregunta extends BloqueSolido{
	private PowerUp PowerUpAsociado;
	private boolean EsGolpeado;
	private FabricaDePlataforma fabricaPlataforma;
	
	public BloqueDePregunta(Sprite sprite, int x, int y,int ancho,int alto, PowerUp powerup,FabricaDePlataforma fabricaPlataformaRecibida){
		super(sprite,x,y,ancho,alto);
		PowerUpAsociado = powerup;
		PuedenRomperme = false;
		fabricaPlataforma = fabricaPlataformaRecibida;
	}
	
	public void PasarASolido(){
			//System.out.println("se pasa a solido"); funciona
			this.SoltarPowerUp();
			BloqueSolido bloqueQueReemplazara =  fabricaPlataforma.getBloqueSolido(getX(), getY());
			this.miMapa.AgregarPlataforma(bloqueQueReemplazara);
			this.miMapa.EliminarPlataforma(this);
			//this.notificarObserver();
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
