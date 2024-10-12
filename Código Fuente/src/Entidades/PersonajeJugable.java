package Entidades;

import Estados.EstadoPersonaje;
import Fabricas.Sprite;

public class PersonajeJugable extends Entidad {
	private int Vidas;
	private int PuntosAsociados;
<<<<<<< HEAD
	private EstadoPersonaje EstadoMario;
=======
>>>>>>> 04ce607219360eeaad8e154dad7240be06cf3ddd
	private int X;
	private int Y;
	private int velocidadX; 
	private final int VelocidadMaxima = 5;
	private Sprite spriteMario;
	
	public PersonajeJugable(Sprite spriteMario,int X, int Y,int CantVidas,int Puntos) {
		this.Vidas = CantVidas;
		this.PuntosAsociados =  Puntos;;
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
