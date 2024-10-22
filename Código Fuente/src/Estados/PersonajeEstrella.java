package Estados;

import Entidades.BuzzyBeetle;
import Entidades.Enemigo;
import Entidades.Goomba;
import Entidades.KoopaTroopa;
import Entidades.Lakitu;
import Entidades.PersonajeJugable;
import Entidades.PiranhaPlant;
import Entidades.Spiny;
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

public class PersonajeEstrella extends EstadoPersonaje{
	
	public EstadoPersonaje estadoanterior;
	
	public PersonajeEstrella(PersonajeJugable Mario,EstadoPersonaje estadoanterior) {
		super(Mario);
		this.estadoanterior=estadoanterior;
		//Mario.setSprite(Mario.getFabricaSprite().getPersonajeJugableInvencibleOrientacionAderecha());
	}

	public void visitarEstrella(Estrella estrella) {
		Mario.AgregarPuntos(35);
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
			bloquedepregunta.PasarASolido();
		}
	}

	public void visitarBloqueEscalera(BloqueEscalera bloqueescalera, String direccion) {
	}

	public void visitarBloquePiso(BloquePiso bloquepiso, String direccion) {
	}

	public void visitarBloqueSolido(BloqueSolido bloquesolido, String direccion) {
	}

	public void visitarLadrilloSolido(LadrilloSolido ladrillosolido, String direccion) {
	}

	public void visitarTuberia(Tuberia tuberia, String direccion) {
	}

	public void visitarVacio(Vacio vacio, String direccion) {
		Mario.CaerAlVacio();
		Mario.PerderUnaVidaDelPersonajeJugable();
		Mario.setEstadoDelPersonaje(estadoanterior);
		Mario.AgregarPuntos(-15);
		Mario.setX(50);
		Mario.setY(557);
	}
																							
	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, String direccion) {
		if(direccion=="izquierda" || direccion=="derecha" || direccion=="arriba") {
			buzzybeetle.morir();
			Mario.AgregarPuntos(30);
		}
	}

	public void visitarGoomba(Goomba goomba, String direccion) {
		if(direccion=="izquierda" || direccion=="derecha" || direccion=="arriba") {
			goomba.morir();
			Mario.AgregarPuntos(60);
		}
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa, String direccion) {
		if(direccion=="izquierda" || direccion=="derecha" || direccion=="arriba") {
			koopatroopa.morir();
			Mario.AgregarPuntos(90);
		}
	}

	public void visitarLakitu(Lakitu lakitu, String direccion) {
		if(direccion=="izquierda" || direccion=="derecha" || direccion=="arriba") {
			lakitu.morir();
			Mario.AgregarPuntos(60);
		}
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant, String direccion) {
	}

	public void visitarSpiny(Spiny spiny, String direccion) {
		
	}
}
