package ControladoraDeColisiones;



import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Entidades.BolaDeFuego;
import Entidades.Enemigo;

import Logica.Mapa;
import Plataformas.BloquePiso;
import Plataformas.Plataforma;
import PowerUps.PowerUp;

public class ControladorDeColisionesBolaDeFuego implements ControladorDeColisiones {
	private CopyOnWriteArrayList<Plataforma> misPlataformas;
	private CopyOnWriteArrayList<PowerUp> misPowerUps;
	private CopyOnWriteArrayList<Enemigo> misEnemigos;

	private Mapa miMapa;
	private CopyOnWriteArrayList<BloquePiso> miPiso;
	private BolaDeFuego miBola;
	
    public ControladorDeColisionesBolaDeFuego (Mapa mapa, BolaDeFuego bolaDeFuegoRecibida) {
        misPlataformas = mapa.getPlataformas();
        misPowerUps = mapa.getPowerUps();
        misEnemigos = mapa.getEnemigos();
        miMapa = mapa;
        miPiso = mapa.getBloquePiso();
        miBola = bolaDeFuegoRecibida;
    } 
   
    public boolean buscarYAplicarColision(int x, int y, int ancho, int alto) {
        boolean hayColision = false;
        Rectangle futuraHitbox = new Rectangle(x, y, ancho, alto);
        hayColision = buscarYAplicarColisionConEnemigos(x,y,ancho,alto) || buscarYAplicarColisionConPlataformas(x,y,ancho,alto);
        return hayColision; 
    }
    
       
    public boolean buscarYAplicarColisionConPlataformas(int x, int y, int ancho, int alto) {
        boolean hayColision = false; 
        Iterator<Plataforma> itPlataforma = misPlataformas.iterator();
        Rectangle futuraHitbox = new Rectangle(x, y, ancho, alto);        
        while (itPlataforma.hasNext() && !hayColision) {
            Plataforma plataforma = itPlataforma.next();
            Rectangle hitboxPlataforma = new Rectangle(plataforma.getX(), plataforma.getY(), plataforma.getAncho(), plataforma.getAlto()); 
            if (futuraHitbox.intersects(hitboxPlataforma)) {
                hayColision = true;
                miMapa.EliminarBolaDeFuego(miBola);
            }
        }
        return hayColision; 
    }
    
    public boolean buscarYAplicarColisionConEnemigos(int x, int y, int ancho, int alto) {
        boolean hayColision = false;
        int puntosDeEnemigo = 0;
        Rectangle futuraHitbox = new Rectangle(x, y, ancho, alto);        
        Iterator<Enemigo> itEnemigo = misEnemigos.iterator();
        while (itEnemigo.hasNext() && !hayColision) {
            Enemigo enemigo = itEnemigo.next();
            Rectangle hitboxEnemigo = new Rectangle(enemigo.getX(),enemigo.getY(), enemigo.getAncho(), enemigo.getAlto());
            if (futuraHitbox.intersects(hitboxEnemigo)) {
            	enemigo.accept(miBola, DireccionColision.ABAJO);        	
            	if(!enemigo.estaVivo()) {
            		miMapa.QuitarEnemigo(enemigo);
            	}
            	miMapa.EliminarBolaDeFuego(miBola);
                hayColision = true;
            }
        }
        return hayColision;
    }
    
    
    public boolean esColisionDesdeArriba(Rectangle enemigo, Rectangle objeto) {     	
        return enemigo.y + enemigo.height <= objeto.y + 10;         
    }
    
    public boolean esColisionDesdeAbajo(Rectangle enemigo, Rectangle objeto) {    	
        return enemigo.y >= objeto.y + objeto.height - 10;        
    }
    
    public boolean esColisionDesdeIzquierda(Rectangle enemigo, Rectangle objeto) {    	
        return enemigo.x + enemigo.width <= objeto.x + 10;       
    }
    
    public boolean esColisionDesdeDerecha(Rectangle enemigo, Rectangle objeto) {    	
        return enemigo.x >= objeto.x + objeto.width - 10;        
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

	public boolean hayColision2(int x, int y, int ancho, int alto) {
		return false;
	}

	public boolean buscarYAplicarColisionConPowerUps(int x, int y, int ancho, int alto) {
		return false;
	}

	public boolean buscarYAplicarColisionConPiso(int x, int y, int ancho, int alto) {
		return false;
	}
	    
}

