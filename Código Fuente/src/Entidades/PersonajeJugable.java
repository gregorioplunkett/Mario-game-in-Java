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

	public PersonajeJugable(Sprite spriteMario,int X, int Y,int CantVidas) {
		this.Vidas = CantVidas;
		this.X = X;
		this.Y = Y;
		this.spriteMario = spriteMario;
		PuntosAsociados = 0;
		estadoPersonajeJugable = new MarioPequeño();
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
