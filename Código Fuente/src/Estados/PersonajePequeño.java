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
	
	
	public PersonajePequeño(PersonajeJugable Mario) {
		super(Mario);
	}	

	public void visitarEstrella(Estrella estrella,DireccionColision direccion) {
		Mario.setEstadoDelPersonaje(new PersonajeEstrella(Mario, this));
		Mario.AgregarPuntos(20);
		estrella.desaparecePowerUp();
	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		Mario.setEstadoDelPersonaje(new PersonajeFuego(Mario));
		Mario.AgregarPuntos(5);
		flordefuego.desaparecePowerUp();
	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {
		Mario.setEstadoDelPersonaje(new PersonajeGrande(Mario));
		Mario.AgregarPuntos(10);
		hongo.desaparecePowerUp();
	}

	public void visitarHongoDeVida(HongoDeVida hongodevida,DireccionColision direccion) {
		Mario.AumentarUnaVidaDelPersonajeJugable();
		Mario.AgregarPuntos(100);
		hongodevida.desaparecePowerUp();
	}

	public void visitarMoneda(Moneda moneda,DireccionColision direccion) {
		Mario.AgregarPuntos(5);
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
		
		Mario.CaerAlVacio();
		Mario.PerderUnaVidaDelPersonajeJugable();
		Mario.AgregarPuntos(-15);
		Mario.setPosX(50);
		Mario.setPosY(557);
		
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle,DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
				
				Mario.PerderUnaVidaDelPersonajeJugable();
				Mario.AgregarPuntos(-15);
				break;
				
			case DERECHA:
				
				Mario.PerderUnaVidaDelPersonajeJugable();
				Mario.AgregarPuntos(-15);
				break;
				
			case ABAJO:
				
				break;
				
			case ARRIBA:  
				
				if(buzzybeetle.getVidasBB()==2)         //SI LA COLISION ES CON LA BOLA DE FUEGO MUERE DE UNA
					buzzybeetle.PerderUnaVida();
				else if (buzzybeetle.getVidasBB()==1) {
					buzzybeetle.morir(); 
					Mario.AgregarPuntos(30);
				}
				break;
				
		}
	}

	public void visitarGoomba(Goomba goomba,DireccionColision direccion) {
		
		switch(direccion){
			case IZQUIERDA:
				
				System.out.println( "Entro con la direccion de Izquierda GOOMBA--------");
				Mario.PerderUnaVidaDelPersonajeJugable();
				Mario.AgregarPuntos(-30);				
				break;	
				
			case DERECHA:
				
				System.out.println( "Entro con la direccion de Derecha GOOMBA--------");
				Mario.PerderUnaVidaDelPersonajeJugable();
				Mario.AgregarPuntos(-30);
				break;	
				
			case ABAJO:
				
				break;
				
			case ARRIBA:
				
				goomba.morir();
				Mario.AgregarPuntos(60);
				break;
				
		}
		
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa,DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
				
				System.out.println( "Entro con la direccion de Izquierda KOOPA--------");
				Mario.PerderUnaVidaDelPersonajeJugable();
				Mario.AgregarPuntos(-45);
				break;
				
			case DERECHA:
				
				System.out.println( "Entro con la direccion de Derecha KOOPA--------");
				Mario.PerderUnaVidaDelPersonajeJugable();
				Mario.AgregarPuntos(-45);
				break;
				
			case ABAJO:
				
				break;
				
			case ARRIBA:
				
				if(koopatroopa.getVidasKT()==2) {
					
					koopatroopa.PerderUnaVida();
					
				} else if (koopatroopa.getVidasKT()==1) {
					
					koopatroopa.morir();
					Mario.AgregarPuntos(90);
					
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

				Mario.PerderUnaVidaDelPersonajeJugable();
				break;
				
			case ARRIBA:
				lakitu.morir();
				Mario.AgregarPuntos(60);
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
				
				Mario.PerderUnaVidaDelPersonajeJugable();
				Mario.AgregarPuntos(-30);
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
				
				Mario.PerderUnaVidaDelPersonajeJugable();
				Mario.AgregarPuntos(-30);
				break;
				
	    }	
		
	}

	
	
	public void cambiarOrientacion() {
		Sprite sprite = Mario.getSprite();
		
		if(Mario.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() == 0) {

			//esta quieto
				
				sprite = Mario.getFabricaSprite().getPersonajeJugablePequeñoOrientacionDerecha();
	    }
		
	    if(Mario.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() < 0) {

	         sprite = Mario.getFabricaSprite().getPersonajeJugableCorriendoAIzquierda();//se mueve
		}
		
	    if(Mario.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() > 0) {

	         sprite = Mario.getFabricaSprite().getPersonajeJugableCorriendoAderecha();//se mueve
	    }
		
	    Mario.setSprite(sprite);
		Mario.notificarObserver();
}

}




