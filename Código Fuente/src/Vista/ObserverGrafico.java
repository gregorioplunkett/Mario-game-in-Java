package Vista;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import Logica.HitBox;

public class ObserverGrafico extends JLabel implements Observer{
	
	private static final long serialVersionUID = 1L;
	private EntidadGrafica entidadGrafica;
	private HitBox miHitbox;
	private PantallaDeJuego miPantalla;
	
	public ObserverGrafico(EntidadGrafica entidadObservadaRecibida) {
		super();
		entidadGrafica = entidadObservadaRecibida;
		miHitbox = entidadObservadaRecibida.getHitBox();
		actualizar();
	}
	
	public void actualizar() {
		actualizarImagen();
		actualizarPosicionTamaño();
	}
		
	private void actualizarImagen(){
		String rutaImagen = entidadGrafica.getSprite().getRutaDeSprite();		
		ImageIcon icono = new ImageIcon(getClass().getClassLoader().getResource("./"+rutaImagen));
		setIcon(icono); 
	}
		 	
	private void actualizarPosicionTamaño(){		
		setBounds(entidadGrafica.getX(), entidadGrafica.getY(), entidadGrafica.getSprite().getAncho(),entidadGrafica.getSprite().getAlto());	
	}
	
	public void setEntidadObservada(EntidadGrafica entidadRecibida) {
		entidadGrafica = entidadRecibida;
	}
}