package Logica;

import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Map;
import Entidades.PersonajeJugable;
import Vista.MovimientoEntidad;
import Vista.OyenteTeclas;
import Vista.PantallaDeJuego;

public class ControladorInputTeclas {

	private Map<Integer,Boolean> mapeoTeclasPresionadas;
	private MovimientoEntidad controladorMovimientoEntidad;
	private OyenteTeclas miOyenteTeclas;
	private PantallaDeJuego pantallaAsociada;
	
	public ControladorInputTeclas( MovimientoEntidad m ,PantallaDeJuego pantalla) {
		mapeoTeclasPresionadas = new HashMap<Integer,Boolean>();
		controladorMovimientoEntidad = m;
		pantallaAsociada = pantalla;
		miOyenteTeclas = new OyenteTeclas(mapeoTeclasPresionadas);
		pantalla.addKeyListener(miOyenteTeclas);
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
	
	public void chequeoBolaDeFuego(){
		if(cumpleCondicionesParaTirarFuego()) {
			PersonajeJugable miPersonaje = pantallaAsociada.getControladorDeVistas().getMapa().getPersonajeJugable();
			miPersonaje.tirarBolaDeFuego();
		}
		
	}
	
	private void chequeoTeclaDeMovimientoVertical() {
		if(cumpleCondicionesParaSalto()) {
			aplicarVelocidadInicialSalto();
			pantallaAsociada.getControladorDeVistas().getJuego().getReproductorSonido().SonidoDeSalto();
            mapeoTeclasPresionadas.put(KeyEvent.VK_W, false);
            miOyenteTeclas.setSaltando(true);
        }
	}
	
	private void chequeoTeclasDeMovimientoHorizontal() {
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
	
	private void aplicarVelocidadIzquierda() {
		controladorMovimientoEntidad.setVelocidadHorizontal(-5);
	}
	
	private void aplicarVelocidadInicialSalto() {
		controladorMovimientoEntidad.setVelocidadVertical(-22);
	}
	
	private void aplicarVelocidadDerecha() {
		controladorMovimientoEntidad.setVelocidadHorizontal(5);
	}
	
	private void aplicarVelocidadHorizontalNula() {
		controladorMovimientoEntidad.setVelocidadHorizontal(0);
	}
	
	private boolean cumpleCondicionesParaSalto() {
		return (mapeoTeclasPresionadas.get(KeyEvent.VK_W)==true && !miOyenteTeclas.estaSaltando()); 
	}
	
	private boolean cumpleCondicionesParaTirarFuego() {
		return (mapeoTeclasPresionadas.get(KeyEvent.VK_SPACE) == true && !miOyenteTeclas.estaTirandoBolas());
	}
	
	private boolean ambasTeclasDeMovimientoHorizontalPresionadas() {
		return (mapeoTeclasPresionadas.get(KeyEvent.VK_A)==true && mapeoTeclasPresionadas.get(KeyEvent.VK_D)==true);
	}
	
	private boolean teclaMovimientoIzquierdaPresionada() {
		return (mapeoTeclasPresionadas.get(KeyEvent.VK_A) == true);
	}
	
	private boolean teclaMovimientoDerechaPresionada() {
		return (mapeoTeclasPresionadas.get(KeyEvent.VK_D) == true);
	}
	
	public void setOyenteTeclas(OyenteTeclas oyente) {
		miOyenteTeclas = oyente;
	}
	
	public OyenteTeclas getOyenteTeclas() {
		return miOyenteTeclas;
	}
	
	public Map<Integer,Boolean> getMapeoDeTeclasPresionadas(){
		return mapeoTeclasPresionadas;
	}
	
	
}
