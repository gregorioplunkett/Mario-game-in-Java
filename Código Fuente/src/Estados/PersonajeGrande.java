package Estados;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Entidades.BuzzyBeetle;
import Entidades.Enemigo;
import Entidades.Goomba;
import Entidades.KoopaTroopa;
import Entidades.Lakitu;
import Entidades.PiranhaPlant;
import Entidades.Spiny;
import Entidades.personajeJugable;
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

public class PersonajeGrande extends estadoDelPersonajeJugable{

	
	public PersonajeGrande(personajeJugable personajejugable) {
		super(personajejugable);
		altoDelEstado = 64;
        anchoDelEstado = personajejugable.getAncho();
		personajejugable.setSprite(personajejugable.getFabricaSprite().getPersonajeJugableSuperOrientacionAderecha());
		miPersonajeJugable.setAlto(altoDelEstado);
	}

	public void tirarBolaDeFuego() {
		
	}

	public void visitarEstrella(Estrella estrella,DireccionColision direccion) {
		estadoDelPersonajeJugable nuevoEstadoDelPersonaje = new PersonajeEstrella(miPersonajeJugable, this);
		reajustarPosXYParaNuevoEstado(nuevoEstadoDelPersonaje);
		miPersonajeJugable.setEstadoDelPersonaje(nuevoEstadoDelPersonaje);
		miPersonajeJugable.AgregarPuntos(30);
		estrella.desaparecePowerUp();
	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		estadoDelPersonajeJugable nuevoEstadoDelPersonaje = new PersonajeFuego(miPersonajeJugable, miPersonajeJugable.getFabricaEntidades());
		reajustarPosXYParaNuevoEstado(nuevoEstadoDelPersonaje);
		miPersonajeJugable.setEstadoDelPersonaje(nuevoEstadoDelPersonaje);
		miPersonajeJugable.AgregarPuntos(30);
		flordefuego.desaparecePowerUp();
	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {
		miPersonajeJugable.AgregarPuntos(50);
		hongo.desaparecePowerUp();

	}

	public void visitarHongoDeVida(HongoDeVida hongodevida, DireccionColision direccion) {
		miPersonajeJugable.AumentarUnaVidaDelPersonajeJugable();
		miPersonajeJugable.AgregarPuntos(100);
		hongodevida.desaparecePowerUp();

	}

	public void visitarMoneda(Moneda moneda, DireccionColision direccion) {
		miPersonajeJugable.AgregarPuntos(5);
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
				if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadVertical()<=0)
					bloquedepregunta.pasarASolido(); //suelta el powerup y pasa a solido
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
				if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadVertical()<=0)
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
				miPersonajeJugable.AgregarPuntos(-15);
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				break;
			}
		}		
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:	{
				miPersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(miPersonajeJugable));
				break; 
			}
				
			case ARRIBA:{			
				buzzybeetle.recibirUnGolpe();	
				if(buzzybeetle.getEstado().DebeMorir())
					miPersonajeJugable.AgregarPuntos(90);
				break;
			}
		
		}
		
	}

	public void visitarGoomba(Goomba goomba, DireccionColision direccion) {
		
		switch(direccion) {
		
			case IZQUIERDA:	
			case DERECHA:
			case ABAJO:{		
				miPersonajeJugable.AgregarPuntos(-30);
				miPersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(miPersonajeJugable));
				break;
			}
			
			case ARRIBA:{				
				goomba.morir();
				miPersonajeJugable.AgregarPuntos(60);
				break;
			}
		}
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa, DireccionColision direccion) {
		
		switch(direccion) {
		
			case IZQUIERDA:	
			case DERECHA:
			case ABAJO:{		
				miPersonajeJugable.AgregarPuntos(-45);
				miPersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(miPersonajeJugable));
				break;	
			}
				
			case ARRIBA:{
				koopatroopa.recibirUnGolpe();
				if(koopatroopa.getEstado().DebeMorir())
					miPersonajeJugable.AgregarPuntos(90);
				break;
			}	
		}
	}

	public void visitarLakitu(Lakitu lakitu, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:		
			case DERECHA:		
			case ABAJO:	{			
				miPersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(miPersonajeJugable));
				break;
			}
				
			case ARRIBA:{
				lakitu.morir();
				miPersonajeJugable.AgregarPuntos(60);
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
				miPersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(miPersonajeJugable));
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
				miPersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(miPersonajeJugable));
				break;
			}
		}	
	}
		
	public void cambiarAnimacionMovimiento() {
		Sprite sprite = miPersonajeJugable.getSprite();
		
		if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() == 0) {
			if(miPersonajeJugable.getOrientacion() == 1) {
				sprite = miPersonajeJugable.getFabricaSprite().getPersonajeJugableSuperOrientacionAderecha();
			} else {
				sprite = miPersonajeJugable.getFabricaSprite().getPersonajeJugableSuperOrientacionAizquierda();
			}	
	    }	
		
	    if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() < 0) {
	         sprite = miPersonajeJugable.getFabricaSprite().getPersonajeJugableSuperCorriendoAizquierda();//se mueve
	         miPersonajeJugable.setOrientacion(0);		     
	    }	
	    
	    if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() > 0) {
	         sprite = miPersonajeJugable.getFabricaSprite().getPersonajeJugableSuperCorriendoAderecha();//se mueve
	         miPersonajeJugable.setOrientacion(1);	         
	    }	
	    
	    miPersonajeJugable.setSprite(sprite);
	}


}
