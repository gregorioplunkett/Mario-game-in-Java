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


public class PersonajePequeño extends EstadoPersonaje{
	
	
	public PersonajePequeño(PersonajeJugable Mario) {
		super(Mario);
	}

	public void visitarEstrella(Estrella estrella) {
		Mario.setEstadoDelPersonaje(new PersonajeEstrella(Mario, this));
		Mario.AgregarPuntos(20);
	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego) {
		Mario.setEstadoDelPersonaje(new PersonajeFuego(Mario));
		Mario.AgregarPuntos(5);
	}

	public void visitarHongo(Hongo hongo) {
		Mario.setEstadoDelPersonaje(new PersonajeGrande(Mario));
		Mario.AgregarPuntos(10);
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
	}

	public void visitarLadrilloSolido(LadrilloSolido ladrillosolido) {
		if(Mario.ColisionaCostado(ladrillosolido)) {
			Mario.DetenerMovimiento();  //si choca por el costado de alguna forma hay que detener el movimiento de mario
		}		
	}

	public void visitarTuberia(Tuberia tuberia) {
		if(Mario.ColisionaCostado(tuberia)) {
			Mario.DetenerMovimiento();
		}
	}

	public void visitarVacio(Vacio vacio) {
		Mario.CaerAlVacio();
		Mario.PerderUnaVidaDelPersonajeJugable();
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle) {
		if(Mario.ColisionaCostado(buzzybeetle)) {
			Mario.PerderUnaVidaDelPersonajeJugable();
		}
		else if (Mario.ColisionaArriba(buzzybeetle)) {
			buzzybeetle.MeMataron(); //eliminarlo del mapa cuando esto pase
		}
	}

	public void visitarGoomba(Goomba goomba) {
		if(Mario.ColisionaCostado(goomba)) {
			Mario.PerderUnaVidaDelPersonajeJugable();
		}
		else if (Mario.ColisionaArriba(goomba)) {
			goomba.MeMataron(); //eliminarlo del mapa cuando esto pase
		}
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa) {
		if(Mario.ColisionaCostado(koopatroopa)) {
			Mario.PerderUnaVidaDelPersonajeJugable();
		}
		else if (Mario.ColisionaArriba(koopatroopa)) {
			if(koopatroopa.getVidasKT()==2)
				koopatroopa.PerderUnaVida();
			else if (koopatroopa.getVidasKT()==1)
				koopatroopa.MeMataron(); //eliminarlo del mapa cuando esto pase
		}
	}

	public void visitarLakitu(Lakitu lakitu) {
		if(Mario.ColisionaCostado(lakitu)) {
			Mario.PerderUnaVidaDelPersonajeJugable();
		}
		else if (Mario.ColisionaArriba(lakitu)) {
			lakitu.MeMataron(); //eliminarlo del mapa cuando esto pase
		}
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant) {
		if(Mario.ColisionaCostado(piranhaplant) || Mario.ColisionaArriba(piranhaplant)) {
			Mario.PerderUnaVidaDelPersonajeJugable();
		}
	}

	public void visitarSpiny(Spiny spiny) {
		if(Mario.ColisionaCostado(spiny) || Mario.ColisionaArriba(spiny)) {
			Mario.PerderUnaVidaDelPersonajeJugable();
		}
	}



}
