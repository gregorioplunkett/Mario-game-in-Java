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
                hayColision = true; 
                break; 
            }
        }

        // Verifico colisiones con Enemigos
        for (Enemigo enemigo : MisEnemigos) {
            Rectangle hitboxEnemigo = new Rectangle(enemigo.getX(), enemigo.getY(), enemigo.getAncho(), enemigo.getAlto());      
            
            
            // Verifico si hay colisión
            if (futuraHitboxDePersonajeJugable.intersects(hitboxEnemigo)) {               
                hayColision = true; 
                break; 
            }
        }
        
        for (PowerUp power : MisPowerUps) {
            Rectangle hitboxPowerUp = new Rectangle(power.getX(), power.getY(), power.getAncho(), power.getAlto());      
            
            
            // Verifico si hay colisión
            if (futuraHitboxDePersonajeJugable.intersects(hitboxPowerUp)) {                              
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

    
    
    
    
    public boolean HayColisionDesdeArriba(int xDePersonajeJugable, int yDePersonajeJugable, int anchoPersonajeJugable, int altoPersonajeJugable) {
        boolean hayColision = false;
        Rectangle futuraHitboxDePersonajeJugable = new Rectangle(xDePersonajeJugable, yDePersonajeJugable, anchoPersonajeJugable, altoPersonajeJugable);

        
        //Verifico Colisiones con Plataformas
        for (Plataforma plataforma : MisPlataformas) {
            Rectangle hitboxPlataforma = new Rectangle(plataforma.getX(), plataforma.getY(), plataforma.getAncho(), plataforma.getAlto()); 
                    
            // Verifico si hay colision desde Arriba con alguna Plataforma
            if (futuraHitboxDePersonajeJugable.intersects(hitboxPlataforma)) {      	
            	if (esColisionDesdeArriba(futuraHitboxDePersonajeJugable, hitboxPlataforma)) {
            		 	hayColision = true;      	
                }  
            	break; 
            }
        }

        // Verifico colisiones con Enemigos
        for (Enemigo enemigo : MisEnemigos) {
            Rectangle hitboxEnemigo = new Rectangle(enemigo.getX(), enemigo.getY(), enemigo.getAncho(), enemigo.getAlto());      
                      
            // Verifico si hay colision desde Arriba con algun Enemigo
            if (futuraHitboxDePersonajeJugable.intersects(hitboxEnemigo)) {               
            	if (esColisionDesdeArriba(futuraHitboxDePersonajeJugable, hitboxEnemigo)) {
            		hayColision = true;	                	
                } 
                break; 
            }
        }
        
        for (PowerUp power : MisPowerUps) {
            Rectangle hitboxPowerUp = new Rectangle(power.getX(), power.getY(), power.getAncho(), power.getAlto());      
                        
            // Verifico si hay colision desde Arriba con algun PowerUp
            if (futuraHitboxDePersonajeJugable.intersects(hitboxPowerUp)) {               
            	if (esColisionDesdeArriba(futuraHitboxDePersonajeJugable, hitboxPowerUp)) {
            		hayColision = true;	
                }                  
                break; 
            }
        }
                                               
        return hayColision; 
    }

    
    
    
        
    
    public boolean HayColisionDesdeAbajo(int xDePersonajeJugable, int yDePersonajeJugable, int anchoPersonajeJugable, int altoPersonajeJugable) {
        boolean hayColision = false;
        Rectangle futuraHitboxDePersonajeJugable = new Rectangle(xDePersonajeJugable, yDePersonajeJugable, anchoPersonajeJugable, altoPersonajeJugable);

        
        //Verifico Colisiones con Plataformas
        for (Plataforma plataforma : MisPlataformas) {
            Rectangle hitboxPlataforma = new Rectangle(plataforma.getX(), plataforma.getY(), plataforma.getAncho(), plataforma.getAlto()); 
                    
            // Verifico si hay colision desde Abajo con alguna Plataforma
            if (futuraHitboxDePersonajeJugable.intersects(hitboxPlataforma)) {      	
            	if (esColisionDesdeAbajo(futuraHitboxDePersonajeJugable, hitboxPlataforma)) {
            		 	hayColision = true;      	
                }  
            	break; 
            }
        }

        // Verifico colisiones con Enemigos
        for (Enemigo enemigo : MisEnemigos) {
            Rectangle hitboxEnemigo = new Rectangle(enemigo.getX(), enemigo.getY(), enemigo.getAncho(), enemigo.getAlto());      
                      
            // Verifico si hay colision desde Abajo con algun Enemigo
            if (futuraHitboxDePersonajeJugable.intersects(hitboxEnemigo)) {               
            	if (esColisionDesdeAbajo(futuraHitboxDePersonajeJugable, hitboxEnemigo)) {
            		hayColision = true;	                	
                } 
                break; 
            }
        }
        
        for (PowerUp power : MisPowerUps) {
            Rectangle hitboxPowerUp = new Rectangle(power.getX(), power.getY(), power.getAncho(), power.getAlto());      
                        
            // Verifico si hay colision desde Abajo con algun PowerUp
            if (futuraHitboxDePersonajeJugable.intersects(hitboxPowerUp)) {               
            	if (esColisionDesdeAbajo(futuraHitboxDePersonajeJugable, hitboxPowerUp)) {
            		hayColision = true;	
                }                  
                break; 
            }
        }
                                               
        return hayColision; 
    }

    
    
    
    
    
    public boolean HayColisionDesdeIzquierda(int xDePersonajeJugable, int yDePersonajeJugable, int anchoPersonajeJugable, int altoPersonajeJugable) {
        boolean hayColision = false;
        Rectangle futuraHitboxDePersonajeJugable = new Rectangle(xDePersonajeJugable, yDePersonajeJugable, anchoPersonajeJugable, altoPersonajeJugable);

        
        //Verifico Colisiones con Plataformas
        for (Plataforma plataforma : MisPlataformas) {
            Rectangle hitboxPlataforma = new Rectangle(plataforma.getX(), plataforma.getY(), plataforma.getAncho(), plataforma.getAlto()); 
                    
            // Verifico si hay colision desde lado Izquierdo con alguna Plataforma
            if (futuraHitboxDePersonajeJugable.intersects(hitboxPlataforma)) {      	
            	if (esColisionDesdeIzquierda(futuraHitboxDePersonajeJugable, hitboxPlataforma)) {
            		 	hayColision = true;      	
                }  
            	break; 
            }
        }

        // Verifico colisiones con Enemigos
        for (Enemigo enemigo : MisEnemigos) {
            Rectangle hitboxEnemigo = new Rectangle(enemigo.getX(), enemigo.getY(), enemigo.getAncho(), enemigo.getAlto());      
                      
            // Verifico si hay colision desde lado Izquierdo con alguna Enemigo
            if (futuraHitboxDePersonajeJugable.intersects(hitboxEnemigo)) {               
            	if (esColisionDesdeIzquierda(futuraHitboxDePersonajeJugable, hitboxEnemigo)) {
            		hayColision = true;	                	
                } 
                break; 
            }
        }
        
        for (PowerUp power : MisPowerUps) {
            Rectangle hitboxPowerUp = new Rectangle(power.getX(), power.getY(), power.getAncho(), power.getAlto());      
                        
            // Verifico si hay colision desde lado Izquierdo con algun PowerUp
            if (futuraHitboxDePersonajeJugable.intersects(hitboxPowerUp)) {               
            	if (esColisionDesdeIzquierda(futuraHitboxDePersonajeJugable, hitboxPowerUp)) {
            		hayColision = true;	
                }                  
                break; 
            }
        }
                                               
        return hayColision; 
    }

    
    
    
    
    public boolean HayColisionDesdeDerecha(int xDePersonajeJugable, int yDePersonajeJugable, int anchoPersonajeJugable, int altoPersonajeJugable) {
        boolean hayColision = false;
        Rectangle futuraHitboxDePersonajeJugable = new Rectangle(xDePersonajeJugable, yDePersonajeJugable, anchoPersonajeJugable, altoPersonajeJugable);

        
        //Verifico Colisiones con Plataformas
        for (Plataforma plataforma : MisPlataformas) {
            Rectangle hitboxPlataforma = new Rectangle(plataforma.getX(), plataforma.getY(), plataforma.getAncho(), plataforma.getAlto()); 
                    
            // Verifico si hay colision desde lado Derecho con alguna Plataforma
            if (futuraHitboxDePersonajeJugable.intersects(hitboxPlataforma)) {      	
            	if (esColisionDesdeDerecha(futuraHitboxDePersonajeJugable, hitboxPlataforma)) {
            		 	hayColision = true;      	
                }  
            	break; 
            }
        }

        // Verifico colisiones con Enemigos
        for (Enemigo enemigo : MisEnemigos) {
            Rectangle hitboxEnemigo = new Rectangle(enemigo.getX(), enemigo.getY(), enemigo.getAncho(), enemigo.getAlto());      
                      
            // Verifico si hay colision desde lado Derecho con algun Enemigo
            if (futuraHitboxDePersonajeJugable.intersects(hitboxEnemigo)) {               
            	if (esColisionDesdeDerecha(futuraHitboxDePersonajeJugable, hitboxEnemigo)) {
            		hayColision = true;	                	
                } 
                break; 
            }
        }
        
        for (PowerUp power : MisPowerUps) {
            Rectangle hitboxPowerUp = new Rectangle(power.getX(), power.getY(), power.getAncho(), power.getAlto());      
                        
            // Verifico si hay colision desde lado Derecho con algun PowerUp
            if (futuraHitboxDePersonajeJugable.intersects(hitboxPowerUp)) {               
            	if (esColisionDesdeDerecha(futuraHitboxDePersonajeJugable, hitboxPowerUp)) {
            		hayColision = true;	
                }                  
                break; 
            }
        }
                                               
        return hayColision; 
    }
    
    
    
    

}
