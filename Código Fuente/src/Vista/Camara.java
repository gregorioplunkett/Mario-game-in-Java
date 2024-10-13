
package Vista;

public class Camara {
    private int ancho, alto;
    private int x, y; // Posición de la cámara

    public Camara(int ancho, int alto) {
        this.ancho = ancho;
        this.alto = alto;
        this.x = 0;
        this.y = 0;
    }

    public void seguirPersonajeJugable(int objetivoX, int objetivoY) {
        // Centrar la cámara en el objetivo (Mario)
        x = objetivoX - (ancho / 2);
        y = objetivoY - (alto / 2);
        
        // Evitar que la cámara salga de los límites del mapa (opcional)
        // Aquí puedes establecer límites basados en el tamaño del mapa
        x = Math.max(0, x); // No permitir que x sea menor que 0
        y = Math.max(0, y); // No permitir que y sea menor que 0
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
