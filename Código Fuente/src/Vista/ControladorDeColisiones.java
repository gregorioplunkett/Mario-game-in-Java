package Vista;

import java.awt.Rectangle;
import java.util.ArrayList;
import Entidades.Enemigo;
import Entidades.PersonajeJugable;
import Logica.Mapa;
import Plataformas.Plataforma;
import PowerUps.PowerUp;

public class ControladorDeColisiones {
	private ArrayList<Enemigo> MisEnemigos;
	private ArrayList<Plataforma> MisPlataformas;
	private ArrayList<PowerUp> MisPowerUps;

    public ControladorDeColisiones(Mapa mapa) {
        MisEnemigos = mapa.getEnemigos();
        MisPlataformas = mapa.getPlataformas();
        MisPowerUps = mapa.getPowerUps();
    }

    public boolean HayColision(int xDePersonajeJugable, int yDePersonajeJugable, int anchoPersonajeJugable, int altoPersonajeJugable) {
        boolean hayColision = false;
        Rectangle futuraHitboxDePersonajeJugable = new Rectangle(xDePersonajeJugable, yDePersonajeJugable, anchoPersonajeJugable, altoPersonajeJugable);

        
        //Verifico Colisiones con Plataformas
        for (Plataforma plataforma : MisPlataformas) {
            Rectangle hitboxPlataforma = new Rectangle(plataforma.getX(), plataforma.getY(), plataforma.getAncho(), plataforma.getAlto()); 
            
            
            // Verifico si hay colision con alguna Plataforma
            if (futuraHitboxDePersonajeJugable.intersects(hitboxPlataforma)) { 
            	
            	if (esColisionDesdeAbajo(futuraHitboxDePersonajeJugable, hitboxPlataforma)) {


            		
                } else if (esColisionDesdeArriba(futuraHitboxDePersonajeJugable, hitboxPlataforma)) {
                    
                	
                	
                } else if (esColisionDesdeIzquierda(futuraHitboxDePersonajeJugable, hitboxPlataforma)) {


                	
                } else if (esColisionDesdeDerecha(futuraHitboxDePersonajeJugable, hitboxPlataforma)) {


                	
                }
                hayColision = true; 
                break; 
            }
        }

        // Verifico colisiones con Enemigos
        for (Enemigo enemigo : MisEnemigos) {
            Rectangle hitboxEnemigo = new Rectangle(enemigo.getX(), enemigo.getY(), enemigo.getAncho(), enemigo.getAlto());      
            
            
            // Verifico si hay colisión
            if (futuraHitboxDePersonajeJugable.intersects(hitboxEnemigo)) {               
            	if (esColisionDesdeAbajo(futuraHitboxDePersonajeJugable, hitboxEnemigo)) {
                    
            		
            		
                } else if (esColisionDesdeArriba(futuraHitboxDePersonajeJugable, hitboxEnemigo)) {
                    
                	
                	
                } else if (esColisionDesdeIzquierda(futuraHitboxDePersonajeJugable, hitboxEnemigo)) {
                   
                	

                } else if (esColisionDesdeDerecha(futuraHitboxDePersonajeJugable, hitboxEnemigo)) {
                    
                	
                	
                }
                
                hayColision = true; 
                break; 
            }
        }
        
        for (PowerUp power : MisPowerUps) {
            Rectangle hitboxPowerUp = new Rectangle(power.getX(), power.getY(), power.getAncho(), power.getAlto());      
            
            
            // Verifico si hay colisión
            if (futuraHitboxDePersonajeJugable.intersects(hitboxPowerUp)) {               
            	if (esColisionDesdeAbajo(futuraHitboxDePersonajeJugable, hitboxPowerUp)) {
                 
            		
            		
                } else if (esColisionDesdeArriba(futuraHitboxDePersonajeJugable, hitboxPowerUp)) {
                   
                	
                	
                } else if (esColisionDesdeIzquierda(futuraHitboxDePersonajeJugable, hitboxPowerUp)) {
                    
                	
                	
                } else if (esColisionDesdeDerecha(futuraHitboxDePersonajeJugable, hitboxPowerUp)) {


                	
                }
                
                hayColision = true; 
                break; 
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
