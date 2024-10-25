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

public class PersonajeGrande extends EstadoPersonaje{

	
	public PersonajeGrande(PersonajeJugable Mario) {
		super(Mario);
		Mario.setSprite(Mario.getFabricaSprite().getPersonajeJugableSuperOrientacionAderecha());
	}


	public void visitarEstrella(Estrella estrella,DireccionColision direccion) {
		Mario.setEstadoDelPersonaje(new PersonajeEstrella(Mario, this));
		Mario.AgregarPuntos(30);
		estrella.desaparecePowerUp();
	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		Mario.setEstadoDelPersonaje(new PersonajeFuego(Mario));
		Mario.AgregarPuntos(30);
		flordefuego.desaparecePowerUp();
	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {
		Mario.AgregarPuntos(50);
		hongo.desaparecePowerUp();

	}

	public void visitarHongoDeVida(HongoDeVida hongodevida, DireccionColision direccion) {
		Mario.AumentarUnaVidaDelPersonajeJugable();
		Mario.AgregarPuntos(100);
		hongodevida.desaparecePowerUp();

	}

	public void visitarMoneda(Moneda moneda, DireccionColision direccion) {
		Mario.AgregarPuntos(5);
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
		
		switch(direccion) {
			case IZQUIERDA:
				
				break;
				
			case DERECHA:
				
				break;
				
			case ARRIBA:
				
				break;
				
			case ABAJO: 
				ladrillosolido.desaparecePlataforma();
				//ladrillosolido.Destruirse();
				break;
				
		}

	}

	public void visitarTuberia(Tuberia tuberia, DireccionColision direccion) {
	}

	public void visitarVacio(Vacio vacio,DireccionColision direccion) {
		Mario.CaerAlVacio();
		Mario.PerderUnaVidaDelPersonajeJugable();
		Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
		Mario.AgregarPuntos(-15);
		Mario.setPosX(50);
		Mario.setPosY(557);
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
				
				Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
				break;
				
			case DERECHA:
				
				Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
				break;
				
			case ABAJO:
				
				break;
				
			case ARRIBA:
				
				if(buzzybeetle.getVidasBB()==2)         //SI LA COLISION ES CON LA BOLA DE FUEGO MUERE DE UNA
					buzzybeetle.PerderUnaVida();
				else if (buzzybeetle.getVidasBB()==1) {
					buzzybeetle.morir(); 
					Mario.AgregarPuntos(30);
				}
				break;
		
		}
		
	}

	public void visitarGoomba(Goomba goomba, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
				
				Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
				break;
				
			case DERECHA:
				
				Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
				break;
				
			case ABAJO:
				
				break;
				
			case ARRIBA:
				
				goomba.morir();
				Mario.AgregarPuntos(60);
				break;
		}
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
				
				Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
				break;
				
			case DERECHA:
				
				Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
				break;
				
			case ABAJO:
				
				break;
				
			case ARRIBA:
				if(koopatroopa.getVidasKT()==2)
					koopatroopa.PerderUnaVida();
				else if (koopatroopa.getVidasKT()==1) {
					koopatroopa.morir();
					Mario.AgregarPuntos(90);
				}
				break;
		}

	}

	public void visitarLakitu(Lakitu lakitu, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
				
				break;
				
			case DERECHA:
				
				break;
				
			case ABAJO:
				
				Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
				break;
				
			case ARRIBA:
				
				lakitu.morir();
				Mario.AgregarPuntos(60);
				break;
			
		}
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant, DireccionColision direccion) {
		
		switch(direccion) {
			
			case IZQUIERDA:
				
				break;
				
			case ARRIBA:
				
				break;
				
			case DERECHA:
				
				break;
				
			case ABAJO:
				
				Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
				break;	
			
		}
	}

	public void visitarSpiny(Spiny spiny, DireccionColision direccion) {
		switch(direccion) {
			case IZQUIERDA:
				
				Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
				break;
				
			case ARRIBA:
				
				Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
				break;
				
			case DERECHA:
				
				Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
				break;
				
			case ABAJO:
				
				break;
		}
	}
	
	
	
	
	
	public void cambiarOrientacion() {
		Sprite sprite = Mario.getSprite();
		
		if(Mario.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() == 0) {

			//esta quieto
				
				sprite = Mario.getFabricaSprite().getPersonajeJugableSuperOrientacionAderecha();
	    }
		
	    if(Mario.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() < 0) {

	         sprite = Mario.getFabricaSprite().getPersonajeJugableSuperCorriendoAizquierda();//se mueve
		}
		
	    if(Mario.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() > 0) {

	         sprite = Mario.getFabricaSprite().getPersonajeJugableSuperCorriendoAderecha();//se mueve
	    }
		
	    Mario.setSprite(sprite);
		Mario.notificarObserver();
	}





}
