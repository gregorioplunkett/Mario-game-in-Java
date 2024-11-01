package Estados;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Entidades.*;
import Fabricas.Sprite;
import Plataformas.*;
import PowerUps.*;

public class PersonajeInvencible extends estadoDelPersonajeJugable{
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
		miPersonajeJugable.setEstadoDelPersonaje(new PersonajeEstrella(miPersonajeJugable,new PersonajePequeño(miPersonajeJugable)));
		miPersonajeJugable.AgregarPuntos(20);
		miPersonajeJugable.eliminarPowerUp(estrella);

	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		miPersonajeJugable.setEstadoDelPersonaje(new PersonajeFuego(miPersonajeJugable));
		miPersonajeJugable.AgregarPuntos(5);
		miPersonajeJugable.eliminarPowerUp(flordefuego);
	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {
		miPersonajeJugable.setEstadoDelPersonaje(new PersonajeGrande(miPersonajeJugable));
		miPersonajeJugable.AgregarPuntos(10);
		miPersonajeJugable.eliminarPowerUp(hongo);

	}

	public void visitarHongoDeVida(HongoDeVida hongodevida, DireccionColision direccion) {
		miPersonajeJugable.AumentarUnaVidaDelPersonajeJugable();
		miPersonajeJugable.AgregarPuntos(100);
		miPersonajeJugable.eliminarPowerUp(hongodevida);
	}

	public void visitarMoneda(Moneda moneda, DireccionColision direccion) {
		miPersonajeJugable.AgregarPuntos(5);
		miPersonajeJugable.eliminarPowerUp(moneda);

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
			case ABAJO :{
				if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadVertical()<=0) {
					if(!bloquedepregunta.fueGolpeado()) {
						bloquedepregunta.pasarASolido();
					}
				}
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
				if(buzzybeetle.estaVivo()==false) {
					miPersonajeJugable.AgregarPuntos(90);
					miPersonajeJugable.eliminarEnemigo(buzzybeetle);
				}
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
				miPersonajeJugable.eliminarEnemigo(goomba);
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
				if(koopatroopa.estaVivo()==false) {
					miPersonajeJugable.AgregarPuntos(90);
					miPersonajeJugable.eliminarEnemigo(koopatroopa);
				}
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
				miPersonajeJugable.eliminarEnemigo(lakitu);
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
		Sprite sprite = miPersonajeJugable.getSprite();
		
		
		if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() == 0) {
				if(miPersonajeJugable.getOrientacion() == 1) {
					sprite = miPersonajeJugable.getFabricaSprite().getPersonajeJugablePequeñoOrientacionDerecha();
				} else {
					sprite = miPersonajeJugable.getFabricaSprite().getPersonajeJugablePequeñoOrientacionIzquierda();
				}	
	    }
		
	    if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() < 0) {
	         sprite = miPersonajeJugable.getFabricaSprite().getPersonajeJugableCorriendoAIzquierda();//se mueve
	         miPersonajeJugable.setOrientacion(0);		     
	    }
		
	    if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() > 0) {
	         sprite = miPersonajeJugable.getFabricaSprite().getPersonajeJugableCorriendoAderecha();//se mueve
	         miPersonajeJugable.setOrientacion(1);        
	    }
		
	    miPersonajeJugable.setSprite(sprite);
	    miPersonajeJugable.setAlto(32);


	}
}


