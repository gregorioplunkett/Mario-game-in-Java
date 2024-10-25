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

public class PersonajeFuego extends EstadoPersonaje {
	
	BolaFuego bolafuego;
	
	public PersonajeFuego(PersonajeJugable Mario) {
		super(Mario);
		Mario.setSprite(Mario.getFabricaSprite().getPersonajeJugableFuegoOrientacionDerecha());
	}


	public void visitarEstrella(Estrella estrella,DireccionColision direccion) {
		Mario.setEstadoDelPersonaje(new PersonajeEstrella(Mario, this));
		Mario.AgregarPuntos(30);	

	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		Mario.AgregarPuntos(50);

	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {
		Mario.AgregarPuntos(50);

	}

	public void visitarHongoDeVida(HongoDeVida hongodevida, DireccionColision direccion) {
		Mario.AumentarUnaVidaDelPersonajeJugable();
		Mario.AgregarPuntos(100);

	}

	public void visitarMoneda(Moneda moneda, DireccionColision direccion) {
		Mario.AgregarPuntos(5);		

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
	//	if(Mario.ColisionBolaFuego(ladrillosolido))
	//		ladrillosolido.desaparecePlataforma();
			
	}

	public void visitarTuberia(Tuberia tuberia, DireccionColision direccion) {
	}

	public void visitarVacio(Vacio vacio, DireccionColision direccion) {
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
				
			case ARRIBA:         //FALTARIA CHEQUEAR SI COLISIONA LA BOLA DE FUEGO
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
				//FALTARIA CHEQUEAR SI COLISIONA LA BOLA DE FUEGO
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
				//FALTARIA CHEQUEAR SI COLISIONA LA BOLA DE FUEGO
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
				
			case ARRIBA:         //FALTARIA CHEQUEAR SI COLISIONA LA BOLA DE FUEGO
				lakitu.morir();
				Mario.AgregarPuntos(60);
				break;
		}
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
				
				break;
				
			case DERECHA:
				
				break;
				
			case ABAJO:
				
				break;
				
			case ARRIBA:
				Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
				break;
				
			//SI COLISIONA CON LA BOLA DE FUEGO
			//piranhaplant.morir();
			//Mario.AgregarPuntos(30);
				
		}
	}

	public void visitarSpiny(Spiny spiny,DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
				
				break;
	
			case DERECHA:
				
				break;
	
			case ABAJO:
				
				break;
	
			case ARRIBA:
				
				Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
				break;
				
			//SI COLISIONA CON LA BOLA DE FUEGO
			//spiny.morir();
			//Mario.AgregarPuntos(60);
				
		}
	}
	
	
	
	public void cambiarOrientacion() {
		Sprite sprite = Mario.getSprite();
		
		if(Mario.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() == 0) {

			//esta quieto
				
				sprite = Mario.getFabricaSprite().getPersonajeJugableFuegoOrientacionDerecha();
	    }
		
	    if(Mario.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() < 0) {

	         sprite = Mario.getFabricaSprite().getPersonajeJugableFuegoCorriendoAizquierda();
		}
		
	    if(Mario.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() > 0) {

	         sprite = Mario.getFabricaSprite().getPersonajeJugableFuegoCorriendoAderecha();//se mueve
	    }
		
	    Mario.setSprite(sprite);
		Mario.notificarObserver();
}

}
