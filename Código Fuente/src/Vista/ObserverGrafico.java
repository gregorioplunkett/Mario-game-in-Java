package Vista;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class ObserverGrafico extends JLabel implements Observer{
	
	private static final long serialVersionUID = 1L;
	private EntidadGrafica EntidadGrafica;
	
	protected ObserverGrafico(EntidadGrafica entidadObservadaRecibida) {
		super();
		EntidadGrafica = entidadObservadaRecibida;
	}
	
	public void actualizar() {
		actualizarImagen();
		actualizarPosicionTamaño();
	}
	
	protected void actualizarImagen(){
		String ruta_imagen = EntidadGrafica.getSprite().getRutaDeSprite();
		ImageIcon icono = new ImageIcon(getClass().getClassLoader().getResource(ruta_imagen));
		setIcon(icono);
	}
	
	protected void actualizarPosicionTamaño(){
		int x = EntidadGrafica.getSprite().getX();
		int y = EntidadGrafica.getSprite().getY();
		int ancho = this.getIcon().getIconWidth();
		int alto = this.getIcon().getIconHeight();
		setBounds(x, y, ancho, alto);
	}
}