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
		if(Mario.ColisionaCostado(ladrillosolido)) {
			Mario.DetenerMovimiento();
		}
		if(Mario.ColisionaArriba(ladrillosolido)){
			Mario.CaminarSobrePlataforma(ladrillosolido);
		}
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
		Mario.setEstadoDelPersonaje(estadoanterior);
		Mario.AgregarPuntos(-15);
	}
																							//CUANDO MATA UN ENEMIGO TOMA SU POSICION
	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle) {
		if(Mario.ColisionaCostado(buzzybeetle) || Mario.ColisionaArriba(buzzybeetle)) {
			buzzybeetle.MeMataron();
			Mario.AgregarPuntos(30);
		}
	}

	public void visitarGoomba(Goomba goomba) {
		if(Mario.ColisionaCostado(goomba) || Mario.ColisionaArriba(goomba)) {
			goomba.MeMataron();
			Mario.AgregarPuntos(60);
		}
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa) {
		if(Mario.ColisionaCostado(koopatroopa) || Mario.ColisionaArriba(koopatroopa)) {
			koopatroopa.MeMataron();
			Mario.AgregarPuntos(90);
		}
	}

	public void visitarLakitu(Lakitu lakitu) {
		if(Mario.ColisionaCostado(lakitu) || Mario.ColisionaArriba(lakitu)) {
			lakitu.MeMataron();
			Mario.AgregarPuntos(60);
		}
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant) {
		// si solo es derrotado con bolas de fuego que pasa aca?
	}

	public void visitarSpiny(Spiny spiny) {
		
	}
}
