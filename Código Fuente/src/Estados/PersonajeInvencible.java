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

public class PersonajeInvencible extends EstadoPersonaje{
	
	
	public PersonajeInvencible(PersonajeJugable Mario) {
		super(Mario);
	}


	public void visitarEstrella(Estrella estrella) {
		Mario.setEstadoDelPersonaje(new PersonajeEstrella(Mario,new PersonajePequeño(Mario)));
		Mario.AgregarPuntos(20);
		estrella.usarPowerUp();
	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego) {
		Mario.setEstadoDelPersonaje(new PersonajeFuego(Mario));
		Mario.AgregarPuntos(5);
		flordefuego.usarPowerUp();
	}

	public void visitarHongo(Hongo hongo) {
		Mario.setEstadoDelPersonaje(new PersonajeGrande(Mario));
		Mario.AgregarPuntos(10);	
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
		Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
		Mario.AgregarPuntos(-15);
		Mario.setX(50);
		Mario.setY(557);
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle) {
		if (Mario.ColisionaArriba(buzzybeetle)) {
			buzzybeetle.morir(); //eliminarlo del mapa cuando esto pase
			Mario.AgregarPuntos(30);
		}
	}

	public void visitarGoomba(Goomba goomba) {
		if (Mario.ColisionaArriba(goomba)) {
			goomba.morir(); //eliminarlo del mapa cuando esto pase
			Mario.AgregarPuntos(60);
		}
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa) {
		if (Mario.ColisionaArriba(koopatroopa)) {
			if(koopatroopa.getVidasKT()==2)
				koopatroopa.PerderUnaVida();
			else if (koopatroopa.getVidasKT()==1) {
				koopatroopa.morir(); //eliminarlo del mapa cuando esto pase
				Mario.AgregarPuntos(90);
			}
		}
	}

	public void visitarLakitu(Lakitu lakitu) {
		if (Mario.ColisionaArriba(lakitu)) {
			lakitu.morir(); //eliminarlo del mapa cuando esto pase
			Mario.AgregarPuntos(60);
		}
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant) {
	}

	public void visitarSpiny(Spiny spiny) {
	}



}


