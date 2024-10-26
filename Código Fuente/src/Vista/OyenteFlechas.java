package Vista;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Map;

import Entidades.PersonajeJugable;

public class OyenteFlechas extends KeyAdapter {

	private Map<Integer,Boolean> estadoTeclas;
	private boolean estaSaltando,elJuegoEstaEnPausa,tiroBolaDeFuego;
	
	public OyenteFlechas(Map<Integer, Boolean> mapeo) {
		estadoTeclas = mapeo;
	}
	
	public void keyPressed(KeyEvent e) {
		int key = e.getKeyCode();
		if (key == KeyEvent.VK_A) {
			//System.out.println("se presiono la flecha de izq");
			estadoTeclas.put(key,true);
		}
		if (key == KeyEvent.VK_D) {
			//System.out.println("se presiono la flecha de der");
			estadoTeclas.put(key,true);
    	}
		if(key==KeyEvent.VK_W && !estaSaltando) {
			//System.out.println("se presiono la flecha de arriba");
			estadoTeclas.put(key,true);
		}
		if(key==KeyEvent.VK_ESCAPE && !elJuegoEstaEnPausa) {
			//System.out.println("se presiono el escape");
			estadoTeclas.put(key,true);
		}
		if(key==KeyEvent.VK_SPACE && !tiroBolaDeFuego) {
			System.out.println("se tiro una bola de fuego!");
			estadoTeclas.put(key,true);
		}
		
	}
	
	public void keyReleased(KeyEvent e) {
		
		int key = e.getKeyCode();
		if (key == KeyEvent.VK_A) {
			System.out.println("se solto la flecha de izq");
			estadoTeclas.put(key, false);
		}
		if (key == KeyEvent.VK_D) {
			System.out.println("se solto la flecha de derecha");
			estadoTeclas.put(key, false);
    	}
		if (key == KeyEvent.VK_SPACE) {
			System.out.println("se solto la barra de espacio");
			estadoTeclas.put(key, false);
    	}
	}
	
	public boolean estaTirandoBolas() {
		return estaSaltando;
	}
	
	public void setTirarBolas(boolean s) {
		tiroBolaDeFuego = s;
	}
	
	public boolean estaSaltando() {
		return estaSaltando;
	}
	
	public void setSaltando(boolean s) {
		estaSaltando = s;
	}
	
	public boolean elMenuEstaEnPausa() {
		return elJuegoEstaEnPausa;
	}
	
	public void setMenuEnPausa(boolean estadoMenu) {
		elJuegoEstaEnPausa = estadoMenu;
	}
	

}
