package Estados;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

import ControladoraDeColisiones.ControladorDeColisionesBolaDeFuego;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Entidades.*;
import Fabricas.FabricaDeEntidad;
import Fabricas.Sprite;
import Logica.ControladorInputTeclas;
import Plataformas.*;
import PowerUps.*;
import Vista.ObserverGrafico;

public class PersonajeFuego extends estadoDelPersonajeJugable{

    private static final int TIEMPO_ENTRE_BOLAS = 600;
    private Timer tiempoDeLanzamiento;
    private boolean puedeTirar;

	 
	public PersonajeFuego(PersonajeJugable personajejugable) {
		super(personajejugable);
		altoDelEstado = 64;
        anchoDelEstado = personajejugable.getAncho();
		personajejugable.setSprite(personajejugable.getFabricaSprite().getPersonajeJugableFuegoOrientacionDerecha());
		this.puedeTirar = true;
		miPersonajeJugable.setAlto(altoDelEstado);
	}
	
	public void tirarBolaDeFuego() {		
        if (puedeTirar) {
        	BolaDeFuego bolaDeFuegoCreada;
        	if (miPersonajeJugable.getOrientacion() == 1) {
        	    bolaDeFuegoCreada = getBolaDeFuego(miPersonajeJugable.getX() + 50, miPersonajeJugable.getY() + 20);
        	    bolaDeFuegoCreada.getMovimientoDeBolaDeFuego().setVelocidad(4, 0);
        	} else {
        	    bolaDeFuegoCreada = getBolaDeFuego(miPersonajeJugable.getX() - 50, miPersonajeJugable.getY() + 20);
        	    bolaDeFuegoCreada.getMovimientoDeBolaDeFuego().setVelocidad(-4, 0);
        	}
        	miPersonajeJugable.getJuego().getMapaDelJuego().getControladorDeVistas().getPantallaDeJuego().getReproductorSonido().SonidoDeLanzarBolaDeFuego();
        	miPersonajeJugable.getJuego().getMapaDelJuego().agregarBolaDeFuego(bolaDeFuegoCreada);
            puedeTirar = false; 
            
            tiempoDeLanzamiento = new Timer(TIEMPO_ENTRE_BOLAS, new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    puedeTirar = true;
                    tiempoDeLanzamiento.stop(); 
                }
            });
            tiempoDeLanzamiento.start();
        }
	}


	public void visitarEstrella(Estrella estrella,DireccionColision direccion) {
		estadoDelPersonajeJugable nuevoEstadoDelPersonaje = new PersonajeEstrella(miPersonajeJugable, this);
		reajustarPosXYParaNuevoEstado(nuevoEstadoDelPersonaje);
		miPersonajeJugable.setEstadoDelPersonaje(nuevoEstadoDelPersonaje);
		miPersonajeJugable.AgregarPuntos(30);	
		miPersonajeJugable.eliminarPowerUp(estrella);

	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		miPersonajeJugable.AgregarPuntos(50);
		miPersonajeJugable.eliminarPowerUp(flordefuego);
	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {
		miPersonajeJugable.AgregarPuntos(50);
		miPersonajeJugable.eliminarPowerUp(hongo);

	}

	public void visitarHongoDeVida(HongoDeVida hongodevida, DireccionColision direccion) {
		miPersonajeJugable.AumentarUnaVidaDelPersonajeJugable();
		miPersonajeJugable.AgregarPuntos(100);
		miPersonajeJugable.eliminarPowerUp(hongodevida);

	}

	public void visitarMoneda(Moneda moneda, DireccionColision direccion) {
		miPersonajeJugable.AgregarPuntos(5);	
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
					if(!bloquedepregunta.fueGolpeado()) {
						bloquedepregunta.pasarASolido();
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
				if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadVertical()<=0)
					miPersonajeJugable.eliminarPlataforma(ladrillosolido);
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
				miPersonajeJugable.AgregarPuntos(-15);
				break;
			}
		}		
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:{
				miPersonajeJugable.AgregarPuntos(-15);
				miPersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(miPersonajeJugable));
				break;
			}
			
			case ARRIBA:{      
				buzzybeetle.recibirUnGolpe();	
				if(buzzybeetle.estaVivo()==false) {
					miPersonajeJugable.AgregarPuntos(90);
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
				miPersonajeJugable.AgregarPuntos(-30);
				miPersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(miPersonajeJugable));
				break;
			}
			
			case ARRIBA: {
				goomba.morir();
				miPersonajeJugable.AgregarPuntos(60);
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
				miPersonajeJugable.AgregarPuntos(-45);
				miPersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(miPersonajeJugable));
				break;
			}
			
			case ARRIBA:{
				koopatroopa.recibirUnGolpe();
				if(koopatroopa.estaVivo()==false) {
					miPersonajeJugable.AgregarPuntos(90);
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
				miPersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(miPersonajeJugable));
				break;
			}
			case ARRIBA:{ 
				lakitu.morir();
				miPersonajeJugable.AgregarPuntos(60);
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
				miPersonajeJugable.AgregarPuntos(-30);
				miPersonajeJugable.setEstadoDelPersonaje(new PersonajePequeño(miPersonajeJugable));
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
				miPersonajeJugable.AgregarPuntos(-30);
				miPersonajeJugable.setEstadoDelPersonaje(new PersonajePequeño(miPersonajeJugable));
				break;	
			}
		}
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
		BolaDeFuego nuevaBolaDeFuego = new BolaDeFuego(SpriteDeBolaDeFuego, posicionXrecibida, posicionYrecibida, 40, 40,miPersonajeJugable);
		ObserverGrafico observerBolaDeFuego = new ObserverGrafico(nuevaBolaDeFuego);
		nuevaBolaDeFuego.setObserver(observerBolaDeFuego);
		ControladorDeColisionesBolaDeFuego controladorColisionesParaAsignar = new ControladorDeColisionesBolaDeFuego(miPersonajeJugable.getJuego().getMapaDelJuego(), nuevaBolaDeFuego);
		nuevaBolaDeFuego.getMovimientoDeBolaDeFuego().setControladorDeColisiones(controladorColisionesParaAsignar);
		return nuevaBolaDeFuego;
	}

}