package Estados;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Entidades.*;
import Fabricas.Sprite;
import Plataformas.*;
import PowerUps.*;

public class PersonajeEstrella extends EstadoDelPersonajeJugable{
	    
    private EstadoDelPersonajeJugable miEstadoAnterior;
    private Timer tiempoEnEstadoEstrella;
    
    public PersonajeEstrella(PersonajeJugable personajeJugableRecibido, EstadoDelPersonajeJugable estadoAnteriorRecibido) {
        super(personajeJugableRecibido);
        altoDelEstado = 64;
        anchoDelEstado = personajeJugableRecibido.getAncho();
        this.miEstadoAnterior = estadoAnteriorRecibido;

        miPersonajeJugable.setAlto(altoDelEstado);

        personajeJugableRecibido.setSprite(personajeJugableRecibido.getFabricaSprite().getPersonajeJugableInvencibleOrientacionAderecha());
        personajeJugableRecibido.setEstoyEnModoEstrella(true);
        tiempoEnEstadoEstrella = new Timer(15000, new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
                if (personajeJugableRecibido.estoyEnModoEstrella()) {
                	volverAEstadoAnterior(personajeJugableRecibido);
                } 
            } 
        }); 
        
        tiempoEnEstadoEstrella.start();
        
    }

    private void volverAEstadoAnterior(PersonajeJugable personajeJugableRecibido) {
    	reajustarPosXYParaNuevoEstado(miEstadoAnterior);
        personajeJugableRecibido.setEstadoDelPersonaje(miEstadoAnterior);
        personajeJugableRecibido.setAncho(miEstadoAnterior.getAnchoDelEstado());
        personajeJugableRecibido.setAlto(miEstadoAnterior.getAltoDelEstado());
        personajeJugableRecibido.getJuego().getReproductorSonido().SonidoPierdePowerUp();
        personajeJugableRecibido.setEstoyEnModoEstrella(false);
        tiempoEnEstadoEstrella.stop();
    }
    
	public void tirarBolaDeFuego() {
		
	}
	
	public void visitarEstrella(Estrella estrella ,DireccionColision direccion) {
		miPersonajeJugable.agregarPuntos(35);
		miPersonajeJugable.eliminarPowerUp(estrella);
	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		miPersonajeJugable.agregarPuntos(30);
		miPersonajeJugable.eliminarPowerUp(flordefuego);
	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {
		miPersonajeJugable.agregarPuntos(50);
		miPersonajeJugable.eliminarPowerUp(hongo);
	}

	public void visitarHongoDeVida(HongoDeVida hongodevida, DireccionColision direccion) {
		miPersonajeJugable.AumentarUnaVidaDelPersonajeJugable();
		miPersonajeJugable.agregarPuntos(100);
		miPersonajeJugable.eliminarPowerUp(hongodevida);
	}

	public void visitarMoneda(Moneda moneda, DireccionColision direccion) {
		miPersonajeJugable.agregarPuntos(5);
		miPersonajeJugable.acumularMonedas();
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
					if(!bloquedepregunta.fueGolpeadoBloqueDePregunta()) {
						miPersonajeJugable.getJuego().getReproductorSonido().SonidoBloqueSueltaPowerUp();
						bloquedepregunta.pasarABloqueSolido();
					}
					else {
						miPersonajeJugable.getJuego().getReproductorSonido().SonidoBloqueSolido();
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
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ARRIBA:
				break;
			case ABAJO :{
				if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadVertical()<=0) {
					miPersonajeJugable.getJuego().getReproductorSonido().SonidoBloqueSolido();
				}
				break;
			}
		}	
	}

	public void visitarTuberia(Tuberia tuberia, DireccionColision direccion) {
	}

	public void visitarVacio(Vacio vacio, DireccionColision direccion) {		
		
		switch(direccion) {
			case ABAJO:
			case IZQUIERDA:
			case DERECHA:
			case ARRIBA:{
				tiempoEnEstadoEstrella.stop();
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				miPersonajeJugable.agregarPuntos(-15);
				break;
			}		
		}		
	}
																							
	public void visitarBuzzyBeetle(BuzzyBeetle buzzyBeetle, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ARRIBA:
			case ABAJO:{
				buzzyBeetle.morir();	
				miPersonajeJugable.agregarPuntos(30);
				miPersonajeJugable.eliminarEnemigo(buzzyBeetle);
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
				miPersonajeJugable.agregarPuntos(60);
				miPersonajeJugable.eliminarEnemigo(goomba);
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
				miPersonajeJugable.agregarPuntos(90);
				miPersonajeJugable.eliminarEnemigo(koopatroopa);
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
				miPersonajeJugable.agregarPuntos(60);
				miPersonajeJugable.eliminarEnemigo(lakitu);
				break;
			}
		}
	}

	
	public void visitarPiranhaPlant(PiranhaPlant piranhaPlant, DireccionColision direccion) {
		switch(direccion) {
		 
		case IZQUIERDA:
		case ARRIBA:
		case ABAJO:
		case DERECHA:{
			piranhaPlant.morir();
			miPersonajeJugable.agregarPuntos(60);
			miPersonajeJugable.eliminarEnemigo(piranhaPlant);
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
				miPersonajeJugable.agregarPuntos(60);
				miPersonajeJugable.eliminarEnemigo(spiny);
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
