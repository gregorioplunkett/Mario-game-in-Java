package Estados;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Entidades.*;
import Fabricas.Sprite;
import Plataformas.*;
import PowerUps.*;


public class PersonajePequeño extends EstadoDelPersonajeJugable{
	
	
	public PersonajePequeño(PersonajeJugable personajeJugable) {
		super(personajeJugable);
		altoDelEstado = 32;
        anchoDelEstado = personajeJugable.getAncho();
		miPersonajeJugable.setAlto(altoDelEstado); 
		
	}	
	 
	public void tirarBolaDeFuego() {
		
	} 

	public void visitarEstrella(Estrella estrella,DireccionColision direccion) {
		EstadoDelPersonajeJugable nuevoEstadoDelPersonaje = new PersonajeEstrella(miPersonajeJugable, this);
		reajustarPosXYParaNuevoEstado(nuevoEstadoDelPersonaje);
		miPersonajeJugable.setEstadoDelPersonaje(nuevoEstadoDelPersonaje);
		miPersonajeJugable.agregarPuntos(20);
		miPersonajeJugable.eliminarPowerUp(estrella); 
	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		EstadoDelPersonajeJugable nuevoEstadoDelPersonaje = new PersonajeFuego(miPersonajeJugable);
		reajustarPosXYParaNuevoEstado(nuevoEstadoDelPersonaje);
		miPersonajeJugable.setEstadoDelPersonaje(nuevoEstadoDelPersonaje);
		miPersonajeJugable.agregarPuntos(5);
		miPersonajeJugable.eliminarPowerUp(flordefuego);
	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {
		EstadoDelPersonajeJugable nuevoEstadoDelPersonaje = new PersonajeGrande(miPersonajeJugable);
		reajustarPosXYParaNuevoEstado(nuevoEstadoDelPersonaje);
		miPersonajeJugable.setEstadoDelPersonaje(nuevoEstadoDelPersonaje);
		miPersonajeJugable.agregarPuntos(10);
		miPersonajeJugable.eliminarPowerUp(hongo);
	}

	public void visitarHongoDeVida(HongoDeVida hongodevida,DireccionColision direccion) {
		miPersonajeJugable.AumentarUnaVidaDelPersonajeJugable();
		miPersonajeJugable.agregarPuntos(100);
		miPersonajeJugable.eliminarPowerUp(hongodevida);
	}

	public void visitarMoneda(Moneda moneda,DireccionColision direccion) {
		miPersonajeJugable.agregarPuntos(5);
		miPersonajeJugable.acumularMonedas();
		miPersonajeJugable.eliminarPowerUp(moneda);
	}
	
	public void visitarBandera(Bandera bandera,DireccionColision direccion) {
		//avanzarAlSiguienteNivel()
		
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

	public void visitarTuberia(Tuberia tuberia,DireccionColision direccion) {
		
	}

	public void visitarVacio(Vacio vacio, DireccionColision direccion) {		
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:
			case ARRIBA:{
				miPersonajeJugable.agregarPuntos(-15);
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				break;
			}
		}
		
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle,DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:				
			case DERECHA:	
				
			case ABAJO:{
				miPersonajeJugable.agregarPuntos(-15);
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				
				break;	
			}
			
			case ARRIBA:  {
				buzzybeetle.recibirUnGolpe();
				if(buzzybeetle.estaVivo() == false) {
					miPersonajeJugable.agregarPuntos(90);
					miPersonajeJugable.eliminarEnemigo(buzzybeetle);
				}
				break;
			}
		}
	}

	public void visitarGoomba(Goomba goomba,DireccionColision direccion) {
		
		switch(direccion){
			case IZQUIERDA:			
			case DERECHA:
			case ABAJO:	{
				miPersonajeJugable.agregarPuntos(-30);
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				break;	
			}
			
			case ARRIBA:{
				goomba.morir();
				miPersonajeJugable.agregarPuntos(60);
				miPersonajeJugable.eliminarEnemigo(goomba);
				break;
			}
		}
		
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa,DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:{
				miPersonajeJugable.agregarPuntos(-45);
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				
				break;	
			}
			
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
			case ABAJO:{
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				break;
			}
			
			case ARRIBA:{
				lakitu.morir();
				miPersonajeJugable.agregarPuntos(60);
				miPersonajeJugable.eliminarEnemigo(lakitu);
			}
		}
		
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant,DireccionColision direccion) {
		
		switch(direccion){
			case IZQUIERDA:
			case DERECHA:
			case ARRIBA:
			case ABAJO:	{			
				miPersonajeJugable.agregarPuntos(-30);
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				break;
			}
		}
		
	}

	public void visitarSpiny(Spiny spiny,DireccionColision direccion) {
		
		switch(direccion){
			case IZQUIERDA:
			case DERECHA:
			case ARRIBA:
			case ABAJO:{				
				miPersonajeJugable.agregarPuntos(-30);
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				
				break;
			}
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

	}

}




