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
	private int Vidas;
	private int PuntosAsociados;
	private int X;
	private int Y;
	private int velocidadX; 
	private final int VelocidadMaxima = 5;
	private Sprite spriteMario;
	private EstadoPersonaje estadoPersonajeJugable;
	private int orientacion; //0 si el personaje mira a la izquierda, 1 si mira a la derecha
	private String nombreJugador;


	public PersonajeJugable(Sprite spriteMario,int X, int Y,int CantVidas) {
		super(spriteMario, X, Y);
		this.Vidas = CantVidas; 
		//this.X = X;
		//this.Y = Y;                         //quitar esto?  El constructor se hace con super 
		//this.spriteMario = spriteMario;
		PuntosAsociados = 0;
		estadoPersonajeJugable = new PersonajePequeño(this);
		orientacion = 1;
		nombreJugador = "Jugador1"; //establece este nombre por defecto, el jugador puede cambiar su nombre luego
	}
	
	public void moverDerecha() {
        velocidadX = VelocidadMaxima; 
        X += velocidadX;
		orientacion = 1;
    }

    public void moverIzquierda() {
        velocidadX = -VelocidadMaxima; 
        X += velocidadX; 
		orientacion = 0;
    }

    public void detenerMovimiento() {
        velocidadX = 0;
    }
    
    public void setNombreJugador(String s) {
    	nombreJugador = s;  	
    }
    
    public int getX() {
    	return X;
    }
    
    public int getY() {
    	return Y;
    }
	public int getOrientacion(){
		return orientacion;
	}
	
	public int getPuntos() {
		return PuntosAsociados;
	}
	
	public String getNombreJugador() {
		return nombreJugador;
	}
	
}
