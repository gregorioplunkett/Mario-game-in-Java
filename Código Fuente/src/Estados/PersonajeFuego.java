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

public class PersonajeFuego extends estadoDelPersonajeJugable{
	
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
		miPersonajeJugable.setAlto(altoDelEstado);
	}
	
	public void tirarBolaDeFuego() {		
        if (puedeTirar) {
        	BolaDeFuego bolaDeFuegoCreada;
        	if (miPersonajeJugable.getOrientacion() == 1) {
        	    bolaDeFuegoCreada = fabricaBolasDeFuego.getBolaDeFuego(miPersonajeJugable.getX() + 50, miPersonajeJugable.getY() + 20);
        	    bolaDeFuegoCreada.getMovimientoDeBolaDeFuego().setVelocidad(4, 0);
        	} else {
        	    bolaDeFuegoCreada = fabricaBolasDeFuego.getBolaDeFuego(miPersonajeJugable.getX() - 50, miPersonajeJugable.getY() + 20);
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
		estadoDelPersonajeJugable nuevoEstadoDelPersonaje = new PersonajeEstrella(miPersonajeJugable, this);
		reajustarPosXYParaNuevoEstado(nuevoEstadoDelPersonaje);
		miPersonajeJugable.setEstadoDelPersonaje(nuevoEstadoDelPersonaje);
		miPersonajeJugable.AgregarPuntos(30);	
		estrella.desaparecePowerUp();

	}

	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion) {
		miPersonajeJugable.AgregarPuntos(50);
		flordefuego.desaparecePowerUp();
	}

	public void visitarHongo(Hongo hongo,DireccionColision direccion) {
		miPersonajeJugable.AgregarPuntos(50);
		hongo.desaparecePowerUp();

	}

	public void visitarHongoDeVida(HongoDeVida hongodevida, DireccionColision direccion) {
		miPersonajeJugable.AumentarUnaVidaDelPersonajeJugable();
		miPersonajeJugable.AgregarPuntos(100);
		hongodevida.desaparecePowerUp();

	}

	public void visitarMoneda(Moneda moneda, DireccionColision direccion) {
		miPersonajeJugable.AgregarPuntos(5);		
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
				if(miPersonajeJugable.getControladorDeMovimientoPersonaje().getVelocidadVertical()<=0)
					bloquedepregunta.pasarASolido();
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
				if(buzzybeetle.getEstado().DebeMorir())
					miPersonajeJugable.AgregarPuntos(90);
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
				if(koopatroopa.getEstado().debeMorir())
					miPersonajeJugable.AgregarPuntos(90);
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

}