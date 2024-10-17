package Vista;
import Datos.Par;

public class MovimientoEntidad {
	
	private Par<Integer,Integer> velocidad;
	private static final  int gravedad = 1;
	public int posXDelObjetoAMover;
	public int posYDelObjetoAMover;
	public PantallaDeJuego pantallaDeJuegoAsociada;
	
	
	public MovimientoEntidad(int velocidadHorizontal,int velocidadVertical, int posX,int posY, PantallaDeJuego p ) {
		velocidad = new Par<Integer,Integer>(velocidadHorizontal,velocidadVertical);
		posXDelObjetoAMover = posX;
		posYDelObjetoAMover = posY;
		pantallaDeJuegoAsociada = p;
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
		return posXDelObjetoAMover+velocidad.getX();
	}
	
	public int getSiguientePosY() {
		return posYDelObjetoAMover+velocidad.getY();
	}
	
	public void mover() { //TO DO: reemplazar los ifs por chequeo de colision correspondiente
		if(getSiguientePosX()>=pantallaDeJuegoAsociada.getLimiteMapaDerecho()) {
			setVelocidadHorizontal(0);
		}
		if(getSiguientePosY()>=557) {
			setVelocidadVertical(0);
		}
		pantallaDeJuegoAsociada.setPosXPersonaje(posXDelObjetoAMover+getVelocidadVertical());
		pantallaDeJuegoAsociada.setPosYPersonaje(posYDelObjetoAMover+getVelocidadHorizontal());
	}
	
	
	public void aplicarGravedad() {
		velocidad.setY(velocidad.getY() + gravedad);
	}
	
	
	
}
