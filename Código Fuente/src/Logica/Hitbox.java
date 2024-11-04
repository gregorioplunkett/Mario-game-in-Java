package Logica;

public class Hitbox {
    private int posX;
    private int posY;
    private int ancho;
    private int alto;

    public Hitbox(int x, int y, int anchoRecibido, int altoRecibido) {
        posX = x;
        posY = y;
        ancho = anchoRecibido;
        alto = altoRecibido; 
    }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public void setPosX(int x) {
        posX = x;
    }

    public void setPosY(int y) {
        posY = y;
    }

    public void setAncho(int anchoRecibido) {
        ancho = anchoRecibido;
    }

    public void setAlto(int altoRecibido) {
        alto = altoRecibido;
    }



}
