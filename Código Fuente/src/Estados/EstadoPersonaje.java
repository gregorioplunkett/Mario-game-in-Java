package Estados;
import Entidades.BuzzyBeetle;
import Entidades.Goomba;
import Entidades.KoopaTroopa;
import Entidades.Lakitu;
import Entidades.PersonajeJugable;
import Entidades.PiranhaPlant;
import Entidades.Spiny;
import Logica.VisitorPersonaje;
import Plataformas.Bandera;
import Plataformas.BloqueDePregunta;
import Plataformas.BloqueEscalera;
import Plataformas.BloquePiso;
import Plataformas.BloqueSolido;
import Plataformas.LadrilloSolido;
import Plataformas.Tuberia;
import Plataformas.Vacio;
import PowerUps.Estrella;
import PowerUps.FlorDeFuego;
import PowerUps.Hongo;
import PowerUps.HongoDeVida;
import PowerUps.Moneda;


public abstract class EstadoPersonaje implements VisitorPersonaje{
	
	PersonajeJugable Mario;
	
	public EstadoPersonaje(PersonajeJugable Mario) {
		this.Mario = Mario;
	}
	
	public abstract void visitarEstrella(Estrella estrella);
	public abstract void visitarFlorDeFuego(FlorDeFuego flordefuego);
	public abstract void visitarHongo(Hongo hongo);
	public abstract void visitarHongoDeVida(HongoDeVida hongodevida,String direccion);
	public abstract void visitarMoneda(Moneda moneda,String direccion);
	public abstract void visitarBandera(Bandera bandera, String direccion);
	public abstract void visitarBloqueDePregunta(BloqueDePregunta bloquedepregunta, String direccion);
	public abstract void visitarBloqueEscalera(BloqueEscalera bloqueescalera, String direccion);
	public abstract void visitarBloquePiso(BloquePiso bloquepiso, String direccion);
	public abstract void visitarBloqueSolido(BloqueSolido bloquesolido, String direccion);
	public abstract void visitarLadrilloSolido(LadrilloSolido ladrillosolido, String direccion);
	public abstract void visitarTuberia(Tuberia tuberia, String direccion);
	public abstract void visitarVacio(Vacio vacio, String direccion);
	public abstract void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, String direccion);
	public abstract void visitarGoomba(Goomba goomba, String direccion);
	public abstract void visitarKoopaTroopa(KoopaTroopa koopatroopa, String direccion);
	public abstract void visitarLakitu(Lakitu lakitu, String direccion);
	public abstract void visitarPiranhaPlant(PiranhaPlant piranhaplant, String direccion);
	public abstract void visitarSpiny(Spiny spiny, String direccion);
	
	public abstract void cambiarOrientacion();
}
