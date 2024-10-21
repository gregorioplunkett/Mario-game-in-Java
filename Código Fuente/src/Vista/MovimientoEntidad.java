package Vista;
import java.awt.Rectangle;

import Datos.Par;
import Logica.Mapa;

public class MovimientoEntidad {
	
	private Par<Integer,Integer> velocidad;
	private static final  int gravedad = 1;
	public Rectangle ObjetoAMover;;
	ControladorDeColisionesParaPersonajeJugable controladorColision;
	
	public MovimientoEntidad(int velocidadHorizontal,int velocidadVertical, Rectangle ob, Mapa m) {
		velocidad = new Par<Integer,Integer>(velocidadHorizontal,velocidadVertical);
		ObjetoAMover = ob;
		controladorColision = new ControladorDeColisionesParaPersonajeJugable(m);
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
        
        
        //Verifica colisión de PersonajeJugable a los costados izquierdo y derecho
        if (controladorColision.HayColision((int) nuevaX, (int) ObjetoAMover.getY(), (int) ObjetoAMover.getWidth(), (int) ObjetoAMover.getHeight()) ==  false) {
            	//ObjetoAMover.setX(nuevaX); Este tendria que ir pero por ahora no tenemos a PersonajeJugador listo
            	ObjetoAMover.setLocation( (int) nuevaX, (int) ObjetoAMover.getY());
        } else {        	
        	    velocidad.setX(0);
        }
        
        
        
        // Verifica colisión de PersonajeJugable cuando esta en el aire.
        if (controladorColision.HayColision((int) ObjetoAMover.getX(), (int) nuevaY, (int) ObjetoAMover.getWidth(), (int) ObjetoAMover.getHeight()) == false) {
        		//ObjetoAMover.setY( nuevaY); Este tendria que ir pero por ahora no tenemos a PersonajeJugador listo
        	    ObjetoAMover.setLocation( (int) ObjetoAMover.getX(), (int) nuevaY);
        } else {
        	    velocidad.setY(0);
        }
        
      
	}
	
	
	public void aplicarGravedad() {
		velocidad.setY(velocidad.getY() + gravedad);
	}
	
	
	
}
