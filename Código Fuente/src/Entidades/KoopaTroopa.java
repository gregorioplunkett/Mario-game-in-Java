package Entidades;
import Estados.BBEstadoCaparazon;
import Estados.EstadoKoopaTroopa;
import Estados.KTEstadoCaparazon;
import Estados.KTNormal;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public class KoopaTroopa extends Enemigo {
	private EstadoKoopaTroopa MiEstado;
	private int vidasKT;
	public KoopaTroopa(Sprite sprite, int x, int y,int ancho, int alto) {
		super(sprite, x, y,ancho,alto);
		this.MiEstado = new KTNormal(this);
		vidasKT = 2;
	}
	
	public void SetEstado(EstadoKoopaTroopa estado){
		MiEstado = estado;
	}

	public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
		visitor.visitarKoopaTroopa(this,direccion);
	}

	public int getVidasKT() {
		return vidasKT;
	}

	public void PerderUnaVida() {
			vidasKT--;
			MiEstado = new KTEstadoCaparazon(this);
		
	}
	
	public void notificarObserver() {
		super.notificarObserver();
	}


	public void cambiarOrientacion() {
		MiEstado.cambiarOrientacion();
	}

	@Override
	public boolean estaVivo() {
		boolean vivo = false;
		if (vidasKT>0)
			vivo = true;
		return vivo;
	}
}
