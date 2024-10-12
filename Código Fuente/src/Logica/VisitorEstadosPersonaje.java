package Logica;

import Estados.*;

public interface VisitorEstadosPersonaje {
	public void visitarPersonajePequeño(PersonajePequeño estado);
	public void visitarPersonajeGrande(PersonajeGrande estado);
	public void visitarPersonajeFuego(PersonajeFuego estado);
	public void visitarPersonajeInvencible(PersonajeInvencible estado);
	public void visitarPersonajeEstrella(PersonajeEstrella estado);
}
