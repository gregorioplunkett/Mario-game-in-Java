package Datos;

public class Par <E,Y>{
	
	E valorX;
	Y valorY;
	
	public Par(E x, Y y) {
		valorX = x;
		valorY = y;
	}
	
	public E getX() {
		return valorX;
	}
	
	public Y getY() {
		return valorY;
	}
	
	public void setX(E x) {
		valorX = x;
	}
	
	public void setY(Y y) {
		valorY = y;
	}
	
	
	public void getY(Y y) {
		valorY = y;
	}
	
	public String print() {
		return "("+valorX+","+valorY+")";
	}
	
}
