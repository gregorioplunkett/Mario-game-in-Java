package Logica;

import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public interface ObjetoColisionable {
    void accept(VisitorPersonaje visitor, DireccionColision direccion);
}
