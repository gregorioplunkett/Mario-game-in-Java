package Entidades;

import Estados.*;

import Fabricas.Sprite;
import Logica.ObjetoColisionable;
import Logica.VisitorPersonaje;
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
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Vista.MovimientoEntidad;
import Estados.PersonajeEstrella;
import Estados.PersonajeFuego;
import Estados.PersonajeGrande;
import Estados.PersonajeInvencible;
import Estados.PersonajePequeño;

import Fabricas.FabricaDeSprite;


public class PersonajeJugable extends Entidad implements VisitorPersonaje{
	
	private int Vidas, PuntosAsociados,X, Y;
	private EstadoPersonaje estadoPersonajeJugable;
	private String nombreJugador;
	private int Orientacion; // 0 si el personaje mira a la izquierda
							// 1 si mira a la derecha
	private MovimientoEntidad controladorDeMovimientoPersonaje;
	private boolean estaSaltando;
	private FabricaDeSprite fabricaSprite;
	

	public PersonajeJugable(Sprite spriteMario,int X, int Y,int ancho,int alto, FabricaDeSprite fabricasprite) {
		super(spriteMario, X, Y,ancho,alto);
		establecerAtributosPersonajeJugable();
		controladorDeMovimientoPersonaje = new MovimientoEntidad(0,0,this.miHitbox);
		fabricaSprite = fabricasprite;
	}
    
    public void setNombreJugador(String NombreObtenido) {
    	nombreJugador = NombreObtenido;  	
    }
    
    public void setEstadoDelPersonaje(EstadoPersonaje estadoDePersonajeRecibido) {
    	estadoPersonajeJugable = estadoDePersonajeRecibido;
    }
   
    
    public void setX(int x) {
    	X =  x;
    }
    
    public void setY(int y) {
    	Y = y;
    }
    
    public int getX() {
    	return X;
    }
    
    public int getY() {
    	return Y;
    }
	
	public String getNombreJugador() {
		return nombreJugador;
	}
	
	
	
	public FabricaDeSprite getFabricaSprite() {
		return fabricaSprite; 
	}
	
	public int getVidasDelPersonajeJugable() {
		return Vidas;
	}
	
	public EstadoPersonaje getEstadoDelPersonaje() {
		return estadoPersonajeJugable;
	}
	public void AgregarPuntos(int puntos) {
		PuntosAsociados += puntos;
	}
	
	public int getPuntosDelPersonajeJugable() {
		return PuntosAsociados;
	}
	
	public void AumentarUnaVidaDelPersonajeJugable() {
		if(Vidas<=2)
		Vidas++;
	}
	
	public void PerderUnaVidaDelPersonajeJugable() {
		Vidas--;
		setX(50);
		setY(557);
		estadoPersonajeJugable = new PersonajePequeño(this);
		spriteEntidad = fabricaSprite.getPersonajeJugablePequeñoOrientacionDerecha();
	}
	
	/*public Sprite getSprite() {
		//return fabricaSprite.getPersonajeJugablePequeñoOrientacionDerecha(); POR ESTO, se setea en 0 el sprite, cambiar
		return 
	}*/

	public void CaerAlVacio() {
		//Mario tiene que caer al vacio
	}

	public boolean ColisionBolaFuego(ObjetoColisionable o) {
		boolean colision = false;
		
		return colision;
	}

	
	public void cambiarOrientacion() {
		estadoPersonajeJugable.cambiarOrientacion();
	}
	
	public void elPersonajeSalto() {
		estaSaltando = true;
	}
	
	public void estaEnElsuelo() {
		estaSaltando = false;
	}
	
	
	private void establecerAtributosPersonajeJugable() {
		Vidas = 3; 
		PuntosAsociados = 0;
		estadoPersonajeJugable = new PersonajePequeño(this);
		nombreJugador = "Jugador1"; //establece este nombre por defecto, el jugador puede cambiar su nombre luego
		Orientacion = 1; //jugador arranca mirando a la derecha
		estaSaltando = false;
		
		//fabricaSprite = new FabricaDeSprite("/Imagenes/");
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
	public void visitarBloqueEscalera(BloqueEscalera bloqueescalera, DireccionColision direccion) {
		estadoPersonajeJugable.visitarBloqueEscalera(bloqueescalera, direccion);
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
	
}
