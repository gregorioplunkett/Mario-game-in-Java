package Entidades;

import Fabricas.Sprite;
import Logica.VisitorPersonaje;


public class Lakitu extends Enemigo {
	private Spiny[] ColeccionSpiny; //probablemente no tenga sentido una coleccion de spiny
	private Spiny miSpiny; //tampoco un atributo la verdad
	
	public Lakitu(Sprite sprite, int x, int y, int PuntosAsociados) {
		super(sprite, x, y, PuntosAsociados);
	}
	

	public Spiny LanzarSpiny(){
		//Aqui en esta implementacion el Spiny se pierde luego de lanzarlo
		Spiny aux;
		aux = miSpiny;
		miSpiny = null;
		return aux;
	}


	public void accept(VisitorPersonaje visitor,String direccion) {
		visitor.visitarLakitu(this,direccion);
	}
	
	public void notificarObserver() {
		super.notificarObserver();
	}

}
