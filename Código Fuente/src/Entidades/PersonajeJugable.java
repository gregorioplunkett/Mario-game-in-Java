package Entidades;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Estados.*;

import Fabricas.Sprite;
import Logica.ObjetoColisionable;
import Logica.VisitorPersonaje;
import Plataformas.Bandera;
import Plataformas.BloqueDePregunta;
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
import Vista.MovimientoEntidad;
import Estados.PersonajeEstrella;
import Estados.PersonajeFuego;
import Estados.PersonajeGrande;
import Estados.PersonajeInvencible;
import Estados.PersonajePequeño;
import Fabricas.FabricaDeEntidad;
import Fabricas.FabricaDeSprite;


public class PersonajeJugable extends Entidad implements VisitorPersonaje{
	
	private int Vidas, PuntosAsociados,X, Y;
	private EstadoPersonaje estadoPersonajeJugable;
	private String nombreJugador;
	private int orientacion;
	private MovimientoEntidad controladorDeMovimientoPersonaje;
	private FabricaDeSprite fabricaSprite;
	private boolean estaSaltando;
	private boolean esInvencible;
	private boolean vidaPerdida;

	/////////////////////////////////provisiorio
	private FabricaDeEntidad fabricaBolasDeFuego;

	public PersonajeJugable(Sprite spriteMario,int X, int Y, int ancho, int alto, FabricaDeSprite fabricasprite, FabricaDeEntidad fabricaRecibida) {
		super(spriteMario, X, Y,ancho,alto);
		establecerAtributosPersonajeJugable();
		controladorDeMovimientoPersonaje = new MovimientoEntidad(0,0,this.miHitbox);
		fabricaSprite = fabricasprite;
		fabricaBolasDeFuego = fabricaRecibida;
	}


    public boolean EstoyEnModoEstrella() {
        return esInvencible;
    }

    public void setEstoyEnModoEstrella(boolean invencible) {
        esInvencible = invencible;
    }
     
	public void tirarBolaDeFuego() {
		estadoPersonajeJugable.tirarBolaDeFuego();
	}
	
    public void setNombreJugador(String NombreObtenido) {
    	nombreJugador = NombreObtenido;  	
    }
    
    public void setEstadoDelPersonaje(EstadoPersonaje estadoDePersonajeRecibido) {
    	estadoPersonajeJugable = estadoDePersonajeRecibido;
    }
   	
	public String getNombreJugador() {
		return nombreJugador;
	}
	
	public void rebotar() {
		this.getControladorDeMovimientoPersonaje().setVelocidadVertical(-15);
	}
		
	public FabricaDeSprite getFabricaSprite() {
		return fabricaSprite; 
	}
	
	public FabricaDeEntidad getFabricaEntidades() {
		return fabricaBolasDeFuego; 
	}
	
	public int getVidasDelPersonajeJugable() {
		return Vidas;
	}
	
	public EstadoPersonaje getEstadoDelPersonaje() {
		return estadoPersonajeJugable;
	}
	
	public void AgregarPuntos(int puntos) {
        PuntosAsociados += puntos;
        if(PuntosAsociados < 0) {
            PuntosAsociados = 0;
        }
    }
	public int getPuntosDelPersonajeJugable() {
		return PuntosAsociados;
	}
	
	public void AumentarUnaVidaDelPersonajeJugable() {
		Vidas++;
	}
		
	public boolean haPerdidoVida() {
	    boolean resultado = false; 
	    
	    if (vidaPerdida) {
	        vidaPerdida = false; 
	        resultado = true; 
	    }

	    return resultado; 
	}
	
	public void PerderUnaVidaDelPersonajeJugable() {
		if(Vidas != 0) {
			Vidas--;
			vidaPerdida = true;
			miHitbox.setPosX(50);
			miHitbox.setPosY(535);
			estadoPersonajeJugable = new PersonajePequeño(this);
			spriteEntidad = fabricaSprite.getPersonajeJugablePequeñoOrientacionDerecha();
		}
	}
	/*public Sprite getSprite() {
		//return fabricaSprite.getPersonajeJugablePequeñoOrientacionDerecha(); POR ESTO, se setea en 0 el sprite, cambiar
		return 
	}*/

	public void CaerAlVacio() {
	}

	public boolean ColisionBolaFuego(ObjetoColisionable o) {
		boolean colision = false;
		
		return colision;
	}
	
	public void cambiarAnimacionMovimiento() {
		estadoPersonajeJugable.cambiarAnimacionMovimiento();
	}
	
    public int getOrientacion() {
    	return orientacion;
    }
	
    public void setOrientacion(int nuevaorientacion) {
    	orientacion = nuevaorientacion;
    }
	public void elPersonajeSalto() {
		estaSaltando = true;
	}
	
	public void estaEnElsuelo() {
		estaSaltando = false;
	}
		
	private void establecerAtributosPersonajeJugable() {
		Vidas = 3; 
		vidaPerdida = false;
		PuntosAsociados = 0;
		estadoPersonajeJugable = new PersonajePequeño(this);
		nombreJugador = "Jugador1"; //establece este nombre por defecto, el jugador puede cambiar su nombre luego
		orientacion = 1; //jugador arranca mirando a la derecha
		estaSaltando = false;
	}

	public MovimientoEntidad getControladorDeMovimientoPersonaje() {
		return controladorDeMovimientoPersonaje;
	}

	public void setControladorDeMovimientoPersonaje(MovimientoEntidad controladorDeMovimiento) {
		controladorDeMovimientoPersonaje = controladorDeMovimiento;
	}
	
	public void visitarEstrella(Estrella estrella, DireccionColision direccion) {
		estadoPersonajeJugable.visitarEstrella(estrella, direccion);
	}
	public void visitarFlorDeFuego(FlorDeFuego flordefuego, DireccionColision direccion) {
		estadoPersonajeJugable.visitarFlorDeFuego(flordefuego, direccion);
	}
	public void visitarHongo(Hongo hongo, DireccionColision direccion) {
		estadoPersonajeJugable.visitarHongo(hongo,direccion);
	}
	public void visitarHongoDeVida(HongoDeVida hongodevida,DireccionColision direccion) {
		estadoPersonajeJugable.visitarHongoDeVida(hongodevida,direccion);
	}
	public void visitarMoneda(Moneda moneda,DireccionColision direccion) {
		estadoPersonajeJugable.visitarMoneda(moneda,direccion);
	}
	public void visitarBandera(Bandera bandera, DireccionColision direccion) {
		estadoPersonajeJugable.visitarBandera(bandera, direccion);
	}
	public void visitarBloqueDePregunta(BloqueDePregunta bloquedepregunta, DireccionColision direccion) {
		estadoPersonajeJugable.visitarBloqueDePregunta(bloquedepregunta, direccion);
	}

	public void visitarBloquePiso(BloquePiso bloquepiso, DireccionColision direccion) {
		estadoPersonajeJugable.visitarBloquePiso(bloquepiso, direccion);
	}
	public void visitarBloqueSolido(BloqueSolido bloquesolido, DireccionColision direccion) {
		estadoPersonajeJugable.visitarBloqueSolido(bloquesolido, direccion);
	}
	public void visitarLadrilloSolido(LadrilloSolido ladrillosolido, DireccionColision direccion) {
		estadoPersonajeJugable.visitarLadrilloSolido(ladrillosolido, direccion);
	}
	public void visitarTuberia(Tuberia tuberia, DireccionColision direccion) {
		estadoPersonajeJugable.visitarTuberia(tuberia, direccion);
	}
	public void visitarVacio(Vacio vacio, DireccionColision direccion) {
		estadoPersonajeJugable.visitarVacio(vacio, direccion);
	}
	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, DireccionColision direccion) {
		estadoPersonajeJugable.visitarBuzzyBeetle(buzzybeetle, direccion);
	}
	public void visitarGoomba(Goomba goomba, DireccionColision direccion) {
		estadoPersonajeJugable.visitarGoomba(goomba, direccion);
	}
	public void visitarKoopaTroopa(KoopaTroopa koopatroopa, DireccionColision direccion) {
		estadoPersonajeJugable.visitarKoopaTroopa(koopatroopa, direccion);
	}
	public void visitarLakitu(Lakitu lakitu, DireccionColision direccion) {
		estadoPersonajeJugable.visitarLakitu(lakitu, direccion);
	}
	public void visitarPiranhaPlant(PiranhaPlant piranhaplant, DireccionColision direccion) {
		estadoPersonajeJugable.visitarPiranhaPlant(piranhaplant, direccion);
	}
	public void visitarSpiny(Spiny spiny, DireccionColision direccion) {
		estadoPersonajeJugable.visitarSpiny(spiny, direccion);
	}

	public void moverEntidad() {
		controladorDeMovimientoPersonaje.mover();
		controladorDeMovimientoPersonaje.aplicarGravedad();
		cambiarAnimacionMovimiento();
		notificarObserver();
	}
	
}