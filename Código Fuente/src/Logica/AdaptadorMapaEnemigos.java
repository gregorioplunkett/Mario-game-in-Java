package Logica;

import ControladoraDeColisiones.ControladorDeColisionesParaEnemigo;
import Entidades.Enemigo;
import Entidades.Lakitu;
import Entidades.Spiny;
import Fabricas.Sprite;
import Vista.ObserverGrafico;

public abstract class AdaptadorMapaEnemigos {
    protected Mapa miMapa;

    public AdaptadorMapaEnemigos(Mapa mapaRecibido) {
        miMapa = mapaRecibido;
    }

    public void agregarEnemigo(Enemigo enemigo) {
        miMapa.agregarEnemigo(enemigo);
    }

    public void quitarEnemigo(Enemigo enemigo) {
        miMapa.quitarEnemigo(enemigo);
    }
    
    public abstract Enemigo crearEnemigo(int x, int y);

}
