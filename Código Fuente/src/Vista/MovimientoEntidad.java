package Vista;

import ControladoraDeColisiones.ControladorDeColisiones;
import Datos.Par;
import Logica.Hitbox;

public class MovimientoEntidad {
	
	private Par<Integer,Integer> velocidad;
	private static final  int gravedad = 1;
	private ControladorDeColisiones miControlador;
	private Hitbox entidadAMover;
		
	public MovimientoEntidad(int velocidadHorizontal,int velocidadVertical,Hitbox entidadRecibida) {
	    velocidad = new Par<Integer, Integer>(velocidadHorizontal,velocidadVertical);
	    entidadAMover = entidadRecibida;
		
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
		return (entidadAMover.getPosY() + velocidad.getY());
	}
	 
	public void mover() {	
		int nuevaX = entidadAMover.getPosX() + velocidad.getX();
        int nuevaY = entidadAMover.getPosY() + velocidad.getY();
        
    	boolean hayColisionX = miControlador.procesarEfectosColisionConPiso(nuevaX, entidadAMover.getPosY() , entidadAMover.getAncho(), entidadAMover.getAlto()) || miControlador.procesarEfectosColisionPlataformasYDevolverDeteccion(nuevaX, entidadAMover.getPosY() , entidadAMover.getAncho(), entidadAMover.getAlto())||miControlador.procesarEfectosColisionEnemigosYDevolverDeteccion(nuevaX, entidadAMover.getPosY() , entidadAMover.getAncho(), entidadAMover.getAlto());
        if (!hayColisionX) {  
        			miControlador.procesarEfectosColisionConPowerUpsYDevolverDeteccion(nuevaX, entidadAMover.getPosY() , entidadAMover.getAncho(), entidadAMover.getAlto());
        		    entidadAMover.setPosX(nuevaX);       			
       	} 
        
    	boolean hayColisionY = miControlador.procesarEfectosColisionConPiso(entidadAMover.getPosX(), nuevaY , entidadAMover.getAncho(), entidadAMover.getAlto()) || miControlador.procesarEfectosColisionPlataformasYDevolverDeteccion(entidadAMover.getPosX(), nuevaY , entidadAMover.getAncho(), entidadAMover.getAlto())||miControlador.procesarEfectosColisionEnemigosYDevolverDeteccion(entidadAMover.getPosX(), nuevaY , entidadAMover.getAncho(), entidadAMover.getAlto());
        if (!hayColisionY) {            	
        		miControlador.procesarEfectosColisionConPowerUpsYDevolverDeteccion(entidadAMover.getPosX(), nuevaY , entidadAMover.getAncho(), entidadAMover.getAlto());
        		entidadAMover.setPosY(nuevaY);             		            		
        } else {	 		
        		setVelocidadVertical(0);       			
        }	        
	}
	
	private void checkColision() {
		int posFuturaY = entidadAMover.getPosY() + velocidad.getY();
		if(posFuturaY > 535 && velocidad.getY() > 0) {	
			setVelocidadVertical(0);
		}
	}

	public void aplicarGravedad() {
			velocidad.setY(velocidad.getY() + gravedad);			
	}
	
    public Hitbox getEntidad() {
    	return entidadAMover;
    }
    
    public ControladorDeColisiones getControladorDeColisiones() {
		return miControlador;
	}
	
}
