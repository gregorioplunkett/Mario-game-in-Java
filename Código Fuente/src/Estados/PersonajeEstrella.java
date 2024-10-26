package Estados;

import Entidades.BuzzyBeetle;
import Entidades.Enemigo;
import Entidades.Goomba;
import Entidades.KoopaTroopa;
import Entidades.Lakitu;
import Entidades.PersonajeJugable;
import Entidades.PiranhaPlant;
import Entidades.Spiny;
import Fabricas.Sprite;
import Plataformas.Bandera;
import Plataformas.BloqueDePregunta;
import Plataformas.BloquePiso;
import Plataformas.BloqueSolido;
import Plataformas.LadrilloSolido;
import Plataformas.Plataforma;
import Plataformas.Tuberia;
import Plataformas.Vacio;
import PowerUps.Estrella;
import PowerUps.FlorDeFuego;
import PowerUps.Hongo;
import PowerUps.HongoDeVida;
import PowerUps.Moneda;
import PowerUps.PowerUp;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public class PersonajeEstrella extends EstadoPersonaje{
	
	public EstadoPersonaje estadoanterior;
	
	public PersonajeEstrella(PersonajeJugable personajejugable,EstadoPersonaje estadoanterior) {
		super(personajejugable);
		this.estadoanterior=estadoanterior;
		personajejugable.setSprite(personajejugable.getFabricaSprite().getPersonajeJugableInvencibleOrientacionAderecha());
	}

	public void visitarEstrella(Estrella estrella,DireccionColision direccion) {
		PersonajeJugable.AgregarPuntos(35);
		estrella.desaparecePowerUp();
	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		PersonajeJugable.AgregarPuntos(50);
		flordefuego.desaparecePowerUp();
	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {
		PersonajeJugable.AgregarPuntos(50);
		hongo.desaparecePowerUp();
	}

	public void visitarHongoDeVida(HongoDeVida hongodevida, DireccionColision direccion) {
		PersonajeJugable.AumentarUnaVidaDelPersonajeJugable();
		PersonajeJugable.AgregarPuntos(100);
		hongodevida.desaparecePowerUp();
	}

	public void visitarMoneda(Moneda moneda, DireccionColision direccion) {
		PersonajeJugable.AgregarPuntos(5);
		moneda.desaparecePowerUp();
	}

	public void visitarBandera(Bandera bandera, DireccionColision direccion) {
	}

	public void visitarBloqueDePregunta(BloqueDePregunta bloquedepregunta, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
				
				break;
			
			case DERECHA:
				
				break;
			
			case ARRIBA:
				
				break;
				
			case ABAJO: 
				bloquedepregunta.PasarASolido(); //suelta el powerup y pasa a solido
				break;
		}
	}


	public void visitarBloquePiso(BloquePiso bloquepiso, DireccionColision direccion) {
	}

	public void visitarBloqueSolido(BloqueSolido bloquesolido, DireccionColision direccion) {
	}

	public void visitarLadrilloSolido(LadrilloSolido ladrillosolido, DireccionColision direccion) {
	}

	public void visitarTuberia(Tuberia tuberia, DireccionColision direccion) {
	}

	public void visitarVacio(Vacio vacio, DireccionColision direccion) {		
		switch(direccion) {
			case IZQUIERDA:
				
				break;
				
			case DERECHA:
				
				break;
				
			case ARRIBA:
				PersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				PersonajeJugable.AgregarPuntos(-15);
				break;
				 				 
			case ABAJO: 
				
				break;	
		}		
	}
																							
	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:			
			case DERECHA:
			case ARRIBA:
			case ABAJO:
				if(buzzybeetle.getVidasBB()==2)         //SI LA COLISION ES CON LA BOLA DE FUEGO MUERE DE UNA
					buzzybeetle.PerderUnaVida();
				else if (buzzybeetle.getVidasBB()==1) {
					buzzybeetle.morir(); 
					PersonajeJugable.AgregarPuntos(30);
				}
				break;
			}
	}

	public void visitarGoomba(Goomba goomba, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:	
			case DERECHA:
			case ARRIBA:
			case ABAJO:
				
				goomba.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
		}
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa, DireccionColision direccion) {
		
		switch(direccion) {
		
			case IZQUIERDA:
			case DERECHA:
			case ARRIBA:
			case ABAJO:
				if(koopatroopa.getVidasKT()==2)
					koopatroopa.PerderUnaVida();
				else if (koopatroopa.getVidasKT()==1) {
					koopatroopa.morir();
					PersonajeJugable.AgregarPuntos(90);
				}
				break;
		}
		
	}

	public void visitarLakitu(Lakitu lakitu, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case ARRIBA:
			case ABAJO:
			case DERECHA:
				
				lakitu.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
		}
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant, DireccionColision direccion) {
	}

	public void visitarSpiny(Spiny spiny, DireccionColision direccion) {	
	}
	
	
	 public void cambiarAnimacionMovimiento() {
		Sprite sprite = PersonajeJugable.getSprite();
		
		if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() == 0) {
			if(PersonajeJugable.getOrientacion() == 1) {
				sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableInvencibleOrientacionAderecha();
			} else {
				sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableInvencibleOrientacionAizquierda();
			}	
	    }
		
	    if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() < 0) {
	    	 sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableInvencibleOrientacionAizquierda();	//se mueve
	    	 PersonajeJugable.setOrientacion(0);
	    }
		
	    if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() > 0) {
	         sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableInvencibleOrientacionAderecha();//se mueve
	         PersonajeJugable.setOrientacion(1);        
	    }	
	    
	    PersonajeJugable.setSprite(sprite);
	    PersonajeJugable.setAlto(32);
	 }

}
