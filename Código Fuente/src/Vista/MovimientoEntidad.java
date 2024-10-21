package Vista;
import java.awt.Rectangle;

import Datos.Par;
import Entidades.Entidad;
import Fabricas.Sprite;
import Logica.HitBox;
import Logica.Mapa;

public class MovimientoEntidad {
	
	private Par<Integer,Integer> velocidad;
	private static final  int gravedad = 1;
	
	public HitBox EntidadAMover;;
	
	
	public MovimientoEntidad(int x,int y,HitBox entidadRecibida) {
		velocidad = new Par<Integer, Integer>(0,0);
		EntidadAMover = entidadRecibida;
		System.out.println(EntidadAMover.getPosX());
		System.out.println(EntidadAMover.getPosY());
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
		return (EntidadAMover.getPosY()+velocidad.getY());
	}
	public void mover() {
		int posFuturaX = EntidadAMover.getPosX()+velocidad.getX();
		int posFuturaY = EntidadAMover.getPosY()+velocidad.getY();
		System.out.println("velocidad antes de todo"+velocidad.print());
		System.out.println("antes:"+EntidadAMover.getPosX()+" "+EntidadAMover.getPosY());
		//System.out.println("Despues:"+posFuturaX+" "+posFuturaY);
		checkColision(posFuturaX,posFuturaY);
		posFuturaX = EntidadAMover.getPosX()+velocidad.getX();
		posFuturaY = EntidadAMover.getPosY()+velocidad.getY();
		EntidadAMover.setPosX(posFuturaX);
		EntidadAMover.setPosY(posFuturaY);
		System.out.println("Despues de todo:"+posFuturaX+" "+posFuturaY);
	}
	
	private void checkColision(int posFuturaX, int posFuturaY) {
		if(posFuturaX<=0) {
			setVelocidadHorizontal(0);
		}
		if(posFuturaY>=557 && velocidad.getY()>0) {
			setVelocidadVertical(0);
		}
	}

	public void aplicarGravedad() {
			velocidad.setY(velocidad.getY() + gravedad);
	}
	
	
	
	
}
