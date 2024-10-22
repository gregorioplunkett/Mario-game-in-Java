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
        
    }
    
    public void setMapa(Mapa mapa) {
    	miMapa = mapa;
    }
    
    public PersonajeJugable getPersonajeJugable() {
    	return personajejugable;
    }
    
    		
    public enum DireccionColision {
        ARRIBA, ABAJO, IZQUIERDA, DERECHA;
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
    	                	
    	                	plataforma.accept(personajejugable, DireccionColision.ABAJO);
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
    	                	enemigo.accept(personajejugable, DireccionColision.ARRIBA);
    	                	
    	                }  else if (futuraHitboxDePersonajeJugable.x + futuraHitboxDePersonajeJugable.width <= hitboxEnemigo.x + 10) {
    	                	
    	                    //System.out.println("Colision desde el lado izquierdo con Enemigo");
    	                	enemigo.accept(personajejugable, DireccionColision.IZQUIERDA);
    	                	
    	                } else if (futuraHitboxDePersonajeJugable.x >= hitboxEnemigo.x + hitboxEnemigo.width - 10) {
    	                	
    	                    //System.out.println("Colision desde el lado derecho con Obstaculo2");
    	                	enemigo.accept(personajejugable, DireccionColision.DERECHA);
    	                	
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
    	                	power.accept(personajejugable, DireccionColision.ARRIBA);
    	                	MisPowerUps.remove(power);
    	                	
    	                }  else if (futuraHitboxDePersonajeJugable.x + futuraHitboxDePersonajeJugable.width <= hitboxPowerUp.x + 10) {
    	                	
    	                    //System.out.println("Colision desde el lado izquierdo con PowerUp");
    	                	power.accept(personajejugable, DireccionColision.IZQUIERDA);
    	                	MisPowerUps.remove(power);
    	                	miMapa.getPowerUps().remove(power);
    	                	
    	                	
    	                } else if (futuraHitboxDePersonajeJugable.x >= hitboxPowerUp.x + hitboxPowerUp.width - 10) {
    	                	
    	                    //System.out.println("Colision desde el lado derecho con PowerUp");
    	                	power.accept(personajejugable, DireccionColision.DERECHA);
    	                	
    	                }
    	                
    	                hayColision = true; 
    	                break; 
    	            }
    	        }
    	                                               
    	        return hayColision; 
    	    }
    
    
    
//    private boolean verificarColisionConPlataformas(Rectangle futuraHitbox) {
//        boolean hayColision = false;
//        Iterator<Plataforma> itPlataforma = MisPlataformas.iterator();
//        
//        while (itPlataforma.hasNext() && !hayColision) {
//            Plataforma plataforma = itPlataforma.next();
//            Rectangle hitboxPlataforma = new Rectangle(plataforma.getX(), plataforma.getY(), plataforma.getAncho(), plataforma.getAlto()); 
//
//            if (futuraHitbox.intersects(hitboxPlataforma)) {
//            	if (esColisionDesdeAbajo(futuraHitbox, hitboxPlataforma)) {
//            		
//         		    plataforma.accept(personajejugable.getEstadoDelPersonaje(), "arriba");
//         		            		            
//                } else if (esColisionDesdeArriba(futuraHitbox, hitboxPlataforma)) {
//                	
//             	    plataforma.accept(personajejugable.getEstadoDelPersonaje(), "abajo");
//             	
//                }
//                hayColision = true;
//            }
//        }
//        return hayColision; 
//    }
//    
//    
//    private boolean verificarColisionConEnemigos(Rectangle futuraHitbox) {
//        boolean hayColision = false;
//        Iterator<Enemigo> itEnemigo = MisEnemigos.iterator();
//        
//        while (itEnemigo.hasNext() && !hayColision) {
//            Enemigo enemigo = itEnemigo.next();
//            Rectangle hitboxEnemigo = new Rectangle(enemigo.getX(), enemigo.getY(), enemigo.getAncho(), enemigo.getAlto()); 
//
//            if (futuraHitbox.intersects(hitboxEnemigo)) {
//            	if (esColisionDesdeArriba(hitboxEnemigo, hitboxEnemigo)) {
//                  	
//        		    enemigo.accept(personajejugable.getEstadoDelPersonaje(), "arriba");
//            	
//            	} else if (esColisionDesdeIzquierda(hitboxEnemigo, hitboxEnemigo)) {
//
//            	    enemigo.accept(personajejugable.getEstadoDelPersonaje(), "izquierda");
//            	                   	    
//            	} else if (esColisionDesdeDerecha(hitboxEnemigo, hitboxEnemigo)) {
//            	
//            	    enemigo.accept(personajejugable.getEstadoDelPersonaje(), "derecha");
//            	    
//            }
//                hayColision = true;
//            }
//        }
//        return hayColision; 
//    }
//    
//    
//    private boolean verificarColisionConPowerUps(Rectangle futuraHitbox) {
//        boolean hayColision = false;
//        Iterator<PowerUp> itPowerUp = MisPowerUps.iterator();
//        
//        while (itPowerUp.hasNext() && !hayColision) {
//            PowerUp power = itPowerUp.next();
//            Rectangle hitboxPowerUp = new Rectangle(power.getX(), power.getY(), power.getAncho(), power.getAlto());
//            
//            if (futuraHitbox.intersects(hitboxPowerUp)) {
//            	if (esColisionDesdeAbajo(futuraHitbox, hitboxPowerUp)) {
//                    
//        			power.accept(personajejugable.getEstadoDelPersonaje(), "abajo");
//        		
//            	} else if (esColisionDesdeArriba(futuraHitbox, hitboxPowerUp)) {
//               
//            		power.accept(personajejugable.getEstadoDelPersonaje(), "arriba");
//            	
//            	} else if (esColisionDesdeIzquierda(futuraHitbox, hitboxPowerUp)) {
//                
//            		power.accept(personajejugable.getEstadoDelPersonaje(), "izquierda");
//            	
//            	} else if (esColisionDesdeDerecha(futuraHitbox, hitboxPowerUp)) {
//            
//            		power.accept(personajejugable.getEstadoDelPersonaje(), "derecha");
//            	
//            }
//                hayColision = true;
//            }
//        }
//        return hayColision; 
//    }
    
    public boolean esColisionDesdeAbajo(Rectangle personaje, Rectangle objeto) {
    	
        return personaje.y >= objeto.y + objeto.height - 10;
    }

    public boolean esColisionDesdeIzquierda(Rectangle personaje, Rectangle objeto) {
    	
        return personaje.x + personaje.width <= objeto.x + 10;
        
    }

    public boolean esColisionDesdeDerecha(Rectangle personaje, Rectangle objeto) {
    	
        return personaje.x >= objeto.x + objeto.width - 10;
        
    }
    
}

