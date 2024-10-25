package Entidades;
import Estados.BBEstadoCaparazon;
import Estados.EstadoKoopaTroopa;
import Estados.KTEstadoCaparazon;
import Estados.KTNormal;
import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public class KoopaTroopa extends Enemigo {
	private EstadoKoopaTroopa MiEstado;
	private int vidasKT;
	private FabricaDeSprite fabricaSprite;
	private boolean perdiovida = false;
	
	public KoopaTroopa(Sprite sprite, int x, int y,int ancho, int alto,FabricaDeSprite fabricasprite) {
		super(sprite, x, y,ancho,alto);
		MiEstado = new KTNormal(this);
		vidasKT = 2;
		fabricaSprite = fabricasprite;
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
			perdiovida = true;
			MiEstado = new KTEstadoCaparazon(this);
			spriteEntidad = fabricaSprite.getKoopaTroopaModoCaparazon();
		
	}
	
	public FabricaDeSprite getFabricaSprite() {
		return fabricaSprite; 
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

	@Override
	public boolean perdioVida() {

		return perdiovida;
	}
}
