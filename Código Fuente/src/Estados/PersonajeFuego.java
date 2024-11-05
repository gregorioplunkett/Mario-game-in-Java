package Estados;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import ControladoraDeColisiones.ControladorDeColisionesBolaDeFuego;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Entidades.*;
import Fabricas.Sprite;
import Plataformas.*;
import PowerUps.*;
import Vista.ObserverGrafico;

public class PersonajeFuego extends EstadoDelPersonajeJugable{

    private static final int TIEMPO_ENTRE_BOLAS = 600;
    private Timer tiempoDeLanzamiento;
    private boolean puedeTirarBola;

	 
	public PersonajeFuego(PersonajeJugable personajejugable) {
		super(personajejugable);
		altoDelEstado = 64;
        anchoDelEstado = personajejugable.getAncho();
		personajejugable.setSprite(personajejugable.getFabricaSprite().getPersonajeJugableFuegoOrientacionDerecha());
		this.puedeTirarBola = true;
		miPersonajeJugable.setAlto(altoDelEstado);
	}
	
	public void tirarBolaDeFuego() {		
        if (puedeTirarBola) {
        	BolaDeFuego bolaDeFuegoCreada;
        	if (miPersonajeJugable.getOrientacion() == 1) {
        	    bolaDeFuegoCreada = getBolaDeFuego(miPersonajeJugable.getX() + 20, miPersonajeJugable.getY() + 20);
        	    bolaDeFuegoCreada.getMovimientoDeBolaDeFuego().setVelocidad(6, 0);
        	} else {
        	    bolaDeFuegoCreada = getBolaDeFuego(miPersonajeJugable.getX() - 20, miPersonajeJugable.getY() + 20);
        	    bolaDeFuegoCreada.getMovimientoDeBolaDeFuego().setVelocidad(-6, 0);
        	}
        	miPersonajeJugable.getJuego().getReproductorSonido().SonidoDeLanzarBolaDeFuego();
        	miPersonajeJugable.getJuego().getMapaDelJuego().agregarBolaDeFuego(bolaDeFuegoCreada);
            puedeTirarBola = false; 
            
            tiempoDeLanzamiento = new Timer(TIEMPO_ENTRE_BOLAS, new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    puedeTirarBola = true;
                    tiempoDeLanzamiento.stop(); 
                }
            });
            tiempoDeLanzamiento.start();
        }
	}


	public void visitarEstrella(Estrella estrella,DireccionColision direccion) {
		EstadoDelPersonajeJugable nuevoEstadoDelPersonaje = new PersonajeEstrella(miPersonajeJugable, this);
		reajustarPosXYParaNuevoEstado(nuevoEstadoDelPersonaje);
		miPersonajeJugable.setEstadoDelPersonaje(nuevoEstadoDelPersonaje);
		miPersonajeJugable.agregarPuntos(30);	
		miPersonajeJugable.eliminarPowerUp(estrella);

	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		miPersonajeJugable.agregarPuntos(50);
		miPersonajeJugable.eliminarPowerUp(flordefuego);
	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {
		miPersonajeJugable.agregarPuntos(50);
		miPersonajeJugable.eliminarPowerUp(hongo);

	}

	public void visitarHongoDeVida(HongoDeVida hongodevida, DireccionColision direccion) {
		miPersonajeJugable.AumentarUnaVidaDelPersonajeJugable();
		miPersonajeJugable.agregarPuntos(100);
		miPersonajeJugable.eliminarPowerUp(hongodevida);

	}

	public void visitarMoneda(Moneda moneda, DireccionColision direccion) {
		miPersonajeJugable.agregarPuntos(5);	
		miPersonajeJugable.acumularMonedas();
		miPersonajeJugable.eliminarPowerUp(moneda);
	}

	public void visitarBandera(Bandera bandera, DireccionColision direccion) {
	}

	public void visitarBloqueDePregunta(BloqueDePregunta bloquedepregunta, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:	
			case DERECHA:	
			case ARRIBA:				
				break;
			case ABAJO :{
				if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadVertical()<=0) {
					if(!bloquedepregunta.fueGolpeadoBloqueDePregunta()) {
						miPersonajeJugable.getJuego().getReproductorSonido().SonidoBloqueSueltaPowerUp();
						bloquedepregunta.pasarABloqueSolido();
					}
					else {
						miPersonajeJugable.getJuego().getReproductorSonido().SonidoBloqueSolido();
					}
				}
				break;
			}		
		}
	}

	public void visitarBloquePiso(BloquePiso bloquepiso, DireccionColision direccion) {
	}

	public void visitarBloqueSolido(BloqueSolido bloquesolido, DireccionColision direccion) {
	}

	public void visitarLadrilloSolido(LadrilloSolido ladrillosolido, DireccionColision direccion) {
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ARRIBA:
				break;
			case ABAJO:{
				if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadVertical()<=0) {
					miPersonajeJugable.eliminarPlataforma(ladrillosolido);
					miPersonajeJugable.getJuego().getReproductorSonido().SonidoRomperLadrillo();
				}
				break;
			}
		}
			
	}

	public void visitarTuberia(Tuberia tuberia, DireccionColision direccion) {
	}

	public void visitarVacio(Vacio vacio, DireccionColision direccion) {		
		switch(direccion) {
			case IZQUIERDA:		
			case DERECHA:
			case ABAJO: 
				break;
			case ARRIBA:{
				miPersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				miPersonajeJugable.agregarPuntos(-15);
				break;
			}
		}		
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:{
				miPersonajeJugable.getJuego().getReproductorSonido().SonidoPierdePowerUp();
				pasarAlModoInvencible();
				break;
			}
			
			case ARRIBA:{      
				buzzybeetle.recibirUnGolpe();	
				if(buzzybeetle.estaVivo() == false) {
					miPersonajeJugable.agregarPuntos(90);
					miPersonajeJugable.eliminarEnemigo(buzzybeetle);
				}
				break;
			}
				
		}
	}

	public void visitarGoomba(Goomba goomba, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:{
				miPersonajeJugable.getJuego().getReproductorSonido().SonidoPierdePowerUp();
				pasarAlModoInvencible();
				break;
			}
			
			case ARRIBA: {
				goomba.morir();
				miPersonajeJugable.agregarPuntos(60);
				miPersonajeJugable.eliminarEnemigo(goomba);
				break;
			}
		}
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:	{
				miPersonajeJugable.getJuego().getReproductorSonido().SonidoPierdePowerUp();
				pasarAlModoInvencible();
				break;
			}
			
			case ARRIBA:{
				koopatroopa.recibirUnGolpe();
				if(koopatroopa.estaVivo()==false) {
					miPersonajeJugable.agregarPuntos(90);
					miPersonajeJugable.eliminarEnemigo(koopatroopa);
				}
				break;
			}
			
		}
	}

	public void visitarLakitu(Lakitu lakitu, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:{
				miPersonajeJugable.getJuego().getReproductorSonido().SonidoPierdePowerUp();
				pasarAlModoInvencible();
				break;
			}
			case ARRIBA:{ 
				lakitu.morir();
				miPersonajeJugable.agregarPuntos(60);
				miPersonajeJugable.eliminarEnemigo(lakitu);
				break;
			}
		}
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:				
			case ARRIBA:{
				miPersonajeJugable.getJuego().getReproductorSonido().SonidoPierdePowerUp();
				pasarAlModoInvencible();
				break;
			}
		}
	}

	public void visitarSpiny(Spiny spiny,DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:
			case ARRIBA:{
				miPersonajeJugable.getJuego().getReproductorSonido().SonidoPierdePowerUp();
				pasarAlModoInvencible();
				break;	
			}
		}
	}
	
	private void pasarAlModoInvencible() {
		PersonajeInvencible estadoFuturo = new PersonajeInvencible(miPersonajeJugable);
		reajustarPosXYParaNuevoEstado(estadoFuturo);
		miPersonajeJugable.setEstadoDelPersonaje(estadoFuturo);
	}

	public void cambiarAnimacionMovimiento() {
        Sprite sprite = miPersonajeJugable.getSprite();

        if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() == 0) {
            if(miPersonajeJugable.getOrientacion() == 1) {
                sprite = miPersonajeJugable.getFabricaSprite().getPersonajeJugableFuegoOrientacionDerecha();
            } else {
                sprite = miPersonajeJugable.getFabricaSprite().getPersonajeJugableFuegoOrientacionIzquierda();
            }
        }

        if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() < 0) {
            sprite = miPersonajeJugable.getFabricaSprite().getPersonajeJugableFuegoCorriendoAizquierda();//se mueve
            miPersonajeJugable.setOrientacion(0);
        }


        if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() > 0) {
             sprite = miPersonajeJugable.getFabricaSprite().getPersonajeJugableFuegoCorriendoAderecha();//se mueve
             miPersonajeJugable.setOrientacion(1);
        }

        miPersonajeJugable.setSprite(sprite);
   }
	
	protected BolaDeFuego getBolaDeFuego(int posicionXrecibida, int posicionYrecibida) {
		Sprite SpriteDeBolaDeFuego = miPersonajeJugable.getFabricaSprite().getBolaDeFuego();
		BolaDeFuego nuevaBolaDeFuego = new BolaDeFuego(SpriteDeBolaDeFuego, posicionXrecibida, posicionYrecibida,miPersonajeJugable);
		ObserverGrafico observerBolaDeFuego = new ObserverGrafico(nuevaBolaDeFuego);
		nuevaBolaDeFuego.setObserver(observerBolaDeFuego);
		ControladorDeColisionesBolaDeFuego controladorColisionesParaAsignar = new ControladorDeColisionesBolaDeFuego(miPersonajeJugable.getJuego().getMapaDelJuego(), nuevaBolaDeFuego);
		nuevaBolaDeFuego.getMovimientoDeBolaDeFuego().setControladorDeColisiones(controladorColisionesParaAsignar);
		return nuevaBolaDeFuego;
	}

}