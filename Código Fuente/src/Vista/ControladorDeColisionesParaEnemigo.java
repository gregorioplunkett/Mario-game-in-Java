package Vista;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

import Entidades.Enemigo;
import Logica.Mapa;
import Plataformas.BloquePiso;
import Plataformas.Plataforma;
import PowerUps.PowerUp;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public class ControladorDeColisionesParaEnemigo implements ControladorDeColisiones {
	private ArrayList<Plataforma> MisPlataformas;
	private ArrayList<PowerUp> MisPowerUps;
	private CopyOnWriteArrayList<Enemigo> MisEnemigos;
	private Mapa miMapa;
	private ArrayList<BloquePiso> piso;
	private Enemigo enemigoactual;


    public ControladorDeColisionesParaEnemigo (Mapa mapa, Enemigo enemigoActual) {
        MisPlataformas = mapa.getPlataformas();
        MisPowerUps = mapa.getPowerUps();
        MisEnemigos = mapa.getEnemigos();
        miMapa = mapa;
        piso = mapa.getBloquePiso();
        enemigoactual = enemigoActual;
    }
    
    
    public boolean HayColision(int xDeEnemigo, int yDeEnemigo, int anchoEnemigo, int altoEnemigo) {
        boolean hayColision = false;
        Rectangle futuraHitboxDeEnemigo = new Rectangle(xDeEnemigo, yDeEnemigo, anchoEnemigo, altoEnemigo);

        // Verifico colisiones con todos los objetos del mapa
        hayColision = verificarColisionConEnemigos(futuraHitboxDeEnemigo) || verificarColisionConPiso(futuraHitboxDeEnemigo) || verificarColisionConPlataformas(futuraHitboxDeEnemigo) || verificarColisionConPowerUps(futuraHitboxDeEnemigo);

        return hayColision; 
    }
    
    
    public boolean HayColision2(int xDeEnemigo, int yDeEnemigo, int anchoEnemigo, int altoEnemigo) {
        boolean hayColision = false;
        Rectangle futuraHitboxDeEnemigo = new Rectangle(xDeEnemigo, yDeEnemigo, anchoEnemigo, altoEnemigo);

        // Verifico colisiones con todos los objetos del mapa
        hayColision = verificarColisionConEnemigos(futuraHitboxDeEnemigo) || verificarColisionConPlataformas(futuraHitboxDeEnemigo) || verificarColisionConPowerUps(futuraHitboxDeEnemigo);

        return hayColision; 
    }
       
       
    
    private boolean verificarColisionConPiso(Rectangle futuraHitbox) {
    	boolean hayColision = false;
    	Iterator<BloquePiso> itBloquePiso = piso.iterator();
    	        
		while (itBloquePiso.hasNext() && !hayColision) {
			BloquePiso power = itBloquePiso.next();
			Rectangle hitboxPowerUp = new Rectangle(power.getX(), power.getY(), power.getAncho(), power.getAlto());
			if (futuraHitbox.intersects(hitboxPowerUp)) { 
				hayColision = true;
			}
		}
		
      return hayColision; 
      
    }
     
    
    private boolean verificarColisionConPlataformas(Rectangle futuraHitbox) {
        boolean hayColision = false; 
        Iterator<Plataforma> itPlataforma = MisPlataformas.iterator();
        
        while (itPlataforma.hasNext() && !hayColision) {
            Plataforma plataforma = itPlataforma.next();
            Rectangle hitboxPlataforma = new Rectangle(plataforma.getX(), plataforma.getY(), plataforma.getAncho(), plataforma.getAlto()); 

            if (futuraHitbox.intersects(hitboxPlataforma)) {
                hayColision = true;
            }
        }
        return hayColision; 
    }
    
    
    private boolean verificarColisionConEnemigos(Rectangle futuraHitbox) {
        boolean hayColision = false;
        Iterator<Enemigo> itEnemigo = MisEnemigos.iterator();

        while (itEnemigo.hasNext() && !hayColision) {
            Enemigo enemigo = itEnemigo.next();

            //Ignorar el enemigo actual
            if (enemigo == enemigoactual) {
                continue;
            }

            Rectangle hitboxEnemigo = new Rectangle(enemigo.getX(),enemigo.getY(), enemigo.getAncho(), enemigo.getAlto());

            if (futuraHitbox.intersects(hitboxEnemigo)) {
                hayColision = true;
            }
        }

        return hayColision;
    }
    
    private boolean verificarColisionConPowerUps(Rectangle futuraHitbox) {
        boolean hayColision = false;
        Iterator<PowerUp> itPowerUp = MisPowerUps.iterator();
        
        while (itPowerUp.hasNext() && !hayColision) {
            PowerUp power = itPowerUp.next();
            Rectangle hitboxPowerUp = new Rectangle(power.getX(), power.getY(), power.getAncho(), power.getAlto()); 

            if (futuraHitbox.intersects(hitboxPowerUp)) {
                hayColision = true;
            }
        }
        return hayColision; 
    }
    
    private boolean esColisionDesdeArriba(Rectangle enemigo, Rectangle objeto) { 
    	
        return enemigo.y + enemigo.height <= objeto.y + 10; 
        
    }
    
    private boolean esColisionDesdeAbajo(Rectangle enemigo, Rectangle objeto) {
    	
        return enemigo.y >= objeto.y + objeto.height - 10;
        
    }

    private boolean esColisionDesdeIzquierda(Rectangle enemigo, Rectangle objeto) {
    	
        return enemigo.x + enemigo.width <= objeto.x + 10;
        
    }

    private boolean esColisionDesdeDerecha(Rectangle enemigo, Rectangle objeto) {
    	
        return enemigo.x >= objeto.x + objeto.width - 10;
        
    }
    
    public void setMapa(Mapa mapa) {
    	miMapa = mapa;
    }
    
    public enum DireccionColision {
        ARRIBA, ABAJO, IZQUIERDA, DERECHA;
    }

}
