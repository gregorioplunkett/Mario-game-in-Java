package Plataformas;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.FabricaDePlataforma;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import PowerUps.PowerUp;

public class BloqueDePregunta extends BloqueSolido{
	private PowerUp powerUpAsociado;
	private boolean esGolpeado;
	private FabricaDePlataforma fabricaPlataforma;
	
	public BloqueDePregunta(Sprite sprite, int x, int y,int ancho,int alto, PowerUp powerup,FabricaDePlataforma fabricaPlataformaRecibida){
		super(sprite,x,y,ancho,alto);
		powerUpAsociado = powerup;
		puedenRomperme = false;
		fabricaPlataforma = fabricaPlataformaRecibida;
	}
	
	public void pasarASolido(){
		//System.out.println("se pasa a solido"); funciona
		this.soltarPowerUp(); 
		BloqueSolido bloqueQueReemplazara =  fabricaPlataforma.getBloqueSolido(getX(), getY());
		this.miMapa.AgregarPlataforma(bloqueQueReemplazara);
		this.miMapa.EliminarPlataforma(this);
		//this.notificarObserver();
	}
	
	public boolean estaRoto() {
		return false;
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
}
