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

public class PersonajeEstrella extends EstadoPersonaje{
	    
    private EstadoPersonaje miEstadoAnterior;
    private Timer tiempoDeLanzamiento;
    private Timer tiempoDeInvencibilidad;
    
    public PersonajeEstrella(PersonajeJugable personajeJugableRecibido, EstadoPersonaje estadoAnteriorRecibido) {
        super(personajeJugableRecibido);
        this.miEstadoAnterior = estadoAnteriorRecibido;
        
        personajeJugableRecibido.setSprite(personajeJugableRecibido.getFabricaSprite().getPersonajeJugableInvencibleOrientacionAderecha());
        personajeJugableRecibido.setInvencible(true);

        tiempoDeLanzamiento = new Timer(3000, new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
                if (personajeJugableRecibido.esInvencible()) { 
                    personajeJugableRecibido.setEstadoDelPersonaje(miEstadoAnterior);
                    personajeJugableRecibido.setInvencible(false);
                }
            }
        }); 
        tiempoDeLanzamiento.start();
        
        tiempoDeInvencibilidad = new Timer(2000, new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		personajeJugableRecibido.setEstadoDelPersonaje(new PersonajeInvencible(personajeJugableRecibido));
            }
        }); 
        tiempoDeInvencibilidad.start();
        
        personajeJugableRecibido.setEstadoDelPersonaje(miEstadoAnterior);
    }

	public void tirarBolaDeFuego() {
		
	}
	
	public void visitarEstrella(Estrella estrella,DireccionColision direccion) {
		PersonajeJugable.AgregarPuntos(35);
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
				
			case ABAJO: 
				if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadVertical()<=0)
					bloquedepregunta.PasarASolido(); //suelta el powerup y pasa a solido
				break;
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
				
				break;
				
			case DERECHA:
				
				break;
				
			case ARRIBA:
				PersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				PersonajeJugable.AgregarPuntos(-15);
				break;
				 				 
			case ABAJO: 
				
				break;	
		}		
	}
																							
	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:{		
				buzzybeetle.morir();	
				PersonajeJugable.AgregarPuntos(30);
				break;
			}
			
			case DERECHA:{
				buzzybeetle.morir();	
				PersonajeJugable.AgregarPuntos(30);
				break;
			}
			
			case ARRIBA:{
				buzzybeetle.morir();	
				PersonajeJugable.AgregarPuntos(30);
				break;
			}
				
			case ABAJO:{
				buzzybeetle.morir();	
				PersonajeJugable.AgregarPuntos(30);
				break;
			}
		}
	}

	public void visitarGoomba(Goomba goomba, DireccionColision direccion) {
		
		switch(direccion) {
			
			case IZQUIERDA:{
			
				goomba.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
			}
			
			case DERECHA:{
				
				goomba.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
			}	
				
			case ARRIBA:{
				
				goomba.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
			}
			
			case ABAJO:{
				
				goomba.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
			}
		}
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa, DireccionColision direccion) {
		
		switch(direccion) {
		
			case IZQUIERDA:{
				koopatroopa.morir();
				PersonajeJugable.AgregarPuntos(90);
				break;
			}
			
			case DERECHA:{
				koopatroopa.morir();
				PersonajeJugable.AgregarPuntos(90);
				break;
			}
				
			case ARRIBA:{
				koopatroopa.morir();
				PersonajeJugable.AgregarPuntos(90);
				break;
			}
			case ABAJO:{
				koopatroopa.morir();
				PersonajeJugable.AgregarPuntos(90);
				break;
			}
		}
		
	}

	public void visitarLakitu(Lakitu lakitu, DireccionColision direccion) {
		
		switch(direccion) {
		
			case IZQUIERDA:{
				lakitu.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
			}
			
			case ARRIBA:{
				lakitu.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
			}
			
			case ABAJO:{
				lakitu.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
			}
			
			case DERECHA:{
				lakitu.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
			}
		}
	}

	
	public void visitarPiranhaPlant(PiranhaPlant piranhaplant, DireccionColision direccion) {
		
		switch(direccion) {
			
			case IZQUIERDA:{
				piranhaplant.morir();
				PersonajeJugable.AgregarPuntos(30);
				break;
			}
			
			case ARRIBA:{
				piranhaplant.morir();
				PersonajeJugable.AgregarPuntos(30);
				break;
			}
			
			case ABAJO:{
				piranhaplant.morir();
				PersonajeJugable.AgregarPuntos(30);
				break;
			}
			
			case DERECHA:{
				piranhaplant.morir();
				PersonajeJugable.AgregarPuntos(30);
				break;
			}
		}
	}

	public void visitarSpiny(Spiny spiny, DireccionColision direccion) {	
		
			
		switch(direccion) {
			
			case IZQUIERDA:{
				spiny.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
			}
			
			case ARRIBA:{
				spiny.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
			}
			
			case ABAJO:{
				spiny.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
			}
			
			case DERECHA:{
				spiny.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
			}
		}
		
	}
	
	
	 public void cambiarAnimacionMovimiento() {
		Sprite sprite = PersonajeJugable.getSprite();
		
		if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() == 0) {
			if(PersonajeJugable.getOrientacion() == 1) {
				sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableInvencibleOrientacionAderecha();
			} else {
				sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableInvencibleOrientacionAizquierda();
			}	
	    }
		
	    if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() < 0) {
	    	 sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableInvencibleOrientacionAizquierda();	//se mueve
	    	 PersonajeJugable.setOrientacion(0);
	    }
		
	    if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() > 0) {
	         sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableInvencibleOrientacionAderecha();//se mueve
	         PersonajeJugable.setOrientacion(1);        
	    }	
	    
	    PersonajeJugable.setSprite(sprite);
	    PersonajeJugable.setAlto(64);
	 }

}
