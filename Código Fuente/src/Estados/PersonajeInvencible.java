package Estados;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

import ControladoraDeColisiones.ControladorDeColisiones;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeInvencible;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Entidades.*;
import Fabricas.Sprite;
import Logica.Mapa;
import Plataformas.*;
import PowerUps.*;

public class PersonajeInvencible extends EstadoDelPersonajeJugable{
	private Timer tiempoDeInvencibilidad;
	
	public PersonajeInvencible(PersonajeJugable personajeJugableRecibido) {
        super(personajeJugableRecibido);
        altoDelEstado = 32;
        anchoDelEstado = personajeJugableRecibido.getAncho(); 
        Mapa mapaActual = miPersonajeJugable.getJuego().getMapaDelJuego();
        ControladorDeColisiones controladorAnterior = this.miPersonajeJugable.getControladorDeMovimientoPersonaje().getControladorDeColisiones();
        this.miPersonajeJugable.getControladorDeMovimientoPersonaje().setControladorDeColisiones( new ControladorDeColisionesParaPersonajeInvencible(mapaActual));
		tiempoDeInvencibilidad = new Timer(3000, new ActionListener() {
    	public void actionPerformed(ActionEvent e) {
    		volverAEstadoAnterior(personajeJugableRecibido,controladorAnterior);
    		}
		});   
    tiempoDeInvencibilidad.start();
    }
	
	private void volverAEstadoAnterior(PersonajeJugable personajeJugableRecibido, ControladorDeColisiones controladorAnterior) {
		PersonajePequeño estadoPrevio = new PersonajePequeño(personajeJugableRecibido);
		reajustarPosXYParaNuevoEstado(estadoPrevio);
		personajeJugableRecibido.setSprite(personajeJugableRecibido.getFabricaSprite().getPersonajeJugablePequeñoOrientacionDerecha());
		personajeJugableRecibido.setEstadoDelPersonaje(estadoPrevio);
		personajeJugableRecibido.getControladorDeMovimientoPersonaje().setControladorDeColisiones(controladorAnterior);
		tiempoDeInvencibilidad.stop();    	
	}
	
	public void tirarBolaDeFuego() {
		
	}

	public void visitarEstrella(Estrella estrella,DireccionColision direccion) {
		
	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {

	}

	public void visitarHongoDeVida(HongoDeVida hongodevida, DireccionColision direccion) {
		miPersonajeJugable.AumentarUnaVidaDelPersonajeJugable();
		miPersonajeJugable.agregarPuntos(100);
		miPersonajeJugable.eliminarPowerUp(hongodevida);
	}

	public void visitarMoneda(Moneda moneda, DireccionColision direccion) {
		miPersonajeJugable.agregarPuntos(5);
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
			case IZQUIERDA:
			case DERECHA:
			case ABAJO: 				
			case ARRIBA:{
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				miPersonajeJugable.agregarPuntos(-15);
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
					miPersonajeJugable.agregarPuntos(90);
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
			case ABAJO:			
				break;
				
			case ARRIBA:{	
				koopatroopa.recibirUnGolpe();	
				if(koopatroopa.estaVivo()==false) {
					miPersonajeJugable.agregarPuntos(90);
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
				miPersonajeJugable.agregarPuntos(60);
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
	         sprite = miPersonajeJugable.getFabricaSprite().getPersonajeJugableCorriendoAIzquierda();
	         miPersonajeJugable.setOrientacion(0);		     
	    }
		
	    if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() > 0) {
	         sprite = miPersonajeJugable.getFabricaSprite().getPersonajeJugableCorriendoAderecha();
	         miPersonajeJugable.setOrientacion(1);        
	    }
		
	    miPersonajeJugable.setSprite(sprite);
	    miPersonajeJugable.setAlto(32);


	}
}


