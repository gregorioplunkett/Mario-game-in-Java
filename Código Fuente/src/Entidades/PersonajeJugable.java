package Entidades;

import Estados.*;
import Fabricas.Sprite;
import Estados.PersonajeEstrella;
import Estados.PersonajeFuego;
import Estados.PersonajeGrande;
import Estados.PersonajeInvencible;
import Estados.PersonajePequeño;
import Logica.VisitorEstadosPersonaje;

public class PersonajeJugable extends Entidad {
	private int Vidas, PuntosAsociados,X, Y;
	private Sprite spriteMario;
	private EstadoPersonaje estadoPersonajeJugable;
	private String nombreJugador;


	public PersonajeJugable(Sprite spriteMario,int X, int Y) {
		super(spriteMario, X, Y);
		establecerAtributosPersonajeJugable();
	}
    
    public void setNombreJugador(String NombreObtenido) {
    	nombreJugador = NombreObtenido;  	
    }
    
    public void setEstadoDelPersonaje(EstadoPersonaje estadoDePersonajeRecibido) {
    	estadoPersonajeJugable = estadoDePersonajeRecibido;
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
	
	
	public int getVidasDelPersonajeJugable() {
		return Vidas;
	}
	
	public EstadoPersonaje getEstadoDelPersonaje() {
		return estadoPersonajeJugable;
	}
	
	
	public int getPuntosDelPersonajeJugable() {
		return PuntosAsociados;
	}
	
	public void AumentarUnaVidaDelPersonajeJugable() {
		Vidas++;
	}
	
	
	private void establecerAtributosPersonajeJugable() {
		Vidas = 3; 
		PuntosAsociados = 0;
		estadoPersonajeJugable = new PersonajePequeño(this);
		nombreJugador = "Jugador1"; //establece este nombre por defecto, el jugador puede cambiar su nombre luego
	}
}
