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
import Plataformas.BloqueEscalera;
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

public class PersonajeFuego extends EstadoPersonaje {
	
	BolaFuego bolafuego;
	
	public PersonajeFuego(PersonajeJugable Mario) {
		super(Mario);
		//Mario.setSprite(Mario.getFabricaSprite().getPersonajeJugableFuegoOrientacionDerecha());
	}


	public void visitarEstrella(Estrella estrella) {
		Mario.setEstadoDelPersonaje(new PersonajeEstrella(Mario, this));
		Mario.AgregarPuntos(30);	
		estrella.usarPowerUp();
	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego) {
		Mario.AgregarPuntos(50);
		flordefuego.usarPowerUp();
	}

	public void visitarHongo(Hongo hongo) {
		Mario.AgregarPuntos(50);
		hongo.usarPowerUp();
	}

	public void visitarHongoDeVida(HongoDeVida hongodevida, String direccion) {
		Mario.AumentarUnaVidaDelPersonajeJugable();
		Mario.AgregarPuntos(100);
		hongodevida.usarPowerUp();
	}

	public void visitarMoneda(Moneda moneda, String direccion) {
		Mario.AgregarPuntos(5);		
		moneda.usarPowerUp();
	}

	public void visitarBandera(Bandera bandera, String direccion) {
	}

	public void visitarBloqueDePregunta(BloqueDePregunta bloquedepregunta, String direccion) {
		if(direccion=="abajo") {
			bloquedepregunta.PasarASolido(); //suelta el powerup y pasa a solido
		}
	}

	public void visitarBloqueEscalera(BloqueEscalera bloqueescalera, String direccion) {
	}

	public void visitarBloquePiso(BloquePiso bloquepiso, String direccion) {
	}

	public void visitarBloqueSolido(BloqueSolido bloquesolido, String direccion) {
	}

	public void visitarLadrilloSolido(LadrilloSolido ladrillosolido, String direccion) {
		if(Mario.ColisionBolaFuego(ladrillosolido))
			ladrillosolido.Destruirse();
			
	}

	public void visitarTuberia(Tuberia tuberia, String direccion) {
	}

	public void visitarVacio(Vacio vacio, String direccion) {
		Mario.CaerAlVacio();
		Mario.PerderUnaVidaDelPersonajeJugable();
		Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
		Mario.AgregarPuntos(-15);
		Mario.setX(50);
		Mario.setY(557);
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, String direccion) {
		if(direccion=="izquierda" || direccion=="derecha") {
			Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
			Mario.AgregarPuntos(-15);
		}
		else if(direccion=="arriba" || Mario.ColisionBolaFuego(buzzybeetle))  {  //METODO COLISIONBOLAFUEGO SE VA A CAMBIAR
			buzzybeetle.morir();
			Mario.AgregarPuntos(30);
		}
	}

	public void visitarGoomba(Goomba goomba, String direccion) {
		if(direccion=="izquierda" || direccion=="derecha") {
			Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
			Mario.AgregarPuntos(-30);
		}
		else if(direccion=="arriba" || Mario.ColisionBolaFuego(goomba)) {
			goomba.morir();
			Mario.AgregarPuntos(60);
		}
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa, String direccion) {
		if(direccion=="izquierda" || direccion=="derecha") {
			Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
			Mario.AgregarPuntos(-45);
		}
		else if (direccion=="arriba" || Mario.ColisionBolaFuego(koopatroopa)) {
			if(koopatroopa.getVidasKT()==2)
				koopatroopa.PerderUnaVida();
			else if (koopatroopa.getVidasKT()==1) {
				koopatroopa.morir();
				Mario.AgregarPuntos(-90);
			}
		}
	}

	public void visitarLakitu(Lakitu lakitu, String direccion) {
		if(direccion=="izquierda" || direccion=="derecha") {
			Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
		}
		else if (direccion=="arriba" || Mario.ColisionBolaFuego(lakitu)) {
			lakitu.morir();
			Mario.AgregarPuntos(60);
		}
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant, String direccion) {
		if(direccion=="izquierda" || direccion=="derecha" || direccion=="arriba") {
			Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
			Mario.AgregarPuntos(-30);
		}
		else if(Mario.ColisionBolaFuego(piranhaplant)) {
			piranhaplant.morir();
			Mario.AgregarPuntos(30);
		}
	}

	public void visitarSpiny(Spiny spiny,String direccion) {
		if(direccion=="izquierda" || direccion=="derecha" || direccion=="arriba") {
			Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
			Mario.AgregarPuntos(-30);
		}
		else if(Mario.ColisionBolaFuego(spiny)) {
			spiny.morir();
			Mario.AgregarPuntos(60);
		}
	}
	
	
	
	public void cambiarOrientacion() {
		Sprite sprite = Mario.getSprite();
		
		if(Mario.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() == 0) {
				System.out.println("velocidad 0");
			//esta quieto
				
				sprite = Mario.getFabricaSprite().getPersonajeJugableFuegoOrientacionDerecha();
	    }
		
	    if(Mario.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() < 0) {
	    	 System.out.println("velocidad negativa");
	         sprite = Mario.getFabricaSprite().getPersonajeJugableCorriendoAIzquierda();//se mueve
		}
		
	    if(Mario.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() > 0) {
	    	 System.out.println("velocidad positiva");
	         sprite = Mario.getFabricaSprite().getPersonajeJugableFuegoCorriendoAderecha();//se mueve
	    }
		
	    Mario.setSprite(sprite);
		Mario.notificarObserver();
}

}
