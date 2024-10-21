
package Vista;

import Entidades.PersonajeJugable;

public class Camara {
    private int anchoCamara, altoCamara;
    private int x, y;
    private int limiteIzquierdoCamara;
    private int limiteDerechoCamara;

    public Camara(int ancho, int alto) {
        anchoCamara = ancho;
        altoCamara = alto;
        this.x = 0;
        this.y = 0;
        limiteIzquierdoCamara = 0;
        limiteDerechoCamara = 10152;
    }

    public void seguirPersonajeJugable(int posicionPersonajeX) {
    	x = posicionPersonajeX;
        x = centraLaCamaraEnPersonajeJugable(x);  
        x  = verificaQueCamaraNoSeVayaAlaIzquierdaLimiteMapa(x); 
        x = verificaQueCamaraNoSeVayaAlaDerechaLimiteMapa(x);
    }
    
    public int centraLaCamaraEnPersonajeJugable(int posicionPersonajeX) {  
    	int retornarX = x;
    	if (posicionPersonajeX > x + (anchoCamara / 2)) {
            retornarX = posicionPersonajeX - (anchoCamara / 2);
        }
    	return retornarX;
    }
    
    public int verificaQueCamaraNoSeVayaAlaIzquierdaLimiteMapa(int x) {
    	return Math.max(limiteIzquierdoCamara,x);
    }
    
    public int verificaQueCamaraNoSeVayaAlaDerechaLimiteMapa(int x) {
    	return Math.min(x,limiteDerechoCamara);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
