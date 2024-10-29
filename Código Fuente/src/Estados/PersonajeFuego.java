package Estados;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Entidades.*;
import Fabricas.FabricaDeEntidad;
import Fabricas.Sprite;
import Logica.ControladorInputTeclas;
import Plataformas.*;
import PowerUps.*;

public class PersonajeFuego extends EstadoPersonaje {
	
	private FabricaDeEntidad fabricaBolasDeFuego;
    private static final int TIEMPO_ENTRE_BOLAS = 600;
    private Timer tiempoDeLanzamiento;
    private boolean puedeTirar;

	
	public PersonajeFuego(PersonajeJugable personajejugable, FabricaDeEntidad fabricaRecibida) {
		super(personajejugable);
		altoDelEstado = 64;
        anchoDelEstado = personajejugable.getAncho();
		personajejugable.setSprite(personajejugable.getFabricaSprite().getPersonajeJugableFuegoOrientacionDerecha());
		fabricaBolasDeFuego = fabricaRecibida;
		this.puedeTirar = true;
		PersonajeJugable.setAlto(altoDelEstado);
	}
	
	public void tirarBolaDeFuego() {		
        if (puedeTirar) {
        	BolaDeFuego bolaDeFuegoCreada;
        	if (PersonajeJugable.getOrientacion() == 1) {
        	    bolaDeFuegoCreada = fabricaBolasDeFuego.getBolaDeFuego(PersonajeJugable.getX() + 50, PersonajeJugable.getY() + 20);
        	    bolaDeFuegoCreada.getMovimientoDeBolaDeFuego().setVelocidad(4, 0);
        	} else {
        	    bolaDeFuegoCreada = fabricaBolasDeFuego.getBolaDeFuego(PersonajeJugable.getX() - 50, PersonajeJugable.getY() + 20);
        	    bolaDeFuegoCreada.getMovimientoDeBolaDeFuego().setVelocidad(-4, 0);
        	}
            fabricaBolasDeFuego.getMapa().agregarBolaDeFuego(bolaDeFuegoCreada);
            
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
		EstadoPersonaje nuevoEstadoDelPersonaje = new PersonajeEstrella(PersonajeJugable, this);
		reajustarPosXYParaNuevoEstado(nuevoEstadoDelPersonaje);
		PersonajeJugable.setEstadoDelPersonaje(nuevoEstadoDelPersonaje);
		PersonajeJugable.AgregarPuntos(30);	
		estrella.desaparecePowerUp();

	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		PersonajeJugable.AgregarPuntos(50);
		flordefuego.desaparecePowerUp();
	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {
		PersonajeJugable.AgregarPuntos(50);
		hongo.desaparecePowerUp();

	}

	public void visitarHongoDeVida(HongoDeVida hongodevida, DireccionColision direccion) {
		PersonajeJugable.AumentarUnaVidaDelPersonajeJugable();
		PersonajeJugable.AgregarPuntos(100);
		hongodevida.desaparecePowerUp();

	}

	public void visitarMoneda(Moneda moneda, DireccionColision direccion) {
		PersonajeJugable.AgregarPuntos(5);		
		moneda.desaparecePowerUp();
	}

	public void visitarBandera(Bandera bandera, DireccionColision direccion) {
	}

	public void visitarBloqueDePregunta(BloqueDePregunta bloquedepregunta, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:	
			case DERECHA:	
			case ARRIBA:				
				break;
			case ABAJO:{
				if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadVertical()<=0)
					bloquedepregunta.PasarASolido();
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
			case ABAJO: 
			case BOLA:{
				if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadVertical()<=0)
					ladrillosolido.desaparecePlataforma();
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
			case ARRIBA:
				PersonajeJugable.PerderUnaVidaDelPersonajeJugable();
				PersonajeJugable.AgregarPuntos(-15);
				break;
		}		
	}

	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:{
				PersonajeJugable.AgregarPuntos(-15);
				PersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(PersonajeJugable));
				break;
			}
			
			case ARRIBA:         
				buzzybeetle.recibirUnGolpe();	
				if(buzzybeetle.getEstado().DebeMorir())
					PersonajeJugable.AgregarPuntos(90);
				break;
				
		}
	}

	public void visitarGoomba(Goomba goomba, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:{
				PersonajeJugable.AgregarPuntos(-30);
				PersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(PersonajeJugable));
				break;
			}
			
			case ARRIBA: {
				goomba.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
			}
		}
	}

	public void visitarKoopaTroopa(KoopaTroopa koopatroopa, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:	
				PersonajeJugable.setEstadoDelPersonaje(new PersonajePequeño(PersonajeJugable));
				break;
				
			case ARRIBA:{
				koopatroopa.recibirUnGolpe();
				if(koopatroopa.getEstado().DebeMorir())
					PersonajeJugable.AgregarPuntos(90);
				break;
			}
			
		}
	}

	public void visitarLakitu(Lakitu lakitu, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:{
				PersonajeJugable.setEstadoDelPersonaje(new PersonajeInvencible(PersonajeJugable));
				break;
			}
			
			case ARRIBA:  
			case BOLA:
				lakitu.morir();
				PersonajeJugable.AgregarPuntos(60);
				break;
		}
	}

	public void visitarPiranhaPlant(PiranhaPlant piranhaplant, DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:				
			case ARRIBA:
				PersonajeJugable.setEstadoDelPersonaje(new PersonajePequeño(PersonajeJugable));
				break;
				
				
			case BOLA:
				piranhaplant.morir();
				PersonajeJugable.AgregarPuntos(30);
				
		}
	}

	public void visitarSpiny(Spiny spiny,DireccionColision direccion) {
		
		switch(direccion) {
			case IZQUIERDA:
			case DERECHA:
			case ABAJO:
			case ARRIBA:
				
				PersonajeJugable.setEstadoDelPersonaje(new PersonajePequeño(PersonajeJugable));
				break;
				
			case BOLA:
				spiny.morir();
				PersonajeJugable.AgregarPuntos(60);
				
		}
	}
	

	public void cambiarAnimacionMovimiento() {
        Sprite sprite = PersonajeJugable.getSprite();

        if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() == 0) {
            if(PersonajeJugable.getOrientacion() == 1) {
                sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableFuegoOrientacionDerecha();
            } else {
                sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableFuegoOrientacionIzquierda();
            }
        }

        if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() < 0) {
            sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableFuegoCorriendoAizquierda();//se mueve
            PersonajeJugable.setOrientacion(0);
        }


        if(PersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadHorizontal() > 0) {
             sprite = PersonajeJugable.getFabricaSprite().getPersonajeJugableFuegoCorriendoAderecha();//se mueve
             PersonajeJugable.setOrientacion(1);
        }

        PersonajeJugable.setSprite(sprite);
   }

}