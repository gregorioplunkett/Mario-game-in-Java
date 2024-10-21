package Entidades;
import Estados.EstadoKoopaTroopa;
import Estados.KTNormal;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class KoopaTroopa extends Enemigo {
	private EstadoKoopaTroopa MiEstado;
	private int vidasKT;
	public KoopaTroopa(Sprite sprite, int x, int y,int ancho, int alto ,int PuntosAsociados) {
		super(sprite, x, y,ancho,alto ,PuntosAsociados);
		this.MiEstado = new KTNormal(this);
	}
	
	public void SetEstado(EstadoKoopaTroopa estado){
		MiEstado = estado;
	}

	public void accept(VisitorPersonaje visitor,String direccion) {
		visitor.visitarKoopaTroopa(this,direccion);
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
