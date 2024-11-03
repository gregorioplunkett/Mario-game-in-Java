package ControladoraDeColisiones;

import java.awt.Rectangle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import Entidades.Enemigo;
import Logica.Mapa;
import Plataformas.BloquePiso;
import Plataformas.Plataforma;
import PowerUps.PowerUp;

public class ControladorDeColisionesParaEnemigo extends ControladorDeColisiones {
	private Enemigo enemigoactual;

    public ControladorDeColisionesParaEnemigo (Mapa mapa, Enemigo enemigoActual) {
    	super(mapa);
        enemigoactual = enemigoActual;
    }
    
    
    public boolean  buscarYAplicarColision(int xDeEnemigo, int yDeEnemigo, int anchoEnemigo, int altoEnemigo) {
        boolean hayColision = false;
        // Verifico colisiones con todos los objetos del mapa
        hayColision = buscarYAplicarColisionConPiso(xDeEnemigo, yDeEnemigo, anchoEnemigo, altoEnemigo)||this.buscarYAplicarColisionConPlataformas(xDeEnemigo, yDeEnemigo, anchoEnemigo, altoEnemigo);
        return hayColision; 
    }
    
  
         
    
    public boolean buscarYAplicarColisionConPiso(int xDeEnemigo, int yDeEnemigo, int anchoEnemigo, int altoEnemigo) {
    	boolean hayColision = false;
    	Rectangle futuraHitbox = new Rectangle(xDeEnemigo, yDeEnemigo, anchoEnemigo, altoEnemigo);
    	Iterator<BloquePiso> itBloquePiso = miPiso.iterator();   	        
		while (itBloquePiso.hasNext() && !hayColision) {
			BloquePiso power = itBloquePiso.next();
			Rectangle hitboxPowerUp = new Rectangle(power.getX(), power.getY(), power.getAncho(), power.getAlto());
			if (futuraHitbox.intersects(hitboxPowerUp)) { 
				hayColision = true;
			}
		}		
		return hayColision;      
    }
     
    
    public boolean buscarYAplicarColisionConPlataformas(int xDeEnemigo, int yDeEnemigo, int anchoEnemigo, int altoEnemigo) {
        boolean hayColision = false; 
        Rectangle futuraHitbox = new Rectangle(xDeEnemigo, yDeEnemigo, anchoEnemigo, altoEnemigo);
        Iterator<Plataforma> itPlataforma = misPlataformas.iterator();
        while (itPlataforma.hasNext() && !hayColision) {
            Plataforma plataforma = itPlataforma.next();
            Rectangle hitboxPlataforma = new Rectangle(plataforma.getX(), plataforma.getY(), plataforma.getAncho(), plataforma.getAlto()); 
            if (futuraHitbox.intersects(hitboxPlataforma)) {
            	if((this.esColisionDesdeDerecha(futuraHitbox, hitboxPlataforma)||this.esColisionDesdeIzquierda(futuraHitbox, hitboxPlataforma))&&!((this.esColisionDesdeArriba(futuraHitbox, hitboxPlataforma)||(this.esColisionDesdeAbajo(futuraHitbox,hitboxPlataforma))))){
            		/*	System.out.println("derecha?"+this.esColisionDesdeDerecha(futuraHitbox, hitboxPlataforma));
            			System.out.println("izquierda?"+this.esColisionDesdeIzquierda(futuraHitbox, hitboxPlataforma));
            			System.out.println("abajo"+this.esColisionDesdeAbajo(futuraHitbox, hitboxPlataforma));
            			System.out.println("arriba?"+this.esColisionDesdeArriba(futuraHitbox, hitboxPlataforma));*/
            			this.enemigoactual.getControladorDeMovimientoEnemigo().setVelocidadHorizontal(-1*enemigoactual.getControladorDeMovimientoEnemigo().getVelocidadHorizontal());
            			this.enemigoactual.cambiarOrientacion();
            			System.out.println("entra aca (plataforma)");
            		
            	}
                hayColision = true;
            }
        }
        return hayColision; 
    }
    
    
    public boolean buscarYAplicarColisionConEnemigos(int xDeEnemigo, int yDeEnemigo, int anchoEnemigo, int altoEnemigo) {
        boolean hayColision = false;
        Rectangle futuraHitbox = new Rectangle(xDeEnemigo, yDeEnemigo, anchoEnemigo, altoEnemigo);
        Iterator<Enemigo> itEnemigo = misEnemigos.iterator();
        while (itEnemigo.hasNext() && !hayColision) {
            Enemigo enemigo = itEnemigo.next();

            //Ignorar el enemigo actual
            if (enemigo == enemigoactual) {
                continue;
            }

            Rectangle hitboxEnemigo = new Rectangle(enemigo.getX(),enemigo.getY(), enemigo.getAncho(), enemigo.getAlto());

            if (futuraHitbox.intersects(hitboxEnemigo)) {
                hayColision = true;
                if((this.esColisionDesdeDerecha(futuraHitbox, hitboxEnemigo)||(this.esColisionDesdeIzquierda(futuraHitbox, hitboxEnemigo))||(this.esColisionDesdeArriba(futuraHitbox, hitboxEnemigo)))){ //de esta forma no se apilan, queda feo visualmente igual
        			/*System.out.println("derecha?"+this.esColisionDesdeDerecha(futuraHitbox, hitboxEnemigo));
        			System.out.println("izquierda?"+this.esColisionDesdeIzquierda(futuraHitbox, hitboxEnemigo));
        			System.out.println("abajo"+this.esColisionDesdeAbajo(futuraHitbox, hitboxEnemigo));
        			System.out.println("arriba?"+this.esColisionDesdeArriba(futuraHitbox, hitboxEnemigo));*/
        			this.enemigoactual.getControladorDeMovimientoEnemigo().setVelocidadHorizontal(-1*enemigoactual.getControladorDeMovimientoEnemigo().getVelocidadHorizontal());
        			this.enemigoactual.cambiarOrientacion();
        			System.out.println("entra aca (enemigo)");
        		
                }
            }
        }

        return hayColision;
    }
    
	public boolean buscarYAplicarColisionConPowerUps(int xDeEnemigo, int yDeEnemigo, int anchoEnemigo, int altoEnemigo) {
    	boolean hayColision = false;
    	Rectangle futuraHitbox = new Rectangle(xDeEnemigo, yDeEnemigo, anchoEnemigo, altoEnemigo);
    	Iterator<PowerUp> itPowerUp = misPowerUps.iterator();
    	        
		while (itPowerUp.hasNext() && !hayColision) {
			PowerUp power = itPowerUp.next();
			Rectangle hitboxPowerUp = new Rectangle(power.getX(), power.getY(), power.getAncho(), power.getAlto());
			if (futuraHitbox.intersects(hitboxPowerUp)) { 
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
    
    public enum DireccionColision {
        ARRIBA, ABAJO, IZQUIERDA, DERECHA;
    }

    
	public boolean hayColisionConPlataformas(int xDeEnemigo, int yDeEnemigo, int anchoEnemigo, int altoEnemigo) {
        boolean hayColision = false; 
        Rectangle futuraHitbox = new Rectangle(xDeEnemigo, yDeEnemigo, anchoEnemigo, altoEnemigo);
        Iterator<Plataforma> itPlataforma = misPlataformas.iterator();
        while (itPlataforma.hasNext() && !hayColision) {
            Plataforma plataforma = itPlataforma.next();
            Rectangle hitboxPlataforma = new Rectangle(plataforma.getX(), plataforma.getY(), plataforma.getAncho(), plataforma.getAlto()); 
            if (futuraHitbox.intersects(hitboxPlataforma)) {
                hayColision = true;
            }
        }
        return hayColision; 
	}

	public boolean hayColisionConEnemigos(int xDeEnemigo, int yDeEnemigo, int anchoEnemigo, int altoEnemigo) {
        boolean hayColision = false;
        Rectangle futuraHitbox = new Rectangle(xDeEnemigo, yDeEnemigo, anchoEnemigo, altoEnemigo);
        Iterator<Enemigo> itEnemigo = misEnemigos.iterator();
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


	public boolean hayColisionConPowerUps(int xDeEnemigo, int yDeEnemigo, int anchoEnemigo, int altoEnemigo) {
    	boolean hayColision = false;
    	Rectangle futuraHitbox = new Rectangle(xDeEnemigo, yDeEnemigo, anchoEnemigo, altoEnemigo);
    	Iterator<PowerUp> itPowerUp = misPowerUps.iterator();    	        
		while (itPowerUp.hasNext() && !hayColision) {
			PowerUp power = itPowerUp.next();
			Rectangle hitboxPowerUp = new Rectangle(power.getX(), power.getY(), power.getAncho(), power.getAlto());
			if (futuraHitbox.intersects(hitboxPowerUp)) { 
				hayColision = true;
			}
		}
		return hayColision;
	}


	public boolean hayColisionConPiso(int xDeEnemigo, int yDeEnemigo, int anchoEnemigo, int altoEnemigo) {
    	boolean hayColision = false;
    	Rectangle futuraHitbox = new Rectangle(xDeEnemigo, yDeEnemigo, anchoEnemigo, altoEnemigo);
    	Iterator<BloquePiso> itBloquePiso = miPiso.iterator();
    	        
		while (itBloquePiso.hasNext() && !hayColision) {
			BloquePiso power = itBloquePiso.next();
			Rectangle hitboxPowerUp = new Rectangle(power.getX(), power.getY(), power.getAncho(), power.getAlto());
			if (futuraHitbox.intersects(hitboxPowerUp)) { 
				hayColision = true;
			}
		}
		return hayColision;
	}



}
