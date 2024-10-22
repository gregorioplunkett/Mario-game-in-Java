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
	public KoopaTroopa(Sprite sprite, int x, int y,int ancho, int alto ,int PuntosAsociados) {
		super(sprite, x, y,ancho,alto ,PuntosAsociados);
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
		if (vidasKT == 2) {
			vidasKT--;
			MiEstado = new KTEstadoCaparazon(this);
		}
		
	}
	
	public void notificarObserver() {
		super.notificarObserver();
	}



}
