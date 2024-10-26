package Logica;

import java.awt.event.KeyEvent;
import java.util.Map;

import Vista.MovimientoEntidad;
import Vista.OyenteFlechas;
import Vista.PantallaDeJuego;

public class ControladorInputFlechas {

	private Map<Integer,Boolean> mapeoTeclasPresionadas;
	private MovimientoEntidad controladorMovimientoEntidad;
	private OyenteFlechas miOyenteFlechas;
	private PantallaDeJuego pantallaAsociada;
	
	public ControladorInputFlechas(Map<Integer,Boolean> mapeo, MovimientoEntidad m,OyenteFlechas oyente,PantallaDeJuego pantalla) {
		mapeoTeclasPresionadas = mapeo;
		controladorMovimientoEntidad = m;
		miOyenteFlechas = oyente;
		pantallaAsociada = pantalla;
	} 
	
	public void setearTeclasComoNoPresionadas() {
		mapeoTeclasPresionadas.put(KeyEvent.VK_A, false);
		mapeoTeclasPresionadas.put(KeyEvent.VK_D, false);
		mapeoTeclasPresionadas.put(KeyEvent.VK_W, false);
		mapeoTeclasPresionadas.put(KeyEvent.VK_ESCAPE, false);
		mapeoTeclasPresionadas.put(KeyEvent.VK_SPACE, false);
	}
	
	public void aplicarVelocidadDeTeclasPresionadas() {
		chequeoTeclaDeMovimientoVertical();
		chequeoTeclasDeMovimientoHorizontal();
	}
	
	protected void chequeoTeclaDeMovimientoVertical() {
		if(cumpleCondicionesParaSalto()) {
			aplicarVelocidadInicialSalto();
			pantallaAsociada.getReproductorSonido().SonidoDeSalto();
            mapeoTeclasPresionadas.put(KeyEvent.VK_W, false);
            miOyenteFlechas.setSaltando(true);
        }
	}
	
	protected void chequeoTeclasDeMovimientoHorizontal() {
		if(ambasTeclasDeMovimientoHorizontalPresionadas()) {
        	aplicarVelocidadHorizontalNula();
        } 
        else {
        	if(teclaMovimientoIzquierdaPresionada()) {
        		aplicarVelocidadIzquierda();
            }
            else {
                if(teclaMovimientoDerechaPresionada()) {
                	aplicarVelocidadDerecha();
                }
                else {
                	aplicarVelocidadHorizontalNula();
                }
            }
        }
	}
	
	protected void aplicarVelocidadIzquierda() {
		controladorMovimientoEntidad.setVelocidadHorizontal(-5);
	}
	
	protected void aplicarVelocidadInicialSalto() {
		controladorMovimientoEntidad.setVelocidadVertical(-22);
	}
	
	protected void aplicarVelocidadDerecha() {
		controladorMovimientoEntidad.setVelocidadHorizontal(5);
	}
	
	protected void aplicarVelocidadHorizontalNula() {
		controladorMovimientoEntidad.setVelocidadHorizontal(0);
	}
	
	protected boolean cumpleCondicionesParaSalto() {
		return (mapeoTeclasPresionadas.get(KeyEvent.VK_W)==true && !miOyenteFlechas.estaSaltando());
	}
	
	protected boolean cumpleCondicionesParaTirarFuego() {
		return (mapeoTeclasPresionadas.get(KeyEvent.VK_SPACE) == true && !miOyenteFlechas.estaTirandoBolas());
	}
	
	protected boolean ambasTeclasDeMovimientoHorizontalPresionadas() {
		return (mapeoTeclasPresionadas.get(KeyEvent.VK_A)==true && mapeoTeclasPresionadas.get(KeyEvent.VK_D)==true);
	}
	
	protected boolean teclaMovimientoIzquierdaPresionada() {
		return (mapeoTeclasPresionadas.get(KeyEvent.VK_A) == true);
	}
	
	protected boolean teclaMovimientoDerechaPresionada() {
		return (mapeoTeclasPresionadas.get(KeyEvent.VK_D) == true);
	}
	
}
