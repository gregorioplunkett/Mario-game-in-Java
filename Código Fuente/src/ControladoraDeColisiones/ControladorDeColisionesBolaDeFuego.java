package ControladoraDeColisiones;

import java.awt.Rectangle;
import java.util.Iterator;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Entidades.BolaDeFuego;
import Entidades.Enemigo;
import Logica.Mapa;
import Plataformas.BloquePiso;
import Plataformas.Plataforma;

public class ControladorDeColisionesBolaDeFuego extends ControladorDeColisiones {
	private BolaDeFuego miBola;
	
    public ControladorDeColisionesBolaDeFuego (Mapa mapa, BolaDeFuego bolaDeFuegoRecibida) {
    	super(mapa);
        miBola = bolaDeFuegoRecibida;
    } 
   
    public boolean procesarEfectosColisionYDevolverDeteccion(int x, int y, int ancho, int alto) {
        boolean hayColision = false;
        hayColision = procesarEfectosColisionEnemigosYDevolverDeteccion(x,y,ancho,alto) || procesarEfectosColisionPlataformasYDevolverDeteccion(x,y,ancho,alto);
        return hayColision; 
    }
    
       
    public boolean procesarEfectosColisionPlataformasYDevolverDeteccion(int x, int y, int ancho, int alto) {
        boolean hayColision = false; 
        Iterator<Plataforma> itPlataforma = misPlataformas.iterator();
        Rectangle futuraHitbox = new Rectangle(x, y, ancho, alto);        
        while (itPlataforma.hasNext() && !hayColision) {
            Plataforma plataforma = itPlataforma.next();
            Rectangle hitboxPlataforma = new Rectangle(plataforma.getX(), plataforma.getY(), plataforma.getAncho(), plataforma.getAlto()); 
            if (futuraHitbox.intersects(hitboxPlataforma)) {
            	plataforma.accept(miBola, null);
                hayColision = true;
                miMapa.eliminarBolaDeFuego(miBola);
            }
        }
        return hayColision; 
    }
    
    public boolean procesarEfectosColisionEnemigosYDevolverDeteccion(int x, int y, int ancho, int alto) {
        boolean hayColision = false;
        Rectangle futuraHitbox = new Rectangle(x, y, ancho, alto);        
        Iterator<Enemigo> itEnemigo = misEnemigos.iterator();
        while (itEnemigo.hasNext() && !hayColision) {
            Enemigo enemigo = itEnemigo.next();
            Rectangle hitboxEnemigo = new Rectangle(enemigo.getX(),enemigo.getY(), enemigo.getAncho(), enemigo.getAlto());
            if (futuraHitbox.intersects(hitboxEnemigo)) {
            	enemigo.accept(miBola, DireccionColision.ABAJO);        	
            	if(!enemigo.estaVivo()) {
            		miMapa.quitarEnemigo(enemigo);
            	}
            	miMapa.eliminarBolaDeFuego(miBola);
                hayColision = true;
            }
        }
        return hayColision;
    }
    
    
    public boolean esColisionDesdeArriba(Rectangle enemigo, Rectangle objeto) {     	
        return enemigo.y + enemigo.height <= objeto.y + miBola.getMovimientoDeBolaDeFuego().getVelocidadVertical();         
    }
    
    public boolean esColisionDesdeAbajo(Rectangle enemigo, Rectangle objeto) {    	
        return enemigo.y >= objeto.y + objeto.height + miBola.getMovimientoDeBolaDeFuego().getVelocidadVertical();        
    }
    
    public boolean esColisionDesdeIzquierda(Rectangle enemigo, Rectangle objeto) {    	
        return enemigo.x + enemigo.width <= objeto.x + miBola.getMovimientoDeBolaDeFuego().getVelocidadHorizontal();       
    }
    
    public boolean esColisionDesdeDerecha(Rectangle enemigo, Rectangle objeto) {    	
        return enemigo.x >= objeto.x + objeto.width + miBola.getMovimientoDeBolaDeFuego().getVelocidadHorizontal();        
    }
    
    public void setMapa(Mapa mapa) {
    	miMapa = mapa;
    }
      
	public boolean hayColisionConPlataformas(int x, int y, int anchoJugador, int altoJugador) {
		return false;
	}
	
	public boolean hayColisionConEnemigos(int x, int y, int anchoJugador, int altoJugador) {
		return false;
	}
	
	public boolean hayColisionConPowerUps(int x, int y, int anchoJugador, int altoJugador) {
		return false;
	}
	
	public boolean hayColisionConPiso(int x, int y, int anchoJugador, int altoJugador) {
		return false;
	}

	public boolean procesarEfectosColisionConPowerUpsYDevolverDeteccion(int x, int y, int ancho, int alto) {
		return false;
	}

	public boolean procesarEfectosColisionConPisoYDevolverDeteccion(int x, int y, int ancho, int alto) {
		boolean hayColision = false; 
	    Iterator<BloquePiso> itPiso = miPiso.iterator();
	        Rectangle futuraHitbox = new Rectangle(x, y, ancho, alto);        
	        while (itPiso.hasNext() && !hayColision) {
	            Plataforma piso = itPiso.next();
	            Rectangle hitboxPiso = new Rectangle(piso.getX(), piso.getY(), piso.getAncho(), piso.getAlto()); 
	            if (futuraHitbox.intersects(hitboxPiso)) {
	            	hayColision = true;
	            	if(this.esColisionDesdeArriba(futuraHitbox, hitboxPiso)) {
	            		piso.accept(miBola, DireccionColision.ARRIBA);
	            	}
	            }
	        }
	    return false; //no hace falta que la bola de fuego detenga su movimiento al chocar con el piso, por eso se devuelve falsa la deteccion
	}
	    
}

