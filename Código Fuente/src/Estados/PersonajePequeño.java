package Estados;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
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


public class PersonajePequeño extends EstadoPersonaje{
	
	
	public PersonajePequeño(PersonajeJugable personajeJugable) {
		super(personajeJugable);
		altoDelEstado = 32;
        anchoDelEstado = personajeJugable.getAncho();
		PersonajeJugable.setAlto(altoDelEstado);
	}	
	
	public void tirarBolaDeFuego() {
		
	}

	public void visitarEstrella(Estrella estrella,DireccionColision direccion) {
		System.out.println("posY antes de estrella:"+this.PersonajeJugable.getY());
		EstadoPersonaje nuevoEstadoDelPersonaje = new PersonajeEstrella(PersonajeJugable, this);
		reajustarPosXYParaNuevoEstado(nuevoEstadoDelPersonaje);
		PersonajeJugable.setEstadoDelPersonaje(nuevoEstadoDelPersonaje);
//		PersonajeJugable.setPosY(PersonajeJugable.getY()-32);
		PersonajeJugable.AgregarPuntos(20);
		estrella.desaparecePowerUp();
	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		EstadoPersonaje nuevoEstadoDelPersonaje = new PersonajeFuego(PersonajeJugable, PersonajeJugable.getFabricaEntidades());
		reajustarPosXYParaNuevoEstado(nuevoEstadoDelPersonaje);
		PersonajeJugable.setEstadoDelPersonaje(nuevoEstadoDelPersonaje);
	//	PersonajeJugable.setPosY(PersonajeJugable.getY()-32);//provisorio
		PersonajeJugable.AgregarPuntos(5);
		flordefuego.desaparecePowerUp();
	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {
		EstadoPersonaje nuevoEstadoDelPersonaje = new PersonajeGrande(PersonajeJugable);
		reajustarPosXYParaNuevoEstado(nuevoEstadoDelPersonaje);
		PersonajeJugable.setEstadoDelPersonaje(nuevoEstadoDelPersonaje);
	//	PersonajeJugable.setPosY(PersonajeJugable.getY());//provisorio
		PersonajeJugable.AgregarPuntos(10);
		hongo.desaparecePowerUp();
	}

	public void visitarHongoDeVida(HongoDeVida hongodevida,DireccionColision direccion) {
		PersonajeJugable.AumentarUnaVidaDelPersonajeJugable();
		PersonajeJugable.AgregarPuntos(100);
		hongodevida.desaparecePowerUp();
	}

	public void visitarMoneda(Moneda moneda,DireccionColision direccion) {
		PersonajeJugable.AgregarPuntos(5);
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
				if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadVertical()<=0)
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
				PersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				PersonajeJugable.AgregarPuntos(-15);
				break;
			}
		}
		
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle,DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:				
			case DERECHA:	
			case ABAJO:{
				PersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				PersonajeJugable.AgregarPuntos(-15);
				break;	
			}
			
			case ARRIBA:  {
				buzzybeetle.recibirUnGolpe();
				if(buzzybeetle.getEstado().DebeMorir())
					PersonajeJugable.AgregarPuntos(90);
				break;
			}
		}
	}

	public void visitarGoomba(Goomba goomba,DireccionColision direccion) {
		
		switch(direccion){
			case IZQUIERDA:			
			case DERECHA:
			case ABAJO:	{
				PersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				PersonajeJugable.AgregarPuntos(-30);
				break;	
			}
			
			case ARRIBA:{
				goomba.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
			}
		}
		
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa,DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:{
				PersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				PersonajeJugable.AgregarPuntos(-45);
				break;	
			}
			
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
			case ABAJO:{
				PersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				break;
			}
			
			case ARRIBA:{
				lakitu.morir();
				PersonajeJugable.AgregarPuntos(60);
			}
		}
		
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant,DireccionColision direccion) {
		
		switch(direccion){
			case IZQUIERDA:
			case DERECHA:
			case ARRIBA:
			case ABAJO:	{			
				PersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				PersonajeJugable.AgregarPuntos(-30);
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
				PersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				PersonajeJugable.AgregarPuntos(-30);
				break;
			}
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

	}
	
	


}




