package Entidades;
import Estados.EstadoKoopaTroopa;
import Estados.KTNormal;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class KoopaTroopa extends Enemigo {
	private EstadoKoopaTroopa MiEstado;
	public KoopaTroopa(Sprite sprite, int x, int y, int PuntosAsociados) {
		super(sprite, x, y, PuntosAsociados);
		this.MiEstado = new KTNormal(this);
	}
	
	public void SetEstado(EstadoKoopaTroopa estado){
		MiEstado = estado;
	}

	public void accept(VisitorPersonaje visitor) {
		
	}


}
