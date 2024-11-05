package Logica;

import ControladoraDeColisiones.ControladorDeColisionesParaEnemigo;
import Entidades.Lakitu;
import Entidades.Spiny;
import Fabricas.Sprite;
import Vista.ObserverGrafico;

public class AdaptadorMapaLakitu extends AdaptadorMapaEnemigos {
	private Lakitu lakituAsociado;
	
	public AdaptadorMapaLakitu(Mapa mapaRecibido,Lakitu lakituRecibido) {
		super(mapaRecibido);
		lakituAsociado = lakituRecibido;
	}
	
    public Spiny crearEnemigo(int x,int y) {
        Sprite spriteSpinyIzquierda = lakituAsociado.getFabricaSprite().getSpinyOrientacionIzquierda();
        Spiny spinyIzquierda = new Spiny (spriteSpinyIzquierda, x, y,lakituAsociado.getFabricaSprite());
        ObserverGrafico observerSpinyIzquierda = new ObserverGrafico(spinyIzquierda);
        spinyIzquierda.setObserver(observerSpinyIzquierda);
        ControladorDeColisionesParaEnemigo controladorDeColisiones = new ControladorDeColisionesParaEnemigo(miMapa , spinyIzquierda);
        spinyIzquierda.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorDeColisiones);
        return spinyIzquierda;
    }

}
