package Logica;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public interface ObjetoColisionable {
	
    void accept(VisitorPersonaje visitor, DireccionColision direccionDeColision);
    
}
