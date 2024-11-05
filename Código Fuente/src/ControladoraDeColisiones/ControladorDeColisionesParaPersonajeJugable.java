package ControladoraDeColisiones;

import java.awt.Rectangle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import Entidades.Enemigo;
import Entidades.PersonajeJugable;
import Logica.Mapa;
import Plataformas.BloquePiso;
import Plataformas.Plataforma;
import PowerUps.PowerUp;

public class ControladorDeColisionesParaPersonajeJugable extends ControladorDeColisiones {	
    public ControladorDeColisionesParaPersonajeJugable (Mapa mapa) {
    	super(mapa);        
    }
    
    public void setMapa(Mapa mapa) {
    	miMapa = mapa;
    }
    
    public PersonajeJugable getPersonajeJugable() {
    	return miPersonajeJugable;
    }
    
    public enum DireccionColision {
        ARRIBA, ABAJO, IZQUIERDA, DERECHA;
    }  
 
    public boolean procesarEfectosColisionYDevolverDeteccion(int x, int y, int anchoJugador, int altoJugador) {
    	boolean hayColision = false;
    	hayColision = procesarEfectosColisionConPiso(x, y, anchoJugador, altoJugador) || procesarEfectosColisionPlataformasYDevolverDeteccion(x, y, anchoJugador, altoJugador)|| procesarEfectosColisionEnemigosYDevolverDeteccion(x, y, anchoJugador, altoJugador) || procesarEfectosColisionConPowerUpsYDevolverDeteccion(x, y, anchoJugador, altoJugador);
    	        
        return hayColision;  
        
    }
    
    public boolean procesarEfectosColisionPlataformasYDevolverDeteccion(int x, int y, int anchoJugador, int altoJugador) {
        boolean hayColision = false;
        Iterator<Plataforma> itPlataforma = misPlataformas.iterator();
        Rectangle futuraHitbox = new Rectangle(x, y, anchoJugador, altoJugador);
        while (itPlataforma.hasNext() && !hayColision) {
        	Plataforma plataforma = itPlataforma.next();
        	Rectangle hitboxPlataforma = new Rectangle(plataforma.getX() , plataforma.getY(), plataforma.getAncho(), plataforma.getAlto());
        	if (futuraHitbox.intersects(hitboxPlataforma)) {
        		if (esColisionDesdeAbajo(futuraHitbox, hitboxPlataforma)) {
                      //  System.out.println("ABAJO");
                        plataforma.accept(miPersonajeJugable, DireccionColision.ABAJO);
                        miPersonajeJugable.getHitBox().setPosY(plataforma.getY() + plataforma.getAlto());
        		} else if (esColisionDesdeArriba(futuraHitbox, hitboxPlataforma)){
                      //  System.out.println("ARRIBA");
                        miPersonajeJugable.getHitBox().setPosY(plataforma.getY() - miPersonajeJugable.getAlto());
                        plataforma.accept(miPersonajeJugable, DireccionColision.ARRIBA);
        		} else if (esColisionDesdeIzquierda(futuraHitbox,hitboxPlataforma)) {
                      //  System.out.println("IZQUIERDA: " + plataforma.getX());
                        miPersonajeJugable.getHitBox().setPosX(plataforma.getX() - miPersonajeJugable.getAncho());
                        plataforma.accept(miPersonajeJugable, DireccionColision.IZQUIERDA);
                } else if (esColisionDesdeDerecha(futuraHitbox,hitboxPlataforma)){
                      //  System.out.println("DERECHA");
                        miPersonajeJugable.getHitBox().setPosX(plataforma.getX() + plataforma.getAncho());
                }
        		hayColision = true; 
        	}
        }
        return hayColision;     
    }
    	    
    public boolean procesarEfectosColisionEnemigosYDevolverDeteccion(int x, int y, int anchoJugador, int altoJugador) {
        boolean hayColision = false;
        Iterator<Enemigo> itEnemigo = misEnemigos.iterator();
        Rectangle futuraHitbox = new Rectangle(x, y, anchoJugador, altoJugador);
        while (itEnemigo.hasNext() && !hayColision) {
            Enemigo enemigo = itEnemigo.next();
            Rectangle hitboxEnemigo = new Rectangle(enemigo.getX() , enemigo.getY(), enemigo.getAncho(),enemigo.getAlto());
            if (futuraHitbox.intersects(hitboxEnemigo)) {
                if (esColisionDesdeArriba(futuraHitbox, hitboxEnemigo)) {
                    enemigo.accept(miPersonajeJugable, DireccionColision.ARRIBA);
                    miPersonajeJugable.rebotar();
                } else if (esColisionDesdeIzquierda(futuraHitbox, hitboxEnemigo)) {
                    enemigo.accept(miPersonajeJugable, DireccionColision.IZQUIERDA);
                } else if (esColisionDesdeDerecha(futuraHitbox, hitboxEnemigo)) {
                    enemigo.accept(miPersonajeJugable, DireccionColision.DERECHA);
                } else  {
                    enemigo.accept(miPersonajeJugable, DireccionColision.ABAJO);
                }
                hayColision = true;
            }
        }
       return hayColision;
    }    
    	    
    public boolean procesarEfectosColisionConPowerUpsYDevolverDeteccion(int x, int y, int anchoJugador, int altoJugador) {
    	boolean hayColision = false;
    	Iterator<PowerUp> itPowerUp = misPowerUps.iterator();
    	Rectangle futuraHitbox = new Rectangle(x, y, anchoJugador, altoJugador);   
		while (itPowerUp.hasNext() && !hayColision) {
			PowerUp powerUp = itPowerUp.next();
			Rectangle hitboxPowerUp = new Rectangle(powerUp.getX(), powerUp.getY(), powerUp.getAncho(), powerUp.getAlto());
			if (futuraHitbox.intersects(hitboxPowerUp)) {
				powerUp.accept(miPersonajeJugable, null);
				hayColision = true;
			}
		}		
      return hayColision;      
    }
    
    
    public boolean procesarEfectosColisionConPiso(int x, int y, int anchoJugador, int altoJugador) {
    	boolean hayColision = false;
    	Iterator<BloquePiso> itBloquePiso = miPiso.iterator();
    	Rectangle futuraHitbox = new Rectangle(x, y, anchoJugador, altoJugador);        
		while (itBloquePiso.hasNext() && !hayColision) {
			BloquePiso bloquePiso = itBloquePiso.next();
			Rectangle hitboxPiso = new Rectangle(bloquePiso.getX(), bloquePiso.getY(), bloquePiso.getAncho(), bloquePiso.getAlto());
			if (futuraHitbox.intersects(hitboxPiso)) { 
				hayColision = true;
			}
		}
		
      return hayColision; 
      
    }
        	
 
    public boolean esColisionDesdeArriba(Rectangle personaje, Rectangle objeto) { 
        return personaje.y + personaje.height <= objeto.y + miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadVertical();
    }

    public boolean esColisionDesdeAbajo(Rectangle personaje, Rectangle objeto) {
        return personaje.y >= objeto.y + objeto.height + miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadVertical();
    }

    public boolean esColisionDesdeIzquierda(Rectangle personaje, Rectangle objeto) {
        return personaje.x + personaje.width <= objeto.x + miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal();
    }

    public boolean esColisionDesdeDerecha(Rectangle personaje, Rectangle objeto) {
        return personaje.x >= objeto.x + objeto.width + miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal();
    }

	public boolean hayColisionConPlataformas(int x, int y, int anchoJugador, int altoJugador) {
    	boolean hayColision = false;
    	Iterator<Plataforma> itPlataforma = misPlataformas.iterator();
    	Rectangle futuraHitbox = new Rectangle(x, y, anchoJugador, altoJugador);
		while (itPlataforma.hasNext() && !hayColision) {
			Plataforma plataforma = itPlataforma.next();
			Rectangle hitboxPlataforma = new Rectangle(plataforma.getX() , plataforma.getY(), plataforma.getAncho(),
					plataforma.getAlto());
			if (futuraHitbox.intersects(hitboxPlataforma)) {
				hayColision = true;
			}
		}
    	return hayColision; 
	}

	public boolean hayColisionConEnemigos(int x, int y, int anchoJugador, int altoJugador) {
    	boolean hayColision = false;
    	Iterator<Enemigo> itEnemigo = misEnemigos.iterator();
    	Rectangle futuraHitbox = new Rectangle(x, y, anchoJugador, altoJugador);      
		while (itEnemigo.hasNext() && !hayColision) {
			Enemigo enemigo = itEnemigo.next();
			Rectangle hitboxEnemigo = new Rectangle(enemigo.getX() , enemigo.getY(), enemigo.getAncho(),enemigo.getAlto());
			if (futuraHitbox.intersects(hitboxEnemigo)) {
				hayColision = true;			
			}
		}	
       return hayColision; 
	}

	public boolean hayColisionConPowerUps(int x, int y, int anchoJugador, int altoJugador) {
    	boolean hayColision = false;
    	Iterator<PowerUp> itPowerUp = misPowerUps.iterator();
    	Rectangle futuraHitbox = new Rectangle(x, y, anchoJugador, altoJugador);   
		while (itPowerUp.hasNext() && !hayColision) {
			PowerUp power = itPowerUp.next();
			Rectangle hitboxPowerUp = new Rectangle(power.getX(), power.getY(), power.getAncho(), power.getAlto());			
			if (futuraHitbox.intersects(hitboxPowerUp)) {
				hayColision = true;
			}
		}		
      return hayColision; 
	}

	public boolean hayColisionConPiso(int x, int y, int anchoJugador, int altoJugador) {
		boolean hayColision = false;
    	Iterator<BloquePiso> itBloquePiso = miPiso.iterator();
    	Rectangle futuraHitbox = new Rectangle(x, y, anchoJugador, altoJugador);        
		while (itBloquePiso.hasNext() && !hayColision) {
			BloquePiso bloquePiso = itBloquePiso.next();
			Rectangle hitboxPiso = new Rectangle(bloquePiso.getX(), bloquePiso.getY(), bloquePiso.getAncho(), bloquePiso.getAlto());
			if (futuraHitbox.intersects(hitboxPiso)) { 
				hayColision = true;
			}
		}		
      return hayColision; 
	}

    
}