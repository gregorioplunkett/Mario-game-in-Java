package Vista;


import javax.swing.ImageIcon;
import javax.swing.JLabel;
import Entidades.EntidadGrafica;
import Logica.Hitbox;


public class ObserverGrafico extends JLabel implements Observer{
	
	private static final long serialVersionUID = 1L;
	private EntidadGrafica miEntidadGrafica;
	private Hitbox miHitbox;
	private PantallaDeJuego miPantalla;

	
	public ObserverGrafico(EntidadGrafica entidadObservadaRecibida) {
		super();
		miEntidadGrafica = entidadObservadaRecibida;
		miHitbox = entidadObservadaRecibida.getHitBox();
		actualizar();
	}
	
	public void actualizar() {
		if(miEntidadGrafica.getSprite() != null) {
			actualizarImagen();
		}
		actualizarPosicionTamaño();
	}
		
	private void actualizarImagen(){
		String rutaImagen = miEntidadGrafica.getSprite().getRutaDeSprite();
		ImageIcon icono = new ImageIcon(getClass().getClassLoader().getResource("./"+rutaImagen));
		setIcon(icono); 
		
	}
		 	
	private void actualizarPosicionTamaño(){		
		if(miEntidadGrafica.getSprite() != null) 
			setBounds(miEntidadGrafica.getX(), miEntidadGrafica.getY(), getIcon().getIconWidth(), getIcon().getIconHeight());
		
	}
	
	public void setEntidadObservada(EntidadGrafica entidadRecibida) {
		miEntidadGrafica = entidadRecibida;
	}
}