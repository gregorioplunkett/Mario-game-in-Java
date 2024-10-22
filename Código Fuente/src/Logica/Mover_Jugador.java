package Logica;

import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Map;
import Vista.ControladorDeColisionesParaPersonajeJugable;
import Vista.MovimientoEntidad;
import Vista.OyenteFlechas;
import Vista.PantallaDeJuego;

public class Mover_Jugador implements Runnable {
	private PantallaDeJuego pantallaAsociada;
	private Mapa miMapa;
	private ControladorDeColisionesParaPersonajeJugable miControlador;
	
	public Mover_Jugador(PantallaDeJuego p, Mapa m) {
		pantallaAsociada = p;
		miMapa = m;
	}
	
	public void run() {
		miControlador = new ControladorDeColisionesParaPersonajeJugable(miMapa);
		Map<Integer,Boolean> mapeo = new HashMap<Integer,Boolean>();
		mapeo.put(KeyEvent.VK_A, false);
		mapeo.put(KeyEvent.VK_D, false);
		mapeo.put(KeyEvent.VK_W, false);
		MovimientoEntidad mov = miMapa.getPersonajeJugable().getControladorDeMovimientoPersonaje();
		mov.setControladorDeColisiones(miControlador);
		pantallaAsociada.addKeyListener(new OyenteFlechas(mapeo)); 
		boolean estaSaltando=true;
		while(true) {
			if(mov.getPosFuturaY()>=535) { //estoy chocando con el piso
				estaSaltando = false; 	//entonces puedo saltar
			}
			
			estaSaltando = chequeoTeclasPresionadas(mapeo,mov,estaSaltando);
			mov.mover();
			miMapa.getPersonajeJugable().getEstadoDelPersonaje().cambiarOrientacion();
			mov.aplicarGravedad();
			miMapa.getPersonajeJugable().notificarObserver();
			//pantallaAsociada.getCamara().seguirPersonajeJugable(miMapa.getPersonajeJugable().getHitBox().getPosX());
			pantallaAsociada.actualizarScrollBar(miMapa.getPersonajeJugable().getHitBox().getPosX());
			
			pantallaAsociada.repaint();
			
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
					
		}
	}
	
	private boolean chequeoTeclasPresionadas(Map<Integer,Boolean> mapeo,MovimientoEntidad mov,boolean saltando) {
        if(mapeo.get(KeyEvent.VK_W)==true && !saltando) {
            mov.setVelocidadVertical(-22);
            pantallaAsociada.getReproductorSonido().SonidoDeSalto();
            saltando = true;
            mapeo.put(KeyEvent.VK_W, false);
        }
        if(mapeo.get(KeyEvent.VK_A)==true && mapeo.get(KeyEvent.VK_D)==true) {
            mov.setVelocidadHorizontal(0);
            
        } else {
            if(mapeo.get(KeyEvent.VK_A) == true) {
                mov.setVelocidadHorizontal(-5);
               
            }
            else {
                if(mapeo.get(KeyEvent.VK_D)==true) {
                    mov.setVelocidadHorizontal(5);
                   
                }
                else {
                    mov.setVelocidadHorizontal(0);
                }
            }
        }
        return saltando;
	}
}
