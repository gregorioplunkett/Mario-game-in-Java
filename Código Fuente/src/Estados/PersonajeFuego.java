package Estados;

import Entidades.PersonajeJugable;

public class PersonajeFuego extends EstadoPersonaje {
	
	BolaFuego bolafuego;
	
	public PersonajeFuego(PersonajeJugable Mario) {
		super(Mario);
	}
}
