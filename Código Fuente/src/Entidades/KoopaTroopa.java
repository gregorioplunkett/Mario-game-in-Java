package Entidades;
import Estados.EstadoKoopaTroopa;
import Estados.KTNormal;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class KoopaTroopa extends Enemigo {
	private EstadoKoopaTroopa MiEstado;
	private int vidasKT;
	public KoopaTroopa(Sprite sprite, int x, int y, int PuntosAsociados) {
		super(sprite, x, y, PuntosAsociados);
		this.MiEstado = new KTNormal(this);
	}
	
	public void SetEstado(EstadoKoopaTroopa estado){
		MiEstado = estado;
	}

	public void accept(VisitorPersonaje visitor) {
		visitor.visitarKoopaTroopa(this);
	}

	public int getVidasKT() {
		return vidasKT;
	}

	public void PerderUnaVida() {
		if (vidasKT == 2) {
			vidasKT--;
			//cambiar sprite a caparazon
		}
		
	}
	
	public void notificarObserver() {
		super.notificarObserver();
	}


}
