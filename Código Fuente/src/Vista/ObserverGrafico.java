package Vista;

import java.awt.Color;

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
		if(entidadGrafica.getSprite()!=null) {
			actualizarImagen();
		}
		actualizarPosicionTamaño();
	}
		
	private void actualizarImagen(){
		String rutaImagen = entidadGrafica.getSprite().getRutaDeSprite();
		/*ImageIcon icono = null;
		try {
		 icono = new ImageIcon(getClass().getClassLoader().getResource("./"+rutaImagen));
		} catch(NullPointerException ex) {
			
			System.out.println("es nulo el icono"+rutaImagen);
		}*/
		ImageIcon icono = new ImageIcon(getClass().getClassLoader().getResource("./"+rutaImagen));
		setIcon(icono); 
		// para ver hitboxes y jlabels
		this.setOpaque(true);
		this.setForeground(Color.RED);
		//
	}
		 	
	private void actualizarPosicionTamaño(){		
		if(entidadGrafica.getSprite()!=null) {
			
			setBounds(entidadGrafica.getX(), entidadGrafica.getY(),this.getIcon().getIconWidth(),this.getIcon().getIconHeight());// usaremos este
			//setBounds(entidadGrafica.getX(), entidadGrafica.getY(), entidadGrafica.getAncho(),entidadGrafica.getAlto()); solo usar para mostrar hitbox real
		}
		else {
			//setBounds(entidadGrafica.getX(),entidadGrafica.getY(),entidadGrafica.getAncho(),entidadGrafica.getAlto());
		}
	}
	
	public void setEntidadObservada(EntidadGrafica entidadRecibida) {
		entidadGrafica = entidadRecibida;
	}
}