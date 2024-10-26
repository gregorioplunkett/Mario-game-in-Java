package Estados;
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
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;


public class PersonajePequeño extends EstadoPersonaje{
	
	
	public PersonajePequeño(PersonajeJugable personajejugable) {
		super(personajejugable);
	}	

	public void visitarEstrella(Estrella estrella,DireccionColision direccion) {
		personajejugable.setEstadoDelPersonaje(new PersonajeEstrella(personajejugable, this));
		personajejugable.AgregarPuntos(20);
		estrella.desaparecePowerUp();
	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		personajejugable.setEstadoDelPersonaje(new PersonajeFuego(personajejugable));
		personajejugable.AgregarPuntos(5);
		flordefuego.desaparecePowerUp();
	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {
		personajejugable.setEstadoDelPersonaje(new PersonajeGrande(personajejugable));
		personajejugable.AgregarPuntos(10);
		hongo.desaparecePowerUp();
	}

	public void visitarHongoDeVida(HongoDeVida hongodevida,DireccionColision direccion) {
		personajejugable.AumentarUnaVidaDelPersonajeJugable();
		personajejugable.AgregarPuntos(100);
		hongodevida.desaparecePowerUp();
	}

	public void visitarMoneda(Moneda moneda,DireccionColision direccion) {
		personajejugable.AgregarPuntos(5);
		moneda.desaparecePowerUp();
	}

	public void visitarBandera(Bandera bandera,DireccionColision direccion) {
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
				
				bloquedepregunta.PasarASolido();
				break;
				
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
				
				break;
				
			case DERECHA:
				
				break;
				
			case ARRIBA:
				personajejugable.PerderUnaVidaDelPersonajeJugable();
				personajejugable.AgregarPuntos(-15);
				break;
				 				 
			case ABAJO: 
				
				break;	
				
	}
		
	
		
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle,DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
				
				personajejugable.PerderUnaVidaDelPersonajeJugable();
				personajejugable.AgregarPuntos(-15);
				break;
				
			case DERECHA:
				
				personajejugable.PerderUnaVidaDelPersonajeJugable();
				personajejugable.AgregarPuntos(-15);
				break;
				
			case ABAJO:
				
				break;
				
			case ARRIBA:  
				
				if(buzzybeetle.getVidasBB()==2)         //SI LA COLISION ES CON LA BOLA DE FUEGO MUERE DE UNA
					buzzybeetle.PerderUnaVida();
				else if (buzzybeetle.getVidasBB()==1) {
					buzzybeetle.morir(); 
					personajejugable.AgregarPuntos(30);
				}
				break;
				
		}
	}

	public void visitarGoomba(Goomba goomba,DireccionColision direccion) {
		
		switch(direccion){
			case IZQUIERDA:
				
				System.out.println( "Entro con la direccion de Izquierda GOOMBA--------");
				personajejugable.PerderUnaVidaDelPersonajeJugable();
				personajejugable.AgregarPuntos(-30);				
				break;	
				
			case DERECHA:
				
				System.out.println( "Entro con la direccion de Derecha GOOMBA--------");
				personajejugable.PerderUnaVidaDelPersonajeJugable();
				personajejugable.AgregarPuntos(-30);
				break;	
				
			case ABAJO:
				
				break;
				
			case ARRIBA:
				
				goomba.morir();
				personajejugable.AgregarPuntos(60);
				break;
				
		}
		
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa,DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
				
				System.out.println( "Entro con la direccion de Izquierda KOOPA--------");
				personajejugable.PerderUnaVidaDelPersonajeJugable();
				personajejugable.AgregarPuntos(-45);
				break;
				
			case DERECHA:
				
				System.out.println( "Entro con la direccion de Derecha KOOPA--------");
				personajejugable.PerderUnaVidaDelPersonajeJugable();
				personajejugable.AgregarPuntos(-45);
				break;
				
			case ABAJO:
				
				break;
				
			case ARRIBA:
				
				if(koopatroopa.getVidasKT()==2) {
					
					koopatroopa.PerderUnaVida();
					
				} else if (koopatroopa.getVidasKT()==1) {
					
					koopatroopa.morir();
					personajejugable.AgregarPuntos(90);
					
				}
				break;
				
		}
		
	}

	public void visitarLakitu(Lakitu lakitu, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
				
				break;
				
			case DERECHA:
				
				break;
				
			case ABAJO:

				personajejugable.PerderUnaVidaDelPersonajeJugable();
				break;
				
			case ARRIBA:
				lakitu.morir();
				personajejugable.AgregarPuntos(60);
		}
		
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant,DireccionColision direccion) {
		
		switch(direccion){
			case IZQUIERDA:
				
				break;
				
			case DERECHA:
				
				break;
				
			case ARRIBA:
				
				break;
		
			case ABAJO:
				
				personajejugable.PerderUnaVidaDelPersonajeJugable();
				personajejugable.AgregarPuntos(-30);
				break;
				
		}
		
	}

	public void visitarSpiny(Spiny spiny,DireccionColision direccion) {
		
		switch(direccion){
			case IZQUIERDA:
				
				break;
				
			case DERECHA:
				
				break;
				
			case ARRIBA:
				
				break;
				
			case ABAJO:
				
				personajejugable.PerderUnaVidaDelPersonajeJugable();
				personajejugable.AgregarPuntos(-30);
				break;
				
	    }	
		
	}

	
	
	public void cambiarOrientacion() {
		Sprite sprite = personajejugable.getSprite();
		
		if(personajejugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() == 0) {

			//esta quieto
				
				sprite = personajejugable.getFabricaSprite().getPersonajeJugablePequeñoOrientacionDerecha();
	    }
		
	    if(personajejugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() < 0) {

	         sprite = personajejugable.getFabricaSprite().getPersonajeJugableCorriendoAIzquierda();//se mueve
		}
		
	    if(personajejugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() > 0) {

	         sprite = personajejugable.getFabricaSprite().getPersonajeJugableCorriendoAderecha();//se mueve
	    }
		
	    personajejugable.setSprite(sprite);
	    personajejugable.setAlto(32);
		personajejugable.notificarObserver();
}

}




