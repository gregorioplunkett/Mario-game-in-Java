package Entidades;

import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;


public class Lakitu extends Enemigo {
	private Spiny[] ColeccionSpiny; //probablemente no tenga sentido una coleccion de spiny
	private Spiny miSpiny; //tampoco un atributo la verdad
	
	public Lakitu(Sprite sprite, int x, int y,int ancho, int alto ,int PuntosAsociados) {
		super(sprite, x, y,ancho,alto ,PuntosAsociados);
	}
	

	public Spiny LanzarSpiny(){
		//Aqui en esta implementacion el Spiny se pierde luego de lanzarlo
		Spiny aux;
		aux = miSpiny;
		miSpiny = null;
		return aux;
	}


	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarLakitu(this,direccion);
	}
	
	public void notificarObserver() {
		super.notificarObserver();
	}

}
