package Vista;

import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

import Logica.HitBox;

public class ObserverGrafico extends JLabel implements Observer{
	
	private static final long serialVersionUID = 1L;
	private EntidadGrafica EntidadGrafica;
	private HitBox hb;
	private PantallaDeJuego miPantalla;
	
	public ObserverGrafico(EntidadGrafica entidadObservadaRecibida) {
		super();
		EntidadGrafica = entidadObservadaRecibida;
		hb = entidadObservadaRecibida.getHitBox();
		actualizar();
	}
	
	public void actualizar() {
		actualizarImagen();
		actualizarPosicionTamaño();
	}
	
	private void actualizarImagen(){
		String rutaImagen = EntidadGrafica.getSprite().getRutaDeSprite();
		ImageIcon icono = new ImageIcon(getClass().getResource(rutaImagen));
		//ImageIcon icono = new ImageIcon("./"+rutaImagen);
		Image image = icono.getImage();
		Image newImg = image.getScaledInstance(50, 45, java.awt.Image.SCALE_SMOOTH);		//No puedo agrandar gifs

	    //Image image = icono.getImage();
	

		 //ImageIcon newImgIcon = new ImageIcon(newImg);//
		// icono.setImage(newImg);
		setIcon(icono);
		
		
		
		 
	}
	
	
	
	private void actualizarPosicionTamaño(){
		int x = EntidadGrafica.getX();
		int y = EntidadGrafica.getY();
		//int ancho =hb.getAncho();
		//int alto = hb.getAlto();
		setBounds(hb.getPosX(), hb.getPosY(), hb.getAncho(),hb.getAlto());
	}
}