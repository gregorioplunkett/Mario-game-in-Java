package Estados;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Entidades.*;
import Fabricas.Sprite;
import Plataformas.*;
import PowerUps.*;


public class PersonajePequeño extends estadoDelPersonajeJugable{
	
	
	public PersonajePequeño(personajeJugable personajeJugable) {
		super(personajeJugable);
		altoDelEstado = 32;
        anchoDelEstado = personajeJugable.getAncho();
		miPersonajeJugable.setAlto(altoDelEstado); 
	}	
	
	public void tirarBolaDeFuego() {
		
	}

	public void visitarEstrella(Estrella estrella,DireccionColision direccion) {
		
		estadoDelPersonajeJugable nuevoEstadoDelPersonaje = new PersonajeEstrella(miPersonajeJugable, this);
		reajustarPosXYParaNuevoEstado(nuevoEstadoDelPersonaje);
		miPersonajeJugable.setEstadoDelPersonaje(nuevoEstadoDelPersonaje);
		miPersonajeJugable.AgregarPuntos(20);
		estrella.desaparecePowerUp();
	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		estadoDelPersonajeJugable nuevoEstadoDelPersonaje = new PersonajeFuego(miPersonajeJugable, miPersonajeJugable.getFabricaEntidades());
		reajustarPosXYParaNuevoEstado(nuevoEstadoDelPersonaje);
		miPersonajeJugable.setEstadoDelPersonaje(nuevoEstadoDelPersonaje);
		miPersonajeJugable.AgregarPuntos(5);
		flordefuego.desaparecePowerUp();
	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {
		estadoDelPersonajeJugable nuevoEstadoDelPersonaje = new PersonajeGrande(miPersonajeJugable);
		reajustarPosXYParaNuevoEstado(nuevoEstadoDelPersonaje);
		miPersonajeJugable.setEstadoDelPersonaje(nuevoEstadoDelPersonaje);
		miPersonajeJugable.AgregarPuntos(10);
		hongo.desaparecePowerUp();
	}

	public void visitarHongoDeVida(HongoDeVida hongodevida,DireccionColision direccion) {
		miPersonajeJugable.AumentarUnaVidaDelPersonajeJugable();
		miPersonajeJugable.AgregarPuntos(100);
		hongodevida.desaparecePowerUp();
	}

	public void visitarMoneda(Moneda moneda,DireccionColision direccion) {
		miPersonajeJugable.AgregarPuntos(5);
		moneda.desaparecePowerUp();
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
				if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadVertical()<=0)
					bloquedepregunta.PasarASolido();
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

	public void visitarTuberia(Tuberia tuberia,DireccionColision direccion) {
		
	}

	public void visitarVacio(Vacio vacio, DireccionColision direccion) {		
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:
				
			case ARRIBA:{
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				miPersonajeJugable.AgregarPuntos(-15);
				break;
			}
		}
		
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle,DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:				
			case DERECHA:	
			case ABAJO:{
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				miPersonajeJugable.AgregarPuntos(-15);
				break;	
			}
			
			case ARRIBA:  {
				buzzybeetle.recibirUnGolpe();
				if(buzzybeetle.getEstado().DebeMorir())
					miPersonajeJugable.AgregarPuntos(90);
				break;
			}
		}
	}

	public void visitarGoomba(Goomba goomba,DireccionColision direccion) {
		
		switch(direccion){
			case IZQUIERDA:			
			case DERECHA:
			case ABAJO:	{
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				miPersonajeJugable.AgregarPuntos(-30);
				break;	
			}
			
			case ARRIBA:{
				goomba.morir();
				miPersonajeJugable.AgregarPuntos(60);
				break;
			}
		}
		
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa,DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:{
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				miPersonajeJugable.AgregarPuntos(-45);
				break;	
			}
			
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
			case ABAJO:{
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				break;
			}
			
			case ARRIBA:{
				lakitu.morir();
				miPersonajeJugable.AgregarPuntos(60);
			}
		}
		
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant,DireccionColision direccion) {
		
		switch(direccion){
			case IZQUIERDA:
			case DERECHA:
			case ARRIBA:
			case ABAJO:	{			
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				miPersonajeJugable.AgregarPuntos(-30);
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
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				miPersonajeJugable.AgregarPuntos(-30);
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




