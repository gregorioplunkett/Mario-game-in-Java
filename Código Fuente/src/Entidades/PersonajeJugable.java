package Entidades;

import Estados.EstadoPersonaje;
import Fabricas.Sprite;

public class PersonajeJugable extends Entidad {
	private int Vidas;
	private int PuntosAsociados;
	private EstadoPersonaje EstadoMario;
	private int X;
	private int Y;
	private int velocidadX; 
	private final int VelocidadMaxima = 5;
	private Sprite spriteMario;
	
	public PersonajeJugable(int CantVidas, int Puntos, EstadoPersonaje EstadoMario, int X, int Y, Sprite spriteMario) {
		this.Vidas = CantVidas;
		this.PuntosAsociados =  Puntos;
		this.EstadoMario = EstadoMario;
		this.X = X;
		this.Y = Y;
		this.spriteMario = spriteMario;
	}
	
	public void moverDerecha() {
        velocidadX = VelocidadMaxima; 
        X += velocidadX;
    }

    public void moverIzquierda() {
        velocidadX = -VelocidadMaxima; 
        X += velocidadX; 
    }

    public void detenerMovimiento() {
        velocidadX = 0;
    }
    
    public int getX() {
    	return X;
    }
    
    public int getY() {
    	return Y;
    }
}
