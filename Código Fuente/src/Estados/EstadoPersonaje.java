package Estados;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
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


public abstract class EstadoPersonaje{
	
	protected PersonajeJugable PersonajeJugable;
	protected int anchoDelEstado,altoDelEstado;
	
	public EstadoPersonaje(PersonajeJugable personajeJugableRecibido) {
		PersonajeJugable = personajeJugableRecibido;
	}
	
	public abstract void visitarEstrella(Estrella estrella,DireccionColision direccion);
	public abstract void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion);
	public abstract void visitarHongo(Hongo hongo,DireccionColision direccion);
	public abstract void visitarHongoDeVida(HongoDeVida hongodevida,DireccionColision direccion);
	public abstract void visitarMoneda(Moneda moneda,DireccionColision direccion);
	public abstract void visitarBandera(Bandera bandera, DireccionColision direccion);
	public abstract void visitarBloqueDePregunta(BloqueDePregunta bloquedepregunta, DireccionColision direccion);
	public abstract void visitarBloquePiso(BloquePiso bloquepiso, DireccionColision direccion);
	public abstract void visitarBloqueSolido(BloqueSolido bloquesolido, DireccionColision direccion);
	public abstract void visitarLadrilloSolido(LadrilloSolido ladrillosolido, DireccionColision direccion);
	public abstract void visitarTuberia(Tuberia tuberia, DireccionColision direccion);
	public abstract void visitarVacio(Vacio vacio, DireccionColision direccion);
	public abstract void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, DireccionColision direccion);
	public abstract void visitarGoomba(Goomba goomba, DireccionColision direccion);
	public abstract void visitarKoopaTroopa(KoopaTroopa koopatroopa, DireccionColision direccion);
	public abstract void visitarLakitu(Lakitu lakitu, DireccionColision direccion);
	public abstract void visitarPiranhaPlant(PiranhaPlant piranhaplant, DireccionColision direccion);
	public abstract void visitarSpiny(Spiny spiny, DireccionColision direccion);
	
	public abstract void cambiarAnimacionMovimiento();
	public abstract void tirarBolaDeFuego();
	
	public int getAnchoDelEstado() {
		return anchoDelEstado;
	}

	public int getAltoDelEstado() {
		return altoDelEstado;
	}
	
	protected void reajustarPosXYParaNuevoEstado(EstadoPersonaje nuevoEstado) {
		int diferenciaEntreAlturas = altoDelEstado-nuevoEstado.getAltoDelEstado();
		//int diferenciaentreancho no se necesita ahora, pero probar añadirlo despues
		if(diferenciaEntreAlturas>=0) { //el nuevo estado es mas bajo
			PersonajeJugable.setPosY(PersonajeJugable.getY()+diferenciaEntreAlturas);
		}
		else { //el nuevo estado es mas alto
			PersonajeJugable.setPosY(PersonajeJugable.getY()+diferenciaEntreAlturas);
		}
	}
	
}
