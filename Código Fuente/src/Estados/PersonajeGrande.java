package Estados;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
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

public class PersonajeGrande extends EstadoPersonaje{

	
	public PersonajeGrande(PersonajeJugable personajejugable) {
		super(personajejugable);
		altoDelEstado = 64;
        anchoDelEstado = personajejugable.getAncho();
		personajejugable.setSprite(personajejugable.getFabricaSprite().getPersonajeJugableSuperOrientacionAderecha());
		PersonajeJugable.setAlto(altoDelEstado);
	}

	public void tirarBolaDeFuego() {
		
	}

	public void visitarEstrella(Estrella estrella,DireccionColision direccion) {
		EstadoPersonaje nuevoEstadoDelPersonaje = new PersonajeEstrella(PersonajeJugable, this);
		reajustarPosXYParaNuevoEstado(nuevoEstadoDelPersonaje);
		PersonajeJugable.setEstadoDelPersonaje(nuevoEstadoDelPersonaje);
		PersonajeJugable.AgregarPuntos(30);
		estrella.desaparecePowerUp();
	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		EstadoPersonaje nuevoEstadoDelPersonaje = new PersonajeFuego(PersonajeJugable, PersonajeJugable.getFabricaEntidades());
		reajustarPosXYParaNuevoEstado(nuevoEstadoDelPersonaje);
		PersonajeJugable.setEstadoDelPersonaje(nuevoEstadoDelPersonaje);
		PersonajeJugable.AgregarPuntos(30);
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
		//cargar nuevo nivel del juego
	}

	public void visitarBloqueDePregunta(BloqueDePregunta bloquedepregunta, DireccionColision direccion) {
		
		switch(direccion) {
		
			case IZQUIERDA:	
				break;
				
			case DERECHA:
				break;
				
			case ARRIBA:				
				break;
				

			case ABAJO:{
				if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadVertical()<=0)
					bloquedepregunta.PasarASolido(); //suelta el powerup y pasa a solido
				break;
			}
		
				
		}
	}


	public void visitarBloquePiso(BloquePiso bloquepiso, DireccionColision direccion) {
	}

	public void visitarBloqueSolido(BloqueSolido bloquesolido, DireccionColision direccion) {
	}

	public void visitarLadrilloSolido(LadrilloSolido ladrillosolido, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:	
				break;
				
			case DERECHA:
				break;
				
			case ARRIBA:				
				break;
		
			case ABAJO: {
				if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadVertical()<=0)
					ladrillosolido.desaparecePlataforma();
				break;
			}
			
		}		
	}
	

	public void visitarTuberia(Tuberia tuberia, DireccionColision direccion) {
	}

	public void visitarVacio(Vacio vacio, DireccionColision direccion) {		
		
		switch(direccion) {
		
			case IZQUIERDA:	
			case DERECHA:	
			case ABAJO: 
				break;
			case ARRIBA:{
				PersonajeJugable.AgregarPuntos(-15);
				PersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				break;
			}
		}		
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:	{
				PersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(PersonajeJugable));
				break; 
			}
				
			case ARRIBA:{			
				buzzybeetle.recibirUnGolpe();	
				if(buzzybeetle.getEstado().DebeMorir())
					PersonajeJugable.AgregarPuntos(90);
				break;
			}
		
		}
		
	}

	public void visitarGoomba(Goomba goomba, DireccionColision direccion) {
		
		switch(direccion) {
		
			case IZQUIERDA:	
			case DERECHA:
			case ABAJO:{		
				PersonajeJugable.AgregarPuntos(-30);
				PersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(PersonajeJugable));
				break;
			}
			
			case ARRIBA:{				
				goomba.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
			}
		}
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa, DireccionColision direccion) {
		
		switch(direccion) {
		
			case IZQUIERDA:	
			case DERECHA:
			case ABAJO:{		
				PersonajeJugable.AgregarPuntos(-45);
				PersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(PersonajeJugable));
				break;	
			}
				
			case ARRIBA:{
				koopatroopa.recibirUnGolpe();
				if(koopatroopa.getEstado().DebeMorir())
					PersonajeJugable.AgregarPuntos(90);
				break;
			}	
		}
	}

	public void visitarLakitu(Lakitu lakitu, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:		
			case DERECHA:		
			case ABAJO:	{			
				PersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(PersonajeJugable));
				break;
			}
				
			case ARRIBA:{
				lakitu.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
			}
			
		}
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant, DireccionColision direccion) {
		
		switch(direccion) {
			
			case IZQUIERDA:
			case ARRIBA:	
			case DERECHA:	
			case ABAJO:{
				PersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(PersonajeJugable));
				break;	
			}
		}
	}

	public void visitarSpiny(Spiny spiny, DireccionColision direccion) {
		switch(direccion) {
			case IZQUIERDA:
			case ARRIBA:
			case DERECHA:
			case ABAJO:{
				PersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(PersonajeJugable));
				break;
			}
		}	
	}
		
	public void cambiarAnimacionMovimiento() {
		Sprite sprite = PersonajeJugable.getSprite();
		
		if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() == 0) {
			if(PersonajeJugable.getOrientacion() == 1) {
				sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableSuperOrientacionAderecha();
			} else {
				sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableSuperOrientacionAizquierda();
			}	
	    }	
		
	    if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() < 0) {
	         sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableSuperCorriendoAizquierda();//se mueve
	         PersonajeJugable.setOrientacion(0);		     
	    }	
	    
	    if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() > 0) {
	         sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableSuperCorriendoAderecha();//se mueve
	         PersonajeJugable.setOrientacion(1);	         
	    }	
	    
	    PersonajeJugable.setSprite(sprite);
	}

}
