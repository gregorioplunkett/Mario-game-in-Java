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
	
	public PersonajeFuego(PersonajeJugable personajejugable) {
		super(personajejugable);
		personajejugable.setSprite(personajejugable.getFabricaSprite().getPersonajeJugableFuegoOrientacionDerecha());
	}


	public void visitarEstrella(Estrella estrella,DireccionColision direccion) {
		personajejugable.setEstadoDelPersonaje(new PersonajeEstrella(personajejugable, this));
		personajejugable.AgregarPuntos(30);	

	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		personajejugable.AgregarPuntos(50);

	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {
		personajejugable.AgregarPuntos(50);

	}

	public void visitarHongoDeVida(HongoDeVida hongodevida, DireccionColision direccion) {
		personajejugable.AumentarUnaVidaDelPersonajeJugable();
		personajejugable.AgregarPuntos(100);

	}

	public void visitarMoneda(Moneda moneda, DireccionColision direccion) {
		personajejugable.AgregarPuntos(5);		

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
	//	if(personajejugable.ColisionBolaFuego(ladrillosolido))
	//		ladrillosolido.desaparecePlataforma();
			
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
				personajejugable.PerderUnaVidaDelPersonajeJugable();
				personajejugable.AgregarPuntos(-15);
				break;
				 				 
			case ABAJO: 
				
				break;	
		}		
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
				
				personajejugable.setEstadoDelPersonaje(new PersonajePequeño(personajejugable));
				break;
				
			case DERECHA:
				
				personajejugable.setEstadoDelPersonaje(new PersonajePequeño(personajejugable));
				break;
				
			case ABAJO:
				
				break;
				
			case ARRIBA:         //FALTARIA CHEQUEAR SI COLISIONA LA BOLA DE FUEGO
				if(buzzybeetle.getVidasBB()==2)         //SI LA COLISION ES CON LA BOLA DE FUEGO MUERE DE UNA
					buzzybeetle.PerderUnaVida();
				else if (buzzybeetle.getVidasBB()==1) {
					buzzybeetle.morir(); 
					personajejugable.AgregarPuntos(30);
				}
				break;
		}
	}

	public void visitarGoomba(Goomba goomba, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
				
				personajejugable.setEstadoDelPersonaje(new PersonajePequeño(personajejugable));
				break;
				
			case DERECHA:
				
				personajejugable.setEstadoDelPersonaje(new PersonajePequeño(personajejugable));
				break;
				
			case ABAJO:
				
				break;	
				
			case ARRIBA:  
				//FALTARIA CHEQUEAR SI COLISIONA LA BOLA DE FUEGO
				goomba.morir();
				personajejugable.AgregarPuntos(60);
				break;
		}
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
				
				personajejugable.setEstadoDelPersonaje(new PersonajePequeño(personajejugable));
				break;
				
			case DERECHA:
				
				personajejugable.setEstadoDelPersonaje(new PersonajePequeño(personajejugable));
				break;
				
			case ABAJO:
				
				break;
				
			case ARRIBA:  
				//FALTARIA CHEQUEAR SI COLISIONA LA BOLA DE FUEGO
				if(koopatroopa.getVidasKT()==2)
					koopatroopa.PerderUnaVida();
				else if (koopatroopa.getVidasKT()==1) {
					koopatroopa.morir();
					personajejugable.AgregarPuntos(90);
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
				
				personajejugable.setEstadoDelPersonaje(new PersonajePequeño(personajejugable));
				break;
				
			case ARRIBA:         //FALTARIA CHEQUEAR SI COLISIONA LA BOLA DE FUEGO
				lakitu.morir();
				personajejugable.AgregarPuntos(60);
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
				personajejugable.setEstadoDelPersonaje(new PersonajePequeño(personajejugable));
				break;
				
			//SI COLISIONA CON LA BOLA DE FUEGO
			//piranhaplant.morir();
			//personajejugable.AgregarPuntos(30);
				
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
				
				personajejugable.setEstadoDelPersonaje(new PersonajePequeño(personajejugable));
				break;
				
			//SI COLISIONA CON LA BOLA DE FUEGO
			//spiny.morir();
			//personajejugable.AgregarPuntos(60);
				
		}
	}
	
	
	
	public void cambiarOrientacion() {
		Sprite sprite = personajejugable.getSprite();
		
		if(personajejugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() == 0) {

			//esta quieto
				
				sprite = personajejugable.getFabricaSprite().getPersonajeJugableFuegoOrientacionDerecha();
	    }
		
	    if(personajejugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() < 0) {

	         sprite = personajejugable.getFabricaSprite().getPersonajeJugableFuegoCorriendoAizquierda();
		}
		
	    if(personajejugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() > 0) {

	         sprite = personajejugable.getFabricaSprite().getPersonajeJugableFuegoCorriendoAderecha();//se mueve
	    }
		
	    personajejugable.setSprite(sprite);
	    personajejugable.setAlto(64);
		personajejugable.notificarObserver();
}

}
