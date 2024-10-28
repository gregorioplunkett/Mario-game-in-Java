package ControladoraDeColisiones;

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
        ARRIBA, ABAJO, IZQUIERDA, DERECHA, BOLA; //YO CREO QUE SERIA MEJOR QUE LA DIRECCION SE LLAME "BOLA" PQ DA IGUAL DE QUE LADO PEGA, Y SI LO MEZCLAS CON ARRIBA O ABAJO SE MEZCLA CON LAS COLISIONES DEL JUGADOR
    }  
 
    public boolean buscarYAplicarColision(int x, int y, int anchoJugador, int altoJugador) {
    	boolean hayColision = false;
    	// Verifico colisiones con todos los objetos del mapa
    	hayColision = buscarYAplicarColisionConPiso(x, y, anchoJugador, altoJugador) || buscarYAplicarColisionConPlataformas(x, y, anchoJugador, altoJugador)|| buscarYAplicarColisionConEnemigos(x, y, anchoJugador, altoJugador) || buscarYAplicarColisionConPowerUps(x, y, anchoJugador, altoJugador);
    	        
        return hayColision; 
        
    }
    
    public boolean HayColision2(int x, int y, int anchoJugador, int altoJugador) {  
    	return false;
    }
    	    
    	    
    public boolean buscarYAplicarColisionConPlataformas(int x, int y, int anchoJugador, int altoJugador) {
    	boolean hayColision = false;
    	Iterator<Plataforma> itPlataforma = MisPlataformas.iterator();
    	Rectangle futuraHitbox = new Rectangle(x, y, anchoJugador, altoJugador);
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
				} else if (esColisionDesdeArriba(futuraHitbox, hitboxPlataforma)){
					
					plataforma.accept(personajejugable, DireccionColision.ARRIBA);
					
				}
				hayColision = true;
			}
		}
		
    	return hayColision; 
    	
    }
    	    
    	    
    public boolean buscarYAplicarColisionConEnemigos(int x, int y, int anchoJugador, int altoJugador) {
    	boolean hayColision = false;
    	Iterator<Enemigo> itEnemigo = MisEnemigos.iterator();
    	Rectangle futuraHitbox = new Rectangle(x, y, anchoJugador, altoJugador);      
		while (itEnemigo.hasNext() && !hayColision) {
			Enemigo enemigo = itEnemigo.next();
			Rectangle hitboxEnemigo = new Rectangle(enemigo.getX() , enemigo.getY(), enemigo.getAncho(),enemigo.getAlto());

			if (futuraHitbox.intersects(hitboxEnemigo)) {
				
				if (esColisionDesdeArriba(futuraHitbox, hitboxEnemigo)) {
					
					enemigo.accept(personajejugable, DireccionColision.ARRIBA);
					System.out.println("se rebota");
					personajejugable.rebotar();
					
				} else if (esColisionDesdeIzquierda(futuraHitbox, hitboxEnemigo)) {
					enemigo.accept(personajejugable, DireccionColision.IZQUIERDA);
					
				} else if (esColisionDesdeDerecha(futuraHitbox, hitboxEnemigo)) {
					enemigo.accept(personajejugable, DireccionColision.DERECHA);
					
				} else if (esColisionDesdeIzquierda(futuraHitbox, hitboxEnemigo)) {
					enemigo.accept(personajejugable, DireccionColision.ABAJO);
				}
				hayColision = true;
			
			}
		}
	
       return hayColision; 
       
    }
    	    
    	    
    public boolean buscarYAplicarColisionConPowerUps(int x, int y, int anchoJugador, int altoJugador) {
    	boolean hayColision = false;
    	Iterator<PowerUp> itPowerUp = MisPowerUps.iterator();
    	Rectangle futuraHitbox = new Rectangle(x, y, anchoJugador, altoJugador);   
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
    
    
    public boolean buscarYAplicarColisionConPiso(int x, int y, int anchoJugador, int altoJugador) {
    	boolean hayColision = false;
    	Iterator<BloquePiso> itBloquePiso = piso.iterator();
    	Rectangle futuraHitbox = new Rectangle(x, y, anchoJugador, altoJugador);        
		while (itBloquePiso.hasNext() && !hayColision) {
			BloquePiso power = itBloquePiso.next();
			Rectangle hitboxPowerUp = new Rectangle(power.getX(), power.getY(), power.getAncho(), power.getAlto());
			if (futuraHitbox.intersects(hitboxPowerUp)) { 
				hayColision = true;
			}
		}
		
      return hayColision; 
      
    }
        	
 
    public boolean esColisionDesdeArriba(Rectangle personaje, Rectangle objeto) { 
    	    	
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

	public boolean hayColisionConPlataformas(int x, int y, int anchoJugador, int altoJugador) {
    	boolean hayColision = false;
    	Iterator<Plataforma> itPlataforma = MisPlataformas.iterator();
    	Rectangle futuraHitbox = new Rectangle(x, y, anchoJugador, altoJugador);
		while (itPlataforma.hasNext() && !hayColision) {
			Plataforma plataforma = itPlataforma.next();
			Rectangle hitboxPlataforma = new Rectangle(plataforma.getX() , plataforma.getY(), plataforma.getAncho(),
					plataforma.getAlto());

			if (futuraHitbox.intersects(hitboxPlataforma)) {
				hayColision = true;
			}
		}
	//	System.out.println("hay colision:"+" "+hayColision);
    	return hayColision; 
	}

	public boolean hayColisionConEnemigos(int x, int y, int anchoJugador, int altoJugador) {
    	boolean hayColision = false;
    	Iterator<Enemigo> itEnemigo = MisEnemigos.iterator();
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
    	Iterator<PowerUp> itPowerUp = MisPowerUps.iterator();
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
    	Iterator<BloquePiso> itBloquePiso = piso.iterator();
    	Rectangle futuraHitbox = new Rectangle(x, y, anchoJugador, altoJugador);        
		while (itBloquePiso.hasNext() && !hayColision) {
			BloquePiso piso = itBloquePiso.next();
			Rectangle hitboxPiso = new Rectangle(piso.getX(), piso.getY(), piso.getAncho(), piso.getAlto());
			if (futuraHitbox.intersects(hitboxPiso)) { 
				hayColision = true;
			}
		}
		
      return hayColision; 
	}

	@Override
	public boolean chequeoSoloColisionConPlataformas(int x, int y, int anchoJugador, int altoJugador) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean chequeoSoloColisionConEnemigos(int x, int y, int anchoJugador, int altoJugador) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean chequeoSoloColisionConPowerUps(int x, int y, int anchoJugador, int altoJugador) {
		// TODO Auto-generated method stub
		return false;
	}
    
}