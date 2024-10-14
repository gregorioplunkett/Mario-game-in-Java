package PowerUps;

import Estados.*;
import Fabricas.Sprite;

public class Moneda extends PowerUp {
	private static int PuntosMoneda = 5;
	
	public Moneda(Sprite sprite, int x, int y) {
		super(sprite,x,y);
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
