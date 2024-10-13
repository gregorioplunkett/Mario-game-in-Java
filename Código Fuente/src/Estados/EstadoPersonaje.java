package Estados;
import Entidades.PersonajeJugable;

public abstract class EstadoPersonaje {
	
	PersonajeJugable Mario;
	
	public EstadoPersonaje(PersonajeJugable Mario) {
		this.Mario = Mario;
	}
}
