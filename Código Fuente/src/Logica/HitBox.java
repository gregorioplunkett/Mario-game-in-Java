package Logica;

public class HitBox {
	private int posX;
	private int posY;
	private int Ancho;
	private int Alto;
	
	public HitBox(int x, int y, int ancho,int alto) {
		posX = x;
		posY = y;
		Ancho = ancho;
		Alto = alto; 
	}

	public int getPosX() {
		return posX;
	}

	public int getPosY() {
		return posY;
	}

	public int getAncho() {
		return Ancho;
	}

	public int getAlto() {
		return Alto;
	}
	
	public void setPosX(int x) {
		posX = x;
	}
	
	public void setPosY(int y) {
		posY = y;
	}
	
	public void setAncho(int ancho) {
		Ancho = ancho;
	}

	public void setAlto(int alto) {
		Alto = alto;
	}
	
	

}
