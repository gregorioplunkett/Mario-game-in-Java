package Logica;

import Entidades.Enemigo;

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
