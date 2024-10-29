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

public class PersonajeInvencible extends estadoDelPersonajeJugable{
	private Timer tiempoDeInvencibilidad;
	
	public PersonajeInvencible(personajeJugable personajeJugableRecibido) {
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
		miPersonajeJugable.setEstadoDelPersonaje(new PersonajeEstrella(miPersonajeJugable,new PersonajePequeño(miPersonajeJugable)));
		miPersonajeJugable.AgregarPuntos(20);
		estrella.desaparecePowerUp();

	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		miPersonajeJugable.setEstadoDelPersonaje(new PersonajeFuego(miPersonajeJugable, miPersonajeJugable.getFabricaEntidades()));
		miPersonajeJugable.AgregarPuntos(5);
		flordefuego.desaparecePowerUp();
	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {
		miPersonajeJugable.setEstadoDelPersonaje(new PersonajeGrande(miPersonajeJugable));
		miPersonajeJugable.AgregarPuntos(10);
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
			case DERECHA:
			case ARRIBA:
				break;
				
			case ABAJO: {	
				if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadVertical()<=0)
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
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				miPersonajeJugable.AgregarPuntos(-15);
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
					miPersonajeJugable.AgregarPuntos(90);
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
				miPersonajeJugable.AgregarPuntos(60);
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
					miPersonajeJugable.AgregarPuntos(90);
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
				miPersonajeJugable.AgregarPuntos(60);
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
		Sprite spriteDelPersonaje = miPersonajeJugable.getSprite();
		
		if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() == 0) {
			if(miPersonajeJugable.getOrientacion() == 1) {
				spriteDelPersonaje = miPersonajeJugable.getFabricaSprite().getPersonajeJugableInvencibleOrientacionAderecha();
			} else {
				spriteDelPersonaje = miPersonajeJugable.getFabricaSprite().getPersonajeJugableInvencibleOrientacionAizquierda();
			}	
	    }
		
	    if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() < 0) {
	    	spriteDelPersonaje = miPersonajeJugable.getFabricaSprite().getPersonajeJugableInvencibleOrientacionAizquierda();	//se mueve
	    	 miPersonajeJugable.setOrientacion(0);
	    }
		
	    if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() > 0) {
	    	spriteDelPersonaje = miPersonajeJugable.getFabricaSprite().getPersonajeJugableInvencibleOrientacionAderecha();//se mueve
	         miPersonajeJugable.setOrientacion(1);        
	    }	
	    
	   miPersonajeJugable.setSprite(spriteDelPersonaje);
	    
	 }
}


