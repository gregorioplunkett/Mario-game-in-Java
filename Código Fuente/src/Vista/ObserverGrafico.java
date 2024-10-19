package Vista;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class ObserverGrafico extends JLabel implements Observer{
	
	private static final long serialVersionUID = 1L;
	private EntidadGrafica EntidadGrafica;
	private PantallaDeJuego PantallaDeJuegoAsociada;
	
	protected ObserverGrafico(EntidadGrafica entidadObservadaRecibida, PantallaDeJuego PantallaDeJuegoRecibida) {
		super();
		EntidadGrafica = entidadObservadaRecibida;
		PantallaDeJuegoAsociada = PantallaDeJuegoRecibida;
	}
	
	public void actualizar() {
		actualizarImagen();
		actualizarPosicionTamaño();
	}
	
	private void actualizarImagen(){
		String rutaImagen = EntidadGrafica.getSprite().getRutaDeSprite();
		ImageIcon icono = new ImageIcon(getClass().getClassLoader().getResource(rutaImagen));
		setIcon(icono);
	}
	
	private void actualizarPosicionTamaño(){
		int x = EntidadGrafica.getSprite().getX();
		int y = EntidadGrafica.getSprite().getY();
		int ancho = this.getIcon().getIconWidth();
		int alto = this.getIcon().getIconHeight();
		setBounds(x, y, ancho, alto);
	}
}