package Vista;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

import Entidades.Enemigo;
import Entidades.PersonajeJugable;
import Logica.Mapa;
import Plataformas.BloquePiso;
import Plataformas.Plataforma;
import PowerUps.PowerUp;

public class ControladorDeColisionesParaPersonajeJugable implements ControladorDeColisiones {
	private CopyOnWriteArrayList<Enemigo> MisEnemigos;
	private ArrayList<Plataforma> MisPlataformas;
	private ArrayList<PowerUp> MisPowerUps;
	private PersonajeJugable personajejugable;
	private ArrayList<BloquePiso> piso;
	private Mapa miMapa;
	
    public ControladorDeColisionesParaPersonajeJugable (Mapa mapa) {
        MisEnemigos = mapa.getEnemigos();
        MisPlataformas = mapa.getPlataformas();
        MisPowerUps = mapa.getPowerUps();
        personajejugable = mapa.getPersonajeJugable();
        piso = mapa.getBloquePiso();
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
 
    public boolean HayColision(int x, int y, int anchoJugador, int altoJugador) {
    	boolean hayColision = false;
    	Rectangle futuraHitboxDeJugador = new Rectangle(x, y, anchoJugador, altoJugador);
    	
    	// Verifico colisiones con todos los objetos del mapa
    	hayColision = verificarColisionConPiso(futuraHitboxDeJugador) || verificarColisionConPlataformas(futuraHitboxDeJugador)|| verificarColisionConEnemigos(futuraHitboxDeJugador) || verificarColisionConPowerUps(futuraHitboxDeJugador);
    	        
        return hayColision; 
        
    }
    	    
    	    
    private boolean verificarColisionConPlataformas(Rectangle futuraHitbox) {
    	boolean hayColision = false;
    	Iterator<Plataforma> itPlataforma = MisPlataformas.iterator();
    	        
		while (itPlataforma.hasNext() && !hayColision) {
			Plataforma plataforma = itPlataforma.next();
			Rectangle hitboxPlataforma = new Rectangle(plataforma.getX() , plataforma.getY(), plataforma.getAncho(),
					plataforma.getAlto());

			if (futuraHitbox.intersects(hitboxPlataforma)) {
				if (esColisionDesdeAbajo(futuraHitbox, hitboxPlataforma)) {
					plataforma.accept(personajejugable, DireccionColision.ABAJO);
					
					if(plataforma.EstaRoto()) {
						MisPlataformas.remove(plataforma);
						miMapa.EliminarPlataforma(plataforma);
						personajejugable.getControladorDeMovimientoPersonaje().setVelocidadVertical(0);
					}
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
			Rectangle hitboxEnemigo = new Rectangle(enemigo.getX() , enemigo.getY(), enemigo.getAncho(),enemigo.getAlto());

			if (futuraHitbox.intersects(hitboxEnemigo)) {
				System.out.println("Mirada desde colision" +enemigo.esGolpeadoDesdeArriba());
				if (esColisionDesdeArriba(futuraHitbox, hitboxEnemigo)  && !enemigo.esGolpeadoDesdeArriba()) {
					enemigo.fueGolpeadoDesdeArriba();
					enemigo.accept(personajejugable, DireccionColision.ARRIBA);
					
					personajejugable.rebotar();
					
					System.out.println("choque de ARRIBA con el enemigo ----------------------------------------------");
					if(!enemigo.estaVivo()) {
						MisEnemigos.remove(enemigo);
						miMapa.QuitarEnemigo(enemigo);
					}
					
				} else if (esColisionDesdeIzquierda(futuraHitbox, hitboxEnemigo)) {
					System.out.println("choque de izquierda con el enemigo ----------------------------------------------");
					enemigo.accept(personajejugable, DireccionColision.IZQUIERDA);
					
				} else if (esColisionDesdeDerecha(futuraHitbox, hitboxEnemigo)) {
					System.out.println("choque de DERECHA con el enemigo ----------------------------------------------");
					enemigo.accept(personajejugable, DireccionColision.DERECHA);
					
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
				if (esColisionDesdeArriba(futuraHitbox, hitboxPowerUp)) {

					power.accept(personajejugable, DireccionColision.ARRIBA);
					MisPowerUps.remove(power);
					miMapa.EliminarPowerUp(power);

				} else if (esColisionDesdeIzquierda(futuraHitbox, hitboxPowerUp)) {

					power.accept(personajejugable, DireccionColision.IZQUIERDA);
					MisPowerUps.remove(power);
					miMapa.EliminarPowerUp(power);
				} else if (esColisionDesdeDerecha(futuraHitbox, hitboxPowerUp)) {

					power.accept(personajejugable, DireccionColision.DERECHA);
					MisPowerUps.remove(power);
					miMapa.EliminarPowerUp(power);
				}
				hayColision = true;
			}
		}
		
      return hayColision; 
      
    }
    
    
    private boolean verificarColisionConPiso(Rectangle futuraHitbox) {
    	boolean hayColision = false;
    	Iterator<BloquePiso> itBloquePiso = piso.iterator();
    	        
		while (itBloquePiso.hasNext() && !hayColision) {
			BloquePiso power = itBloquePiso.next();
			Rectangle hitboxPowerUp = new Rectangle(power.getX(), power.getY(), power.getAncho(), power.getAlto());
			System.out.println("entro a verificarcolisionconpiso " + power.getX() + power.getY() + power.getAncho() + power.getAlto());
			if (futuraHitbox.intersects(hitboxPowerUp)) {
				System.out.println("Estoy siendo intercepatado por el piso");
				hayColision = true;
			}
		}
		
      return hayColision; 
      
    }
        		   	    
    
    private boolean esColisionDesdeArriba(Rectangle personaje, Rectangle objeto) { 
    	    	
    	        return personaje.y + personaje.height <= objeto.y + 10; 
    	        
    }	    
    	    
    public boolean esColisionDesdeAbajo(Rectangle personaje, Rectangle objeto) {
    	
        		return personaje.y >= objeto.y + objeto.height - 20;
        		
    }

    public boolean esColisionDesdeIzquierda(Rectangle personaje, Rectangle objeto) {
    	
        		return personaje.x + personaje.width <= objeto.x + 10;
        
    }

    public boolean esColisionDesdeDerecha(Rectangle personaje, Rectangle objeto) {
    	
    	
        		return personaje.x >= objeto.x + objeto.width - 10;
        
    }
    
}

