
package Vista;
import java.awt.Rectangle;

import ControladoraDeColisiones.ControladorDeColisiones;
import Datos.Par;
import Entidades.Entidad;
import Fabricas.Sprite;
import Logica.HitBox;
import Logica.Mapa;

public class MovimientoEntidad {
	
	private Par<Integer,Integer> velocidad;
	private static final  int gravedad = 1;
	private ControladorDeColisiones miControlador;
	private HitBox EntidadAMover;
		
	public MovimientoEntidad(int velocidadHorizontal,int velocidadVertical,HitBox entidadRecibida) {
		velocidad = new Par<Integer, Integer>(velocidadHorizontal,velocidadVertical);
		EntidadAMover = entidadRecibida;
		
	}
		
	public void setControladorDeColisiones(ControladorDeColisiones controladorRecibido) {
		miControlador = controladorRecibido;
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
	
	public int getPosFuturaY() {
		return (EntidadAMover.getPosY() + velocidad.getY());
	}
	 
	public void mover() {
		//checkColision();	
		int nuevaX = EntidadAMover.getPosX() + velocidad.getX();
        int nuevaY = EntidadAMover.getPosY() + velocidad.getY();

        if (!miControlador.buscarYAplicarColision(nuevaX, EntidadAMover.getPosY() , EntidadAMover.getAncho(), EntidadAMover.getAlto())) {
        	
        			EntidadAMover.setPosX(nuevaX);
        			
       	} else {
        		
       			//setVelocidadHorizontal(0);
        		
        }


        if (!miControlador.buscarYAplicarColision(EntidadAMover.getPosX(), nuevaY , EntidadAMover.getAncho(), EntidadAMover.getAlto())) {
            	
            		EntidadAMover.setPosY(nuevaY); 
            		
            		
        } else {	 
        		
        		setVelocidadVertical(0);
        			
        }	
        
	}
	
	private void checkColision() {
		int posFuturaY = EntidadAMover.getPosY() + velocidad.getY();
		if(posFuturaY > 535 && velocidad.getY() > 0) {
			
			setVelocidadVertical(0);

		}
	}

	public void aplicarGravedad() {

			velocidad.setY(velocidad.getY() + gravedad);
			

	}
	
    public HitBox getEntidad() {
    	return EntidadAMover;
    }
    
    public ControladorDeColisiones getControladorDeColisiones() {
		return miControlador;
	}
    
    
	
}
