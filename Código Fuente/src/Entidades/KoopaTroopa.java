package Entidades;

import Estados.EstadoKoopaTroopa;
import Estados.PersonajeEstrella;
import Estados.PersonajeFuego;
import Estados.PersonajeGrande;
import Estados.PersonajeInvencible;
import Estados.PersonajePequeño;

public class KoopaTroopa extends Enemigo {
	private EstadoKoopaTroopa MiEstado;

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
