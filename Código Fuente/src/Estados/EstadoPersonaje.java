package Estados;
import Entidades.PersonajeJugable;
import Logica.VisitorPersonaje;
import Vista.ControladorDeColisiones;

public abstract class EstadoPersonaje implements VisitorPersonaje{
	
	PersonajeJugable Mario;
	
	public EstadoPersonaje(PersonajeJugable Mario) {
		this.Mario = Mario;
	}
	
	
}
