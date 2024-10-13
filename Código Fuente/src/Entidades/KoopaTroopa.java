package Entidades;
import Estados.KTNormal;
import Estados.EstadoKoopaTroopa;
import Estados.PersonajeEstrella;
import Estados.PersonajeFuego;
import Estados.PersonajeGrande;
import Estados.PersonajeInvencible;
import Estados.PersonajePequeño;
import Fabricas.Sprite;

public class KoopaTroopa extends Enemigo {
	private EstadoKoopaTroopa MiEstado;
	public KoopaTroopa(Sprite sprite, int x, int y, int PuntosAsociados) {
		super(sprite, x, y, PuntosAsociados);
		this.MiEstado = new KTNormal();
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
