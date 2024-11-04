package Entidades;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Estados.*;
import Fabricas.Sprite;
import Logica.Juego;
import Logica.ObjetoColisionable;
import Logica.VisitorPersonaje;
import Plataformas.*;
import PowerUps.*;
import Vista.MovimientoEntidad;
import Fabricas.*;


public class PersonajeJugable extends Entidad implements VisitorPersonaje{
	
	private int vidasDelPersonaje, puntosAsociadosAlPersonaje;
	private estadoDelPersonajeJugable estadoPersonajeJugable;
	private String nombreDelJugador;
	private int orientacionDelPersonaje;
	private MovimientoEntidad controladorDeMovimientoPersonaje;
	private FabricaDeSprite fabricaDeSprite;
	private boolean estaSaltandoElPersonaje;
	private boolean esInvencibleElPersonaje;
	private boolean vidaPerdidaDelPersonaje;
	private int monedaAcumulada;	
	private Juego juego;
	
	public boolean vidaRestada;

	public PersonajeJugable(Sprite spriteDelPersonajeJugable, int posicionX, int posicionY, int ancho, int alto, FabricaDeSprite fabricasprite) {
		super(spriteDelPersonajeJugable, posicionX, posicionY, ancho, alto);
		establecerAtributosPersonajeJugable();
		controladorDeMovimientoPersonaje = new MovimientoEntidad(0,0,this.miHitbox);
		fabricaDeSprite = fabricasprite;
		monedaAcumulada = 0;
	}

	public void setJuego(Juego juego){
		this.juego = juego;
	}
	
	public Juego getJuego() {
		return juego;
	}

    public boolean EstoyEnModoEstrella() {
        return esInvencibleElPersonaje;
    }

    public void setEstoyEnModoEstrella(boolean invencible) {
        esInvencibleElPersonaje = invencible;
    }
     
	public void tirarBolaDeFuego() {
		estadoPersonajeJugable.tirarBolaDeFuego();
	}
	
    public void setNombreJugador(String NombreObtenido) {
    	nombreDelJugador = NombreObtenido;  	
    }
    
    public void setEstadoDelPersonaje(estadoDelPersonajeJugable estadoDePersonajeRecibido) {
    	estadoPersonajeJugable = estadoDePersonajeRecibido;
    }
   	
	public String getNombreJugador() {
		return nombreDelJugador;
	}
	
	public void rebotar() {
		this.getControladorDeMovimientoPersonaje().setVelocidadVertical(-15);
	}
		
	public FabricaDeSprite getFabricaSprite() {
		return fabricaDeSprite; 
	}	
	
	public int getVidasDelPersonajeJugable() {
		return vidasDelPersonaje;
	}
	
	public estadoDelPersonajeJugable getEstadoDelPersonaje() {
		return estadoPersonajeJugable;
	}
	
	public void AgregarPuntos(int puntos) {
        puntosAsociadosAlPersonaje += puntos;
        if(puntosAsociadosAlPersonaje < 0) {
            puntosAsociadosAlPersonaje = 0;
        }
        juego.getMapaDelJuego().getControladorDeVistas().getPantallaDeJuego().actualizarPuntaje(puntosAsociadosAlPersonaje);//ver mejor forma de actualizar puntos observer
    }
	
	public int getPuntosDelPersonajeJugable() {
		return puntosAsociadosAlPersonaje;
	}
	
	public void AumentarUnaVidaDelPersonajeJugable() {
			vidasDelPersonaje++;
			juego.getMapaDelJuego().getControladorDeVistas().getPantallaDeJuego().actualizarVida(vidasDelPersonaje);
	}
	
	public int getMonedasAcumuladas() {
		return monedaAcumulada;
	}
	
	public void acumularMonedas() {
		monedaAcumulada++;
		if(monedaAcumulada % 100 == 0) {
			vidasDelPersonaje++;
		}
		juego.getMapaDelJuego().getControladorDeVistas().getPantallaDeJuego().actualizarMonedas(monedaAcumulada);
	}
		
	public boolean haPerdidoVida() {
	    boolean resultado = false; 
	    
	    if (vidaPerdidaDelPersonaje) {
	    	vidaPerdidaDelPersonaje = false; 
	        resultado = true; 
	    }

	    return resultado; 
	}
	
	public void PerderUnaVidaDelPersonajeJugable() {
	   /* if (!vidaRestada) {
	        vidaPerdidaDelPersonaje = true;
	        setEstadoDelPersonaje(new PersonajeInvencible(this));;
	        spriteEntidad = fabricaDeSprite.getPersonajeJugablePequeñoOrientacionDerecha();
	        vidasDelPersonaje = vidasDelPersonaje - 1;
	        vidaRestada = true;
	        juego.cargarNivel(juego.obtenerRutaNivelActual());
	    }*/
		vidasDelPersonaje--;
		if(vidasDelPersonaje==0) {
			juego.gameOver();
		}
		else {
			setPosX(60);
			setPosY(540);
			setEstadoDelPersonaje(new PersonajeInvencible(this)); //TODO revisar si dejar esto incluso para mario pequeño
			notificarObserver();
			spriteEntidad = fabricaDeSprite.getPersonajeJugablePequeñoOrientacionDerecha();
			juego.reiniciarNivel();
	    }
	}


	public boolean ColisionBolaFuego(ObjetoColisionable o) {
		boolean colision = false;
		
		return colision;
	}

	
	public void cambiarAnimacionMovimiento() {
		estadoPersonajeJugable.cambiarAnimacionMovimiento();
	}
	
    public int getOrientacion() {
    	return orientacionDelPersonaje;
    }
	
    public void setOrientacion(int nuevaorientacion) {
    	orientacionDelPersonaje = nuevaorientacion;
    }
	public void elPersonajeSalto() {
		estaSaltandoElPersonaje = true;
	}
	
	public void estaEnElsuelo() {
		estaSaltandoElPersonaje = false;
	}
		
	private void establecerAtributosPersonajeJugable() {
		vidasDelPersonaje = 3; 
		vidaPerdidaDelPersonaje = false;
		puntosAsociadosAlPersonaje = 0;
		estadoPersonajeJugable = new PersonajePequeño(this);
		nombreDelJugador = "Jugador1"; 
		orientacionDelPersonaje = 1; 
		estaSaltandoElPersonaje = false; 
	}

	public MovimientoEntidad getControladorDeMovimientoPersonaje() {
		return controladorDeMovimientoPersonaje;
	}

	public void setControladorDeMovimientoPersonaje(MovimientoEntidad controladorDeMovimiento) {
		controladorDeMovimientoPersonaje = controladorDeMovimiento;
	}
		
	public void visitarEstrella(Estrella estrella, DireccionColision direccion) {
		juego.getMapaDelJuego().getControladorDeVistas().getPantallaDeJuego().getReproductorSonido().SonidoDeRecoleccionDePowerUp();
		estadoPersonajeJugable.visitarEstrella(estrella, direccion);
	}
	public void visitarFlorDeFuego(FlorDeFuego flordefuego, DireccionColision direccion) {
		juego.getMapaDelJuego().getControladorDeVistas().getPantallaDeJuego().getReproductorSonido().SonidoDeRecoleccionDePowerUp();
		estadoPersonajeJugable.visitarFlorDeFuego(flordefuego, direccion);
	}
	public void visitarHongo(Hongo hongo, DireccionColision direccion) {
		juego.getMapaDelJuego().getControladorDeVistas().getPantallaDeJuego().getReproductorSonido().SonidoDeRecoleccionDePowerUp();
		estadoPersonajeJugable.visitarHongo(hongo,direccion);
	}
	public void visitarHongoDeVida(HongoDeVida hongodevida,DireccionColision direccion) {
		juego.getMapaDelJuego().getControladorDeVistas().getPantallaDeJuego().getReproductorSonido().SonidoDeAumentarUnaVida();
		estadoPersonajeJugable.visitarHongoDeVida(hongodevida,direccion);
	}
	
	public void visitarMoneda(Moneda moneda,DireccionColision direccion) {
		juego.getMapaDelJuego().getControladorDeVistas().getPantallaDeJuego().getReproductorSonido().SonidoDeRecoleccionDeMoneda();
		estadoPersonajeJugable.visitarMoneda(moneda,direccion);
	}
	public void visitarBandera(Bandera bandera, DireccionColision direccion) {
		bandera.caer();
		setPosX(60);
		setPosY(540);
		juego.avanzarAlSiguienteNivel();
	}
	public void visitarBloqueDePregunta(BloqueDePregunta bloquedepregunta, DireccionColision direccion) {
		estadoPersonajeJugable.visitarBloqueDePregunta(bloquedepregunta, direccion);
	}

	public void visitarBloquePiso(BloquePiso bloquepiso, DireccionColision direccion) {
		estadoPersonajeJugable.visitarBloquePiso(bloquepiso, direccion);
	}
	public void visitarBloqueSolido(BloqueSolido bloquesolido, DireccionColision direccion) {
		estadoPersonajeJugable.visitarBloqueSolido(bloquesolido, direccion);
	}
	public void visitarLadrilloSolido(LadrilloSolido ladrillosolido, DireccionColision direccion) {
		estadoPersonajeJugable.visitarLadrilloSolido(ladrillosolido, direccion);
	}
	public void visitarTuberia(Tuberia tuberia, DireccionColision direccion) {
		estadoPersonajeJugable.visitarTuberia(tuberia, direccion);
	}
	public void visitarVacio(Vacio vacio, DireccionColision direccion) {
		estadoPersonajeJugable.visitarVacio(vacio, direccion);
	}
	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, DireccionColision direccion) {
		if(direccion == DireccionColision.ARRIBA)
			juego.getMapaDelJuego().getControladorDeVistas().getPantallaDeJuego().getReproductorSonido().SonidoDePisarEntidad();
		
		estadoPersonajeJugable.visitarBuzzyBeetle(buzzybeetle, direccion);
	}
	public void visitarGoomba(Goomba goomba, DireccionColision direccion) {
		
		if(direccion == DireccionColision.ARRIBA)
			juego.getMapaDelJuego().getControladorDeVistas().getPantallaDeJuego().getReproductorSonido().SonidoDePisarEntidad();
		
		estadoPersonajeJugable.visitarGoomba(goomba, direccion);
	}
	public void visitarKoopaTroopa(KoopaTroopa koopatroopa, DireccionColision direccion) {
		
		if(direccion == DireccionColision.ARRIBA)
			juego.getMapaDelJuego().getControladorDeVistas().getPantallaDeJuego().getReproductorSonido().SonidoDePisarEntidad();
		
		estadoPersonajeJugable.visitarKoopaTroopa(koopatroopa, direccion);
	}
	public void visitarLakitu(Lakitu lakitu, DireccionColision direccion) {
		
		if(direccion == DireccionColision.ARRIBA)
			juego.getMapaDelJuego().getControladorDeVistas().getPantallaDeJuego().getReproductorSonido().SonidoDePisarEntidad();
		
		estadoPersonajeJugable.visitarLakitu(lakitu, direccion); 
	}
	public void visitarPiranhaPlant(PiranhaPlant piranhaplant, DireccionColision direccion) {
		estadoPersonajeJugable.visitarPiranhaPlant(piranhaplant, direccion);
	}
	public void visitarSpiny(Spiny spiny, DireccionColision direccion) {
		estadoPersonajeJugable.visitarSpiny(spiny, direccion);
	}

	public void moverEntidad() {
		controladorDeMovimientoPersonaje.mover();
		controladorDeMovimientoPersonaje.aplicarGravedad();
		cambiarAnimacionMovimiento();
		notificarObserver();
	}

	public void eliminarEnemigo(Enemigo enemigo) {
		juego.getMapaDelJuego().quitarEnemigo(enemigo);
	}
	
	public void eliminarPlataforma(Plataforma plataforma) {
		juego.getMapaDelJuego().eliminarPlataforma(plataforma);
	}
	
	public void eliminarPowerUp(PowerUp powerup) {
		juego.getMapaDelJuego().eliminarPowerUp(powerup);
	}

	
}