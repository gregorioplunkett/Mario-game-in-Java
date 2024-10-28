package Vista;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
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
		
			ImageIcon icono = new ImageIcon(getClass().getClassLoader().getResource("./"+rutaImagen));
			//ImageIcon icono = new ImageIcon(this.getClass().getResource(rutaImagen));
		//	img = ImageIO.read(new File("./src"+rutaImagen));
			//img = ImageIO.read(new File("./src/Imagenes/BloqueSolido.png/"));
			//img = ImageIO.read(new File("C://Users//Pc//Documents//UNS//Ing de sistemas//Tecnologia de Programacion//Proyecto_TDP//RepositorioDelProyecto//p-comision-11//Código Fuente//src//Imagenes/BloqueSolido.png"));
		
		//ImageIcon icono = new ImageIcon(img);
		//Image image = icono.getImage();
		//Image newImg = image.getScaledInstance(50, 45, java.awt.Image.SCALE_SMOOTH);		//No puedo agrandar gif
		setIcon(icono);
	}
	
	 
	
	private void actualizarPosicionTamaño(){
		
		setBounds(EntidadGrafica.getX(), EntidadGrafica.getY(), EntidadGrafica.getSprite().getAncho(),EntidadGrafica.getSprite().getAlto());
	
	}
	
	public void setEntidadObservada(EntidadGrafica entidadRecibida) {
		EntidadGrafica = entidadRecibida;
	}
}