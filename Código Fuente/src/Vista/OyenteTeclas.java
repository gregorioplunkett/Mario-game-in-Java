package Vista;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Map;

public class OyenteTeclas extends KeyAdapter {

	private Map<Integer,Boolean> estadoTeclas;
	private boolean estaSaltando,tiroBolaDeFuego;
	
	public OyenteTeclas(Map<Integer, Boolean> mapeoRecibido) {
		estadoTeclas = mapeoRecibido;
		
	}
	
	public void keyPressed(KeyEvent e) {
		int key = e.getKeyCode();
		
		if (key == KeyEvent.VK_A)
			estadoTeclas.put(key,true);
		
		if (key == KeyEvent.VK_D) 
			estadoTeclas.put(key,true);
  
		if(key==KeyEvent.VK_W && !estaSaltando) 
			estadoTeclas.put(key,true);
		
		if(key==KeyEvent.VK_SPACE && !tiroBolaDeFuego) {
			tiroBolaDeFuego = true;
			estadoTeclas.put(key,true);
		}
	}
	
	public void keyReleased(KeyEvent e) {
		int key = e.getKeyCode();
		
		if (key == KeyEvent.VK_A) {
			estadoTeclas.put(key, false);
		}
		if (key == KeyEvent.VK_D) {
			estadoTeclas.put(key, false);
    	}
		
		if (key == KeyEvent.VK_SPACE) {
			tiroBolaDeFuego = false;
			estadoTeclas.put(key, false);
    	}
	}
	
	public boolean estaTirandoBolas() {
		return tiroBolaDeFuego;
	}
	
	public void setTirandoBolas(boolean s) {
		tiroBolaDeFuego = s;
	}
	
	public boolean estaSaltando() {
		return estaSaltando;
	}
	
	public void setSaltando(boolean s) {
		estaSaltando = s;
	}
	
}
