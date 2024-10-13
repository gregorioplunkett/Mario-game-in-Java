package Entidades;
import Estados.PersonajeEstrella;
import Estados.PersonajeFuego;
import Estados.PersonajeGrande;
import Estados.PersonajeInvencible;
import Estados.PersonajePequeño;
import Fabricas.Sprite;

public class Lakitu extends Enemigo {
	private Spiny[] ColeccionSpiny; //probablemente no tenga sentido una coleccion de spiny
	private Spiny miSpiny; //tampoco un atributo la verdad
	
	public Lakitu(Sprite sprite, int x, int y, int PuntosAsociados) {
		super(sprite, x, y, PuntosAsociados);
	}
	
	@Override
	public void visitarPersonajePequeño(PersonajePequeño estado) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitarPersonajeGrande(PersonajeGrande estado) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitarPersonajeFuego(PersonajeFuego estado) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitarPersonajeInvencible(PersonajeInvencible estado) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitarPersonajeEstrella(PersonajeEstrella estado) {
		// TODO Auto-generated method stub
		
	}


	
	

}
