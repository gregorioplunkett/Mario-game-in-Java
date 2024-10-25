package Vista;

import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

import Logica.HitBox;

public class ObserverGrafico extends JLabel implements Observer{
	
	private static final long serialVersionUID = 1L;
	private EntidadGrafica EntidadGrafica;
	private HitBox miHitbox;
	private PantallaDeJuego miPantalla;
	
	public ObserverGrafico(EntidadGrafica entidadObservadaRecibida) {
		super();
		EntidadGrafica = entidadObservadaRecibida;
		miHitbox = entidadObservadaRecibida.getHitBox();
		actualizar();
	}
	
	public void actualizar() {
		actualizarImagen();
		actualizarPosicionTamaño();
	}
	
	
	private void actualizarImagen(){
		String rutaImagen = EntidadGrafica.getSprite().getRutaDeSprite();
		ImageIcon icono = new ImageIcon(getClass().getResource(rutaImagen));
		Image image = icono.getImage();
		Image newImg = image.getScaledInstance(50, 45, java.awt.Image.SCALE_SMOOTH);		//No puedo agrandar gif
		setIcon(icono);
	}
	
	 
	
	private void actualizarPosicionTamaño(){
		
		setBounds(EntidadGrafica.getX(), EntidadGrafica.getY(), EntidadGrafica.getSprite().getAncho(),EntidadGrafica.getSprite().getAlto());
	
	}
}