package Vista;

import javax.sound.sampled.*;

import java.io.File;
import java.io.IOException;


public class Sonido {
	
	private Clip clip;
	
	public Sonido() {
		
	}
	//Constructor vacio a chequear
	//Metodo ReproducirSonido a chequear 
	public void ReproducirSonido(String RutaDelArchivo) {
		try {
            AudioInputStream AudioAReproducir = AudioSystem.getAudioInputStream(new File(RutaDelArchivo));
            clip = AudioSystem.getClip();
            clip.open(AudioAReproducir);
            clip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
		
	}
	
	public void reproducirSalto() {
		ReproducirSonido("src/Sonido/SonidoSalto.wav");
	}
	
	//Agregar Todos Los Sonidos
	
	public void DetenerSonido() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
            clip.close();
        }
    }
	
	

}
