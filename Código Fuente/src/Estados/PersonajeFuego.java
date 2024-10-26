package Estados;

import Entidades.BolaDeFuego;
import Entidades.BuzzyBeetle;
import Entidades.Enemigo;
import Entidades.Goomba;
import Entidades.KoopaTroopa;
import Entidades.Lakitu;
import Entidades.PersonajeJugable;
import Entidades.PiranhaPlant;
import Entidades.Spiny;
import Fabricas.FabricaDeEntidad;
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

public class PersonajeFuego extends EstadoPersonaje {
	
	private FabricaDeEntidad fabricaBolasDeFuego;
	
	public PersonajeFuego(PersonajeJugable personajejugable, FabricaDeEntidad fabricaRecibida) {
		super(personajejugable);
		personajejugable.setSprite(personajejugable.getFabricaSprite().getPersonajeJugableFuegoOrientacionDerecha());
		fabricaBolasDeFuego = fabricaRecibida;
		tirarBolaDeFuego();
	}

	private void tirarBolaDeFuego() {
		BolaDeFuego bolaDeFuegoCreada = fabricaBolasDeFuego.getBolaDeFuego(PersonajeJugable.getX() + 20, PersonajeJugable.getY());
		fabricaBolasDeFuego.getMapa().agregarBolaDeFuego(bolaDeFuegoCreada);
		bolaDeFuegoCreada.getMovimientoBolaDeFuego().mover();
		bolaDeFuegoCreada.getMovimientoBolaDeFuego().setVelocidadHorizontal(200);
        //SpinyCreado.getControladorDeMovimientoEnemigo().aplicarGravedad();
        
	}

	public void visitarEstrella(Estrella estrella,DireccionColision direccion) {
		PersonajeJugable.setEstadoDelPersonaje(new PersonajeEstrella(PersonajeJugable, this));
		PersonajeJugable.AgregarPuntos(30);	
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
			case DERECHA:	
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
	//	if(personajejugable.ColisionBolaFuego(ladrillosolido))
	//		ladrillosolido.desaparecePlataforma();
			
	}

	public void visitarTuberia(Tuberia tuberia, DireccionColision direccion) {
	}

	public void visitarVacio(Vacio vacio, DireccionColision direccion) {		
		switch(direccion) {
			case IZQUIERDA:		
			case DERECHA:
			case ABAJO: 
				break;
			case ARRIBA:
				PersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				PersonajeJugable.AgregarPuntos(-15);
				break;
		}		
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:				
				PersonajeJugable.setEstadoDelPersonaje(new PersonajePequeño(PersonajeJugable));
				break;
			case ARRIBA:         //FALTARIA CHEQUEAR SI COLISIONA LA BOLA DE FUEGO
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
			case ABAJO:	
				PersonajeJugable.setEstadoDelPersonaje(new PersonajePequeño(PersonajeJugable));
				break;
			case ARRIBA:  
				//FALTARIA CHEQUEAR SI COLISIONA LA BOLA DE FUEGO
				goomba.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
		}
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:	
				PersonajeJugable.setEstadoDelPersonaje(new PersonajePequeño(PersonajeJugable));
				break;
				
			case ARRIBA:  
				//FALTARIA CHEQUEAR SI COLISIONA LA BOLA DE FUEGO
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
			case DERECHA:
			case ABAJO:
				
				PersonajeJugable.setEstadoDelPersonaje(new PersonajePequeño(PersonajeJugable));
				break;
				
			case ARRIBA:         //FALTARIA CHEQUEAR SI COLISIONA LA BOLA DE FUEGO
				lakitu.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
		}
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:				
			case ARRIBA:
				PersonajeJugable.setEstadoDelPersonaje(new PersonajePequeño(PersonajeJugable));
				break;
				
			//SI COLISIONA CON LA BOLA DE FUEGO case APARTE
			//piranhaplant.morir();
			//personajejugable.AgregarPuntos(30);
				
		}
	}

	public void visitarSpiny(Spiny spiny,DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:
			case ARRIBA:
				
				PersonajeJugable.setEstadoDelPersonaje(new PersonajePequeño(PersonajeJugable));
				break;
				
			//SI COLISIONA CON LA BOLA DE FUEGO
			//spiny.morir();
			//personajejugable.AgregarPuntos(60);
				
		}
	}
	

	public void cambiarAnimacionMovimiento() {
        Sprite sprite = PersonajeJugable.getSprite();

        if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() == 0) {
            if(PersonajeJugable.getOrientacion() == 1) {
                sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableFuegoOrientacionDerecha();
            } else {
                sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableFuegoOrientacionIzquierda();
            }
        }

        if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() < 0) {
            sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableFuegoCorriendoAizquierda();//se mueve
            PersonajeJugable.setOrientacion(0);
        }


        if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() > 0) {
             sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableFuegoCorriendoAderecha();//se mueve
             PersonajeJugable.setOrientacion(1);
        }

        PersonajeJugable.setSprite(sprite);
        PersonajeJugable.setAlto(32);

   }

}
