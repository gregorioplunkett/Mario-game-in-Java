package Vista;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Iterator;

import Entidades.Enemigo;
import Entidades.PersonajeJugable;
import Logica.Mapa;
import Plataformas.Plataforma;
import PowerUps.PowerUp;

public class ControladorDeColisionesParaPersonajeJugable {
	private ArrayList<Enemigo> MisEnemigos;
	private ArrayList<Plataforma> MisPlataformas;
	private ArrayList<PowerUp> MisPowerUps;
	private PersonajeJugable personajejugable;
	
	
    public ControladorDeColisionesParaPersonajeJugable (Mapa mapa) {
        MisEnemigos = mapa.getEnemigos();
        MisPlataformas = mapa.getPlataformas();
        MisPowerUps = mapa.getPowerUps();
        personajejugable = mapa.getPersonajeJugable();
    }
    
    public boolean HayColision(int x, int y, int anchoJugador, int altoJugador) {
        boolean hayColision = false;
        Rectangle futuraHitboxDeJugador = new Rectangle(x, y, anchoJugador, altoJugador);

        // Verifico colisiones con todos los objetos del mapa
        hayColision = verificarColisionConPlataformas(futuraHitboxDeJugador);
        hayColision = verificarColisionConEnemigos(futuraHitboxDeJugador);
        hayColision = verificarColisionConPowerUps(futuraHitboxDeJugador);
        
        return hayColision; 
    }
    
    
    private boolean verificarColisionConPlataformas(Rectangle futuraHitbox) {
        boolean hayColision = false;
        Iterator<Plataforma> itPlataforma = MisPlataformas.iterator();
        
        while (itPlataforma.hasNext() && !hayColision) {
            Plataforma plataforma = itPlataforma.next();
            Rectangle hitboxPlataforma = new Rectangle(plataforma.getX(), plataforma.getY(), plataforma.getAncho(), plataforma.getAlto()); 

            if (futuraHitbox.intersects(hitboxPlataforma)) {
            	if (esColisionDesdeAbajo(futuraHitbox, hitboxPlataforma)) {
            		
         		    plataforma.accept(personajejugable.getEstadoDelPersonaje(), "arriba");
         		            		            
                } else if (esColisionDesdeArriba(futuraHitbox, hitboxPlataforma)) {
                	
             	    plataforma.accept(personajejugable.getEstadoDelPersonaje(), "abajo");
             	
                }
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
            Rectangle hitboxEnemigo = new Rectangle(enemigo.getX(), enemigo.getY(), enemigo.getAncho(), enemigo.getAlto()); 

            if (futuraHitbox.intersects(hitboxEnemigo)) {
            	if (esColisionDesdeArriba(hitboxEnemigo, hitboxEnemigo)) {
                  	
        		    enemigo.accept(personajejugable.getEstadoDelPersonaje(), "arriba");
            	
            	} else if (esColisionDesdeIzquierda(hitboxEnemigo, hitboxEnemigo)) {

            	    enemigo.accept(personajejugable.getEstadoDelPersonaje(), "izquierda");
            	                   	    
            	} else if (esColisionDesdeDerecha(hitboxEnemigo, hitboxEnemigo)) {
            	
            	    enemigo.accept(personajejugable.getEstadoDelPersonaje(), "derecha");
            	    
            }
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
            	if (esColisionDesdeAbajo(futuraHitbox, hitboxPowerUp)) {
                    
        			power.accept(personajejugable.getEstadoDelPersonaje(), "abajo");
        		
            	} else if (esColisionDesdeArriba(futuraHitbox, hitboxPowerUp)) {
               
            		power.accept(personajejugable.getEstadoDelPersonaje(), "arriba");
            	
            	} else if (esColisionDesdeIzquierda(futuraHitbox, hitboxPowerUp)) {
                
            		power.accept(personajejugable.getEstadoDelPersonaje(), "izquierda");
            	
            	} else if (esColisionDesdeDerecha(futuraHitbox, hitboxPowerUp)) {
            
            		power.accept(personajejugable.getEstadoDelPersonaje(), "derecha");
            	
            }
                hayColision = true;
            }
        }
        return hayColision; 
    }
    
    
    private boolean esColisionDesdeArriba(Rectangle personaje, Rectangle objeto) { 
    	
        return personaje.y + personaje.height <= objeto.y + 10; 
        
    }
    
    private boolean esColisionDesdeAbajo(Rectangle personaje, Rectangle objeto) {
    	
        return personaje.y >= objeto.y + objeto.height - 10;
    }

    private boolean esColisionDesdeIzquierda(Rectangle personaje, Rectangle objeto) {
    	
        return personaje.x + personaje.width <= objeto.x + 10;
        
    }

    private boolean esColisionDesdeDerecha(Rectangle personaje, Rectangle objeto) {
    	
        return personaje.x >= objeto.x + objeto.width - 10;
        
    }
    
}
