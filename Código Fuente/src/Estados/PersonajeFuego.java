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

public class PersonajeFuego extends EstadoPersonaje {
	
	BolaFuego bolafuego;
	
	public PersonajeFuego(PersonajeJugable Mario) {
		super(Mario);
	}


	public void visitarEstrella(Estrella estrella) {
		Mario.setEstadoDelPersonaje(new PersonajeEstrella(Mario, this));
		Mario.AgregarPuntos(30);		
	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego) {
		Mario.AgregarPuntos(50);
	}

	public void visitarHongo(Hongo hongo) {
		Mario.AgregarPuntos(50);
	}

	public void visitarHongoDeVida(HongoDeVida hongodevida) {
		Mario.AumentarUnaVidaDelPersonajeJugable();
		Mario.AgregarPuntos(100);
	}

	public void visitarMoneda(Moneda moneda) {
		Mario.AgregarPuntos(5);		
	}

	public void visitarBandera(Bandera bandera) {
	}

	public void visitarBloqueDePregunta(BloqueDePregunta bloquedepregunta) {
		if(Mario.ColisionaAbajo(bloquedepregunta)) {
			bloquedepregunta.PasarASolido(); //suelta el powerup y pasa a solido
		}
		if(Mario.ColisionaArriba(bloquedepregunta)) {
			Mario.CaminarSobrePlataforma(bloquedepregunta);
		}
	}

	public void visitarBloqueEscalera(BloqueEscalera bloqueescalera) {
		//HAY QUE VER
	}

	public void visitarBloquePiso(BloquePiso bloquepiso) {
		//NO VA, ES LO MISMO QUE BLOQUE SOLIDO
	}

	public void visitarBloqueSolido(BloqueSolido bloquesolido) {
		if(Mario.ColisionaCostado(bloquesolido)) {
			Mario.DetenerMovimiento();             		//SI COLISIONA DE ARRIBA HABRIA QUE DEJAR QUE SE QUEDE ARRIBA, VER A FUTURO
		}
		if(Mario.ColisionaArriba(bloquesolido)) {
			Mario.CaminarSobrePlataforma(bloquesolido);
		}
	}

	public void visitarLadrilloSolido(LadrilloSolido ladrillosolido) {
		if(Mario.ColisionaArriba(ladrillosolido)){
			Mario.CaminarSobrePlataforma(ladrillosolido);
		}
		if(Mario.ColisionaCostado(ladrillosolido)) {
			Mario.DetenerMovimiento();  //si choca por el costado de alguna forma hay que detener el movimiento de mario
		}
		if(Mario.ColisionBolaFuego(ladrillosolido))
			ladrillosolido.Destruirse();
			
	}

	public void visitarTuberia(Tuberia tuberia) {
		if(Mario.ColisionaCostado(tuberia)) {
			Mario.DetenerMovimiento();
		}
		if(Mario.ColisionaArriba(tuberia)) {
			Mario.CaminarSobrePlataforma(tuberia);
		}
	}

	public void visitarVacio(Vacio vacio) {
		Mario.CaerAlVacio();
		Mario.PerderUnaVidaDelPersonajeJugable();
		Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
		Mario.AgregarPuntos(-15);
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle) {
		if(Mario.ColisionaCostado(buzzybeetle)) {
			Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
			Mario.AgregarPuntos(-15);
		}
		else if(Mario.ColisionaArriba(buzzybeetle) || Mario.ColisionBolaFuego(buzzybeetle))  {
			buzzybeetle.MeMataron();
			Mario.AgregarPuntos(30);
		}
	}

	public void visitarGoomba(Goomba goomba) {
		if(Mario.ColisionaCostado(goomba)) {
			Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
			Mario.AgregarPuntos(-30);
		}
		else if(Mario.ColisionaArriba(goomba) || Mario.ColisionBolaFuego(goomba)) {
			goomba.MeMataron();
			Mario.AgregarPuntos(60);
		}
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa) {
		if(Mario.ColisionaCostado(koopatroopa)) {
			Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
			Mario.AgregarPuntos(-45);
		}
		else if (Mario.ColisionaArriba(koopatroopa) || Mario.ColisionBolaFuego(koopatroopa)) {
			if(koopatroopa.getVidasKT()==2)
				koopatroopa.PerderUnaVida(); //hacer que mario rebote
			else if (koopatroopa.getVidasKT()==1) {
				koopatroopa.MeMataron(); //eliminarlo del mapa cuando esto pase
				Mario.AgregarPuntos(-90);
			}
		}
	}

	public void visitarLakitu(Lakitu lakitu) {
		if(Mario.ColisionaCostado(lakitu)) {
			Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
		}
		else if (Mario.ColisionaArriba(lakitu) || Mario.ColisionBolaFuego(lakitu)) {
			lakitu.MeMataron(); //eliminarlo del mapa cuando esto pase
			Mario.AgregarPuntos(60);
		}
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant) {
		if(Mario.ColisionaCostado(piranhaplant) || Mario.ColisionaArriba(piranhaplant)) {
			Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
			Mario.AgregarPuntos(-30);
		}
		else if(Mario.ColisionBolaFuego(piranhaplant)) {
			piranhaplant.MeMataron();
			Mario.AgregarPuntos(30);
		}
	}

	public void visitarSpiny(Spiny spiny) {
		if(Mario.ColisionaCostado(spiny) || Mario.ColisionaArriba(spiny)) {
			Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
			Mario.AgregarPuntos(-30);
		}
		else if(Mario.ColisionBolaFuego(spiny)) {
			spiny.MeMataron();
			Mario.AgregarPuntos(60);
		}
	}
}
