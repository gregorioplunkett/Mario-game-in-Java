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
		
	}

	public void visitarTuberia(Tuberia tuberia) {
		if(Mario.ColisionaCostado(tuberia)) {
			Mario.DetenerMovimiento();
		}
	}

	public void visitarVacio(Vacio vacio) {
		Mario.CaerAlVacio();
		Mario.PerderUnaVidaDelPersonajeJugable();
		Mario.setEstadoDelPersonaje(new PersonajePequeño(Mario));
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle) {
		
	}

	public void visitarGoomba(Goomba goomba) {
		
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa) {
		
	}

	public void visitarLakitu(Lakitu lakitu) {
		
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant) {
		
	}

	public void visitarSpiny(Spiny spiny) {
		
	}

}


