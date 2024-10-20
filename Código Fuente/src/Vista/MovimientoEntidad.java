package Vista;
import java.awt.Rectangle;

import Datos.Par;
import Logica.Mapa;

public class MovimientoEntidad {
	
	private Par<Integer,Integer> velocidad;
	private static final  int gravedad = 1;
	public Rectangle ObjetoAMover;;
	ControladorDeColisiones controladorColision;
	
	public MovimientoEntidad(int velocidadHorizontal,int velocidadVertical, Rectangle ob, Mapa m) {
		velocidad = new Par<Integer,Integer>(velocidadHorizontal,velocidadVertical);
		ObjetoAMover = ob;
		controladorColision = new ControladorDeColisiones(m);
	}
	
	public int getVelocidadHorizontal() {
		return velocidad.getX();
	}
	
	public int getVelocidadVertical() {
		return velocidad.getY();
	}
	
	public void setVelocidad(int x,int y) {
		velocidad.setX(x);
		velocidad.setY(y);
	}
	
	public void setVelocidadHorizontal(int x) {
		velocidad.setX(x);
	}
	
	public void setVelocidadVertical(int y) {
		velocidad.setY(y);
	}
	
	public int getSiguientePosX() {
		return ObjetoAMover.x+velocidad.getX();
	}
	
	public int getSiguientePosY() {
		return ObjetoAMover.y+velocidad.getY();
	}
	
	public void mover() {
		//Calcula la nueva posicion que tendra PersonajeJugable con la velocidad Actual
		int nuevaX = getSiguientePosX(); 
        int nuevaY = getSiguientePosY();
        
        //Estan en rojo estos metodos ya que todavia no esta terminado el PersonajeJugable y estamos usando un rectangulo ahora
        //Verifica colisión de PersonajeJugable a los costados izquierdo y derecho
        if (controladorColision.HayColision(nuevaX, ObjetoAMover.getY(), ObjetoAMover.getWidth(), ObjetoAMover.getHeight()) ==  false) {
            	ObjetoAMover.setX(nuevaX);
            	
        }
        
        
        
        // Verifica colisión de PersonajeJugable cuando salta.
        if (controladorColision.HayColision(ObjetoAMover.getX(), nuevaY, ObjetoAMover.getWidth(), ObjetoAMover.getHeight()) == false) {
        		ObjetoAMover.setY(nuevaY);
        }
        
        
	}
	
	
	public void aplicarGravedad() {
		int nuevaY = getSiguientePosY();
		
		//Si Personaje Jugable va cayendo y no hay nada, sigue actualizando la caida
	    if (controladorColision.HayColision(ObjetoAMover.getX(), nuevaY,ObjetoAMover.getWidth(),ObjetoAMover.getHeight()) == false) {	                                                          	        
	    	
	    		velocidad.setY(velocidad.getY() + gravedad);
	    		    	
	    } else {
	    		    	
	        	// Si caigo y hay una plataforma la velocidad se pone en 0, por ende PersonajeJugable quedara quieto en el lugar
	        	velocidad.setY(0);
	        	        
	    }
	}
	
	
	
}
