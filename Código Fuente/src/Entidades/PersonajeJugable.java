package Entidades;

import Estados.EstadoPersonaje;
import Estados.MarioPequeño;
import Fabricas.Sprite;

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
	


	public PersonajeJugable(Sprite spriteMario,int X, int Y,int CantVidas) {
		super(spriteMario, X, Y);
		this.Vidas = CantVidas; 
		//this.X = X;
		//this.Y = Y;                         //quitar esto?  El constructor se hace con super 
		//this.spriteMario = spriteMario;
		PuntosAsociados = 0;
		estadoPersonajeJugable = new MarioPequeño();
		orientacion = 1;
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
    
    public int getX() {
    	return X;
    }
    
    public int getY() {
    	return Y;
    }
	public int getOrientacion(){
		return orientacion;
	}
}
