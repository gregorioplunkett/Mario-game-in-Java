package Estados;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Entidades.BuzzyBeetle;
import Entidades.Enemigo;
import Entidades.*;
import Fabricas.Sprite;
import Plataformas.*;
import PowerUps.*;

public class PersonajeInvencible extends EstadoPersonaje{
	private Timer tiempoDeInvencibilidad;
	
	public PersonajeInvencible(PersonajeJugable personajeJugableRecibido) {
		super(personajeJugableRecibido);
		
		tiempoDeInvencibilidad = new Timer(5000, new ActionListener() {
    	public void actionPerformed(ActionEvent e) {
    		personajeJugableRecibido.setSprite(personajeJugableRecibido.getFabricaSprite().getPersonajeJugablePequeñoOrientacionDerecha());
    		personajeJugableRecibido.setEstadoDelPersonaje(new PersonajePequeño(personajeJugableRecibido));
    		tiempoDeInvencibilidad.stop();    	
    		}
    }); 
		
    tiempoDeInvencibilidad.start();
    
	}
	
	public void tirarBolaDeFuego() {
		
	}

	public void visitarEstrella(Estrella estrella,DireccionColision direccion) {
		PersonajeJugable.setEstadoDelPersonaje(new PersonajeEstrella(PersonajeJugable,new PersonajePequeño(PersonajeJugable)));
		PersonajeJugable.AgregarPuntos(20);
		estrella.desaparecePowerUp();

	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		PersonajeJugable.setEstadoDelPersonaje(new PersonajeFuego(PersonajeJugable, PersonajeJugable.getFabricaEntidades()));
		PersonajeJugable.AgregarPuntos(5);
		flordefuego.desaparecePowerUp();
	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {
		PersonajeJugable.setEstadoDelPersonaje(new PersonajeGrande(PersonajeJugable));
		PersonajeJugable.AgregarPuntos(10);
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
			case DERECHA:
			case ARRIBA:
				break;
				
			case ABAJO: {	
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
				PersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				PersonajeJugable.AgregarPuntos(-15);
				break;
			}
		}		
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:
				break;
				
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
			case ABAJO:
				break;
				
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
			case ABAJO:			
				break;
				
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
			case ABAJO:				
				break;
				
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
			case DERECHA:
			case ABAJO:				
			case ARRIBA:
				break;
		}
	}

	public void visitarSpiny(Spiny spiny, DireccionColision direccion) {
		switch(direccion) {		
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:				
			case ARRIBA:
				break;
		}
	}
	
	public void cambiarAnimacionMovimiento() {
		Sprite sprite = PersonajeJugable.getSprite();
		
		if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() == 0) {
				if(PersonajeJugable.getOrientacion() == 1) {
					sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugablePequeñoOrientacionDerecha();
				} else {
					sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugablePequeñoOrientacionIzquierda();
				}	
	    }
		
	    if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() < 0) {
	         sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableCorriendoAIzquierda();//se mueve
	         PersonajeJugable.setOrientacion(0);		     
	    }
		
	    if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() > 0) {
	         sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableCorriendoAderecha();//se mueve
	         PersonajeJugable.setOrientacion(1);        
	    }
		
	    PersonajeJugable.setSprite(sprite);
	    PersonajeJugable.setAlto(32);

	}
}


