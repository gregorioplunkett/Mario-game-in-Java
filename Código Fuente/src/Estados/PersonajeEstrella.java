package Estados;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Entidades.BuzzyBeetle;
import Entidades.*;
import Fabricas.Sprite;
import Plataformas.*;
import PowerUps.*;

public class PersonajeEstrella extends estadoDelPersonajeJugable{
	    
    private estadoDelPersonajeJugable miEstadoAnterior;
    private Timer tiempoLanzamientoBolaDeFuego;
    
    public PersonajeEstrella(personajeJugable personajeJugableRecibido, estadoDelPersonajeJugable estadoAnteriorRecibido) {
        super(personajeJugableRecibido);
        altoDelEstado = 64;
        anchoDelEstado = personajeJugableRecibido.getAncho();
        this.miEstadoAnterior = estadoAnteriorRecibido;

        miPersonajeJugable.setAlto(altoDelEstado);

        personajeJugableRecibido.setSprite(personajeJugableRecibido.getFabricaSprite().getPersonajeJugableInvencibleOrientacionAderecha());
        personajeJugableRecibido.setEstoyEnModoEstrella(true);
        tiempoLanzamientoBolaDeFuego = new Timer(15000, new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
                if (personajeJugableRecibido.EstoyEnModoEstrella()) {
                	reajustarPosXYParaNuevoEstado(miEstadoAnterior);
                    personajeJugableRecibido.setEstadoDelPersonaje(miEstadoAnterior);
                    personajeJugableRecibido.setAncho(miEstadoAnterior.getAnchoDelEstado());
                    personajeJugableRecibido.setAlto(miEstadoAnterior.getAltoDelEstado());
                    System.out.println("posY despues de estrella:"+personajeJugableRecibido.getY());
                    personajeJugableRecibido.setEstoyEnModoEstrella(false);
                    tiempoLanzamientoBolaDeFuego.stop();
                }
            }
        }); 
        
        tiempoLanzamientoBolaDeFuego.start();
        
    }

	public void tirarBolaDeFuego() {
		
	}
	
	public void visitarEstrella(Estrella estrella ,DireccionColision direccion) {
		miPersonajeJugable.AgregarPuntos(35);
		estrella.desaparecePowerUp();
	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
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
			case DERECHA:
			case ARRIBA:
				break;
				
			case ABAJO: {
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
	}

	public void visitarTuberia(Tuberia tuberia, DireccionColision direccion) {
	}

	public void visitarVacio(Vacio vacio, DireccionColision direccion) {		
		
		switch(direccion) {
			case ABAJO:
			case IZQUIERDA:
			case DERECHA:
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
			case ARRIBA:
			case ABAJO:{
				buzzybeetle.morir();	
				miPersonajeJugable.AgregarPuntos(30);
				break;
			}
		}
	}

	public void visitarGoomba(Goomba goomba, DireccionColision direccion) {
		
		switch(direccion) {
			
			case IZQUIERDA:
			case DERECHA:
			case ARRIBA:
			case ABAJO:{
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
			case ARRIBA:
			case ABAJO:{
				koopatroopa.morir();
				miPersonajeJugable.AgregarPuntos(90);
				break;
			}
		}
		
	}

	public void visitarLakitu(Lakitu lakitu, DireccionColision direccion) {
		
		switch(direccion) {
		
			case IZQUIERDA:
			case ARRIBA:
			case ABAJO:
			case DERECHA:{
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
			case ABAJO:
			case DERECHA:{
				piranhaplant.morir();
				miPersonajeJugable.AgregarPuntos(30);
				break;
			}
		}
	}

	public void visitarSpiny(Spiny spiny, DireccionColision direccion) {	
		
			
		switch(direccion) {
			
			case IZQUIERDA:
			case ARRIBA:
			case ABAJO:
			case DERECHA:{
				spiny.morir();
				miPersonajeJugable.AgregarPuntos(60);
				break;
			}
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
