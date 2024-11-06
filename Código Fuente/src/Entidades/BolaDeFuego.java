package Entidades;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;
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
import Vista.MovimientoEntidad;

public class BolaDeFuego extends Entidad implements VisitorPersonaje {

	private MovimientoEntidad movimientoBolaDeFuego;
	private PersonajeJugable miPersonajeJugable;

	public BolaDeFuego(Sprite spriteBolaDeFuego, int PosicionX, int PosicionY, PersonajeJugable personajeJugableRecibido) {
		super(spriteBolaDeFuego, PosicionX, PosicionY, 18, 25);
		movimientoBolaDeFuego = new MovimientoEntidad(0, 0, this.miHitbox);
		miPersonajeJugable = personajeJugableRecibido;
	}

	public MovimientoEntidad getMovimientoDeBolaDeFuego() {
		return movimientoBolaDeFuego;
	}

	public void moverEntidad() {
		movimientoBolaDeFuego.mover();
		movimientoBolaDeFuego.aplicarGravedad();
	}

	public void visitarEstrella(Estrella estrella, DireccionColision direccion) {

	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego, DireccionColision direccion) {

	}

	public void visitarHongo(Hongo hongo, DireccionColision direccion) {

	}

	public void visitarHongoDeVida(HongoDeVida hongodevida, DireccionColision direccion) {

	}

	public void visitarMoneda(Moneda moneda, DireccionColision direccion) {

	}

	public void visitarBandera(Bandera bandera, DireccionColision direccion) {

	}

	public void visitarBloqueDePregunta(BloqueDePregunta bloquedepregunta, DireccionColision direccion) {

	}

	public void visitarBloquePiso(BloquePiso bloquepiso, DireccionColision direccion) {
		switch (direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:
				break;
			case ARRIBA: {
				this.getMovimientoDeBolaDeFuego().setVelocidadVertical(-10); //Rebota al chocar por arriba con el piso
			}
		}
	}

	public void visitarBloqueSolido(BloqueSolido bloquesolido, DireccionColision direccion) {

	}

	public void visitarLadrilloSolido(LadrilloSolido ladrillosolido, DireccionColision direccion) {
		miPersonajeJugable.getJuego().getReproductorSonido().SonidoRomperLadrillo();
		miPersonajeJugable.eliminarPlataforma(ladrillosolido);
	}

	public void visitarTuberia(Tuberia tuberia, DireccionColision direccion) {

	}

	public void visitarVacio(Vacio vacio, DireccionColision direccion) {

	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, DireccionColision direccion) {
		switch (direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:
			case ARRIBA: {
				buzzybeetle.morir();
				miPersonajeJugable.agregarPuntos(30);
			}
		}
	}

	public void visitarGoomba(Goomba goomba, DireccionColision direccion) {
		switch (direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:
			case ARRIBA: {
				goomba.morir();
				miPersonajeJugable.agregarPuntos(60);
			}
		}
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa, DireccionColision direccion) {
		switch (direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:
			case ARRIBA: {
				koopatroopa.morir();
				miPersonajeJugable.agregarPuntos(90);
			}
		}
	}

	public void visitarLakitu(Lakitu lakitu, DireccionColision direccion) {
		switch (direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:
			case ARRIBA:
				lakitu.morir();
				miPersonajeJugable.agregarPuntos(60);
		}
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant, DireccionColision direccion) {
		switch (direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:
			case ARRIBA:
				piranhaplant.morir();
				miPersonajeJugable.agregarPuntos(30);
		}
	}

	public void visitarSpiny(Spiny spiny, DireccionColision direccion) {
		switch (direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:
			case ARRIBA:
				spiny.morir();
				miPersonajeJugable.agregarPuntos(60);
		}
	}
}
