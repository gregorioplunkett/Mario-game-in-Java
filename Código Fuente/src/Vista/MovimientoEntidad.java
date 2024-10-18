package Vista;
import java.awt.Rectangle;

import Datos.Par;

public class MovimientoEntidad {
	
	private Par<Integer,Integer> velocidad;
	private static final  int gravedad = 1;
	public Rectangle ObjetoAMover;;
	
	public MovimientoEntidad(int velocidadHorizontal,int velocidadVertical, Rectangle ob ) {
		velocidad = new Par<Integer,Integer>(velocidadHorizontal,velocidadVertical);
		ObjetoAMover = ob;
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
	
	public void mover() { //TO DO: reemplazar los ifs por chequeo de colision correspondiente
		/*if(getSiguientePosX()>=1000) {
			setVelocidadHorizontal(0);
		}*/
		if(getSiguientePosY()>=557) {
			setVelocidadVertical(0);
		}
		ObjetoAMover.setLocation(getSiguientePosX(), getSiguientePosY());
	}
	
	
	public void aplicarGravedad() {
		velocidad.setY(velocidad.getY() + gravedad);
	}
	
	
	
}
