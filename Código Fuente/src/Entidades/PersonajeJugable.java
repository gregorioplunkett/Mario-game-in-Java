package Entidades;

import Estados.*;

import Fabricas.Sprite;
import Logica.ObjetoColisionable;
import Plataformas.BloqueDePregunta;
import Plataformas.LadrilloSolido;
import Plataformas.Plataforma;
import Vista.MovimientoEntidad;
import Estados.PersonajeEstrella;
import Estados.PersonajeFuego;
import Estados.PersonajeGrande;
import Estados.PersonajeInvencible;
import Estados.PersonajePequeño;

import Fabricas.FabricaDeSprite;


public class PersonajeJugable extends Entidad {
	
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
		this.fabricaSprite = fabricasprite;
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
		PerderUnaVidaDelPersonajeJugable();
	}

	public boolean ColisionBolaFuego(ObjetoColisionable o) {
		boolean colision = false;
		
		return colision;
	}

	public void cambiarOrientacion(int nuevaOrientacion) {
		Orientacion = nuevaOrientacion;
		if(Orientacion == 0) {
			//faltaria si la velocidad es distinta de 0, poner el gif
			spriteEntidad = fabricaSprite.getPersonajeJugablePequeñoOrientacionIzquierda();
		}
		if(Orientacion == 1) {
			spriteEntidad = fabricaSprite.getPersonajeJugablePequeñoOrientacionDerecha();
		}
		this.notificarObserver();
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
	
	
}
