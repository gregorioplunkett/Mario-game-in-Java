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
	
	private Mapa miMapa;
	
    public ControladorDeColisionesParaPersonajeJugable (Mapa mapa) {
        MisEnemigos = mapa.getEnemigos();
        MisPlataformas = mapa.getPlataformas();
        MisPowerUps = mapa.getPowerUps();
        personajejugable = mapa.getPersonajeJugable();
        miMapa = mapa;
        personajejugable = mapa.getPersonajeJugable();
    }
    
    public void setMapa(Mapa mapa) {
    	miMapa = mapa;
    }
    
    
    	
    	    public boolean HayColision(int xDePersonajeJugable, int yDePersonajeJugable, int anchoPersonajeJugable, int altoPersonajeJugable) {
    	        boolean hayColision = false;
    	        Rectangle futuraHitboxDePersonajeJugable = new Rectangle(xDePersonajeJugable, yDePersonajeJugable, anchoPersonajeJugable, altoPersonajeJugable);
    	        
    	        //Verifico Colisiones con Plataformas
    	        for (Plataforma plataforma : MisPlataformas) {
    	        	
//    	            Rectangle hitboxPlataforma = plataforma.getHitbox(); 
    	            Rectangle hitboxPlataforma = new Rectangle(plataforma.getX(), plataforma.getY(), plataforma.getAncho(), plataforma.getAlto()); 
    	            
    	            // Verifico si hay colision con alguna Plataforma
    	            if (futuraHitboxDePersonajeJugable.intersects(hitboxPlataforma)) { 
    	            	
    	                if (futuraHitboxDePersonajeJugable.y >= hitboxPlataforma.y + hitboxPlataforma.height - 10) {
    	                	
    	                	
    	                    //System.out.println("Colision desde abajo con Plataforma, si entra en este if, ocurrio una colision desde abajo asi que aca pondre algo de accept");
    	                                
    	                }
    	                hayColision = true; 
    	                break; 
    	            }
    	        }
    	        // Verifico colisiones con Enemigos
    	        for (Enemigo enemigo : MisEnemigos) {
    	        	Rectangle hitboxEnemigo = new Rectangle(enemigo.getX(), enemigo.getY(), enemigo.getAncho(), enemigo.getAlto()); 
//    	            Rectangle hitboxEnemigo = enemigo.getHitbox();      
    	            
    	            
    	            // Verifico si hay colisión
    	            if (futuraHitboxDePersonajeJugable.intersects(hitboxEnemigo)) {               
    	                if (futuraHitboxDePersonajeJugable.y + futuraHitboxDePersonajeJugable.height <= hitboxEnemigo.y + 10) {
    	                	
    	                    //System.out.println("Colision desde arriba con Enemigo");
    	                	
    	                }  else if (futuraHitboxDePersonajeJugable.x + futuraHitboxDePersonajeJugable.width <= hitboxEnemigo.x + 10) {
    	                	
    	                    //System.out.println("Colision desde el lado izquierdo con Enemigo");
    	                	
    	                } else if (futuraHitboxDePersonajeJugable.x >= hitboxEnemigo.x + hitboxEnemigo.width - 10) {
    	                	
    	                    //System.out.println("Colision desde el lado derecho con Obstaculo2");
    	                	
    	                }
    	                
    	                hayColision = true; 
    	                break; 
    	            }
    	        }
    	        
    	        for (PowerUp power : MisPowerUps) {
    	        Rectangle hitboxPowerUp = new Rectangle(power.getX(), power.getY(), power.getAncho(), power.getAlto());
//    	            Rectangle hitboxPowerUp = power.getHitbox();      
    	            
    	            
    	            // Verifico si hay colisión
    	            if (futuraHitboxDePersonajeJugable.intersects(hitboxPowerUp)) {               
    	                if (futuraHitboxDePersonajeJugable.y + futuraHitboxDePersonajeJugable.height <= hitboxPowerUp.y + 10) {
    	                	
    	                    //System.out.println("Colision desde arriba con un PowerUp");
    	                	//Aca iria algun accept
    	                	
    	                	
    	                }  else if (futuraHitboxDePersonajeJugable.x + futuraHitboxDePersonajeJugable.width <= hitboxPowerUp.x + 10) {
    	                	
    	                    //System.out.println("Colision desde el lado izquierdo con PowerUp");
    	                	
    	                	
    	                } else if (futuraHitboxDePersonajeJugable.x >= hitboxPowerUp.x + hitboxPowerUp.width - 10) {
    	                	
    	                    //System.out.println("Colision desde el lado derecho con PowerUp");
    	                	
    	                }
    	                
    	                hayColision = true; 
    	                break; 
    	            }
    	        }
    	                                               
    	        return hayColision; 
    	    }
    
