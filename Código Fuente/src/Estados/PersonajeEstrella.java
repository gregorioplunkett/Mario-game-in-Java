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

	public void visitarHongoDeVida(HongoDeVida hongodevida) {
		Mario.AumentarUnaVidaDelPersonajeJugable();
		Mario.AgregarPuntos(100);	
		hongodevida.usarPowerUp();
	}

	public void visitarMoneda(Moneda moneda) {
		Mario.AgregarPuntos(5);	
		moneda.usarPowerUp();
	}

	public void visitarBandera(Bandera bandera) {
	}

	public void visitarBloqueDePregunta(BloqueDePregunta bloquedepregunta) {
		if(Mario.ColisionaAbajo(bloquedepregunta)) {
			bloquedepregunta.PasarASolido(); //suelta el powerup y pasa a solido
		}
	}

	public void visitarBloqueEscalera(BloqueEscalera bloqueescalera) {
		//HAY QUE VER
	}

	public void visitarBloquePiso(BloquePiso bloquepiso) {
		//NO VA, ES LO MISMO QUE BLOQUE SOLIDO
	}

	public void visitarBloqueSolido(BloqueSolido bloquesolido) {
	}

	public void visitarLadrilloSolido(LadrilloSolido ladrillosolido) {
	}

	public void visitarTuberia(Tuberia tuberia) {
	}

	public void visitarVacio(Vacio vacio) {
		Mario.CaerAlVacio();
		Mario.PerderUnaVidaDelPersonajeJugable();
		Mario.setEstadoDelPersonaje(estadoanterior);
		Mario.AgregarPuntos(-15);
		Mario.setX(50);
		Mario.setY(557);
	}
																							//CUANDO MATA UN ENEMIGO TOMA SU POSICION
	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle) {
		if(Mario.ColisionaCostado(buzzybeetle) || Mario.ColisionaArriba(buzzybeetle)) {
			buzzybeetle.morir();
			Mario.AgregarPuntos(30);
		}
	}

	public void visitarGoomba(Goomba goomba) {
		if(Mario.ColisionaCostado(goomba) || Mario.ColisionaArriba(goomba)) {
			goomba.morir();
			Mario.AgregarPuntos(60);
		}
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa) {
		if(Mario.ColisionaCostado(koopatroopa) || Mario.ColisionaArriba(koopatroopa)) {
			koopatroopa.morir();
			Mario.AgregarPuntos(90);
		}
	}

	public void visitarLakitu(Lakitu lakitu) {
		if(Mario.ColisionaCostado(lakitu) || Mario.ColisionaArriba(lakitu)) {
			lakitu.morir();
			Mario.AgregarPuntos(60);
		}
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant) {
		// si solo es derrotado con bolas de fuego que pasa aca?
	}

	public void visitarSpiny(Spiny spiny) {
		
	}
}
