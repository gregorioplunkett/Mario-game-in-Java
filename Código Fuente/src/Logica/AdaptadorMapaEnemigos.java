package Logica;

import ControladoraDeColisiones.ControladorDeColisionesParaEnemigo;
import Entidades.Enemigo;
import Entidades.Lakitu;
import Entidades.Spiny;
import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;
import Vista.ObserverGrafico;

public class AdaptadorMapaEnemigos {

	private Mapa miMapa;
	private Lakitu lakituAsociado;
	
	public AdaptadorMapaEnemigos(Mapa mapaRecibido,Lakitu lakituRecibido) {
		miMapa = mapaRecibido;
		lakituAsociado = lakituRecibido;
	}
	
	public void AgregarEnemigo(Enemigo enemigo) {
		miMapa.AgregarEnemigo(enemigo);
	}
	
	public void QuitarEnemigo(Enemigo enemigo) {
		miMapa.QuitarEnemigo(enemigo);
	}
	
	public Spiny crearSpiny(int x,int y) {
		
		Sprite spriteSpinyIzquierda = lakituAsociado.getFabricaSprite().getSpinyOrientacionIzquierda();
        Spiny spinyIzquierda = new Spiny (spriteSpinyIzquierda, x, y,40, 40,lakituAsociado.getFabricaSprite());
        ObserverGrafico observerSpinyIzquierda = new ObserverGrafico(spinyIzquierda);
        spinyIzquierda.setObserver(observerSpinyIzquierda);
        ControladorDeColisionesParaEnemigo controladorDeColisiones = new ControladorDeColisionesParaEnemigo(miMapa,spinyIzquierda);
        spinyIzquierda.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorDeColisiones);
        return spinyIzquierda;
	}
	
	
}
