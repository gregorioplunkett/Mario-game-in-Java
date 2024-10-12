package Entidades;

import Logica.VisitorEstadosPersonaje;

public abstract class Enemigo extends Entidad implements VisitorEstadosPersonaje {
	protected int PuntosAsociados;
}
