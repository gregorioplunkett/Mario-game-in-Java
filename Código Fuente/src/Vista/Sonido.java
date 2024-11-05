package Vista;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class Sonido {	
	private Clip reproducirSonido;
    private Clip musicaDelJuego; 
    
    public Sonido() {
       
	}
	
    public void ReproducirSonidoDeAccion(String rutaDelArchivoDelSonido) {   	
        try { 
            AudioInputStream audioAReproducir = AudioSystem.getAudioInputStream(new File(rutaDelArchivoDelSonido));
            reproducirSonido = AudioSystem.getClip();
            reproducirSonido.open(audioAReproducir);
            reproducirSonido.start(); 
            
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    public void reproducirMusicaDelJuegoEnBucle(String rutaDelArchivoDelSonido) {
        try {
            detenerMusicaDelJuego(); // Aseguramos detener cualquier música anterior
            AudioInputStream audioAReproducir = AudioSystem.getAudioInputStream(new File(rutaDelArchivoDelSonido));
            musicaDelJuego = AudioSystem.getClip();
            musicaDelJuego.open(audioAReproducir);
            //musicaDelJuego.start();
            musicaDelJuego.loop(Clip.LOOP_CONTINUOUSLY);
      
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }
    public void SonidoDeAumentarUnaVida() {
    	ReproducirSonidoDeAccion("src/Sonido/SonidoAumentarVida.wav");
    }
    
    public void SonidoDeLanzarBolaDeFuego() {
    	ReproducirSonidoDeAccion("src/Sonido/SonidoDeBolaDeFuego.wav");
    }
    
    public void SonidoDeGameOver() {
    	ReproducirSonidoDeAccion("src/Sonido/SonidoGameOver.wav");
    }
    
    public void SonidoDeRecoleccionDeMoneda() {
    	ReproducirSonidoDeAccion("src/Sonido/SonidoMoneda.wav");
    }
    
    public void SonidoDePisarEntidad() {
    	ReproducirSonidoDeAccion("src/Sonido/SonidoPisotonAentidad.wav");
    }
    
    public void SonidoDeMarioMuere() {
    	ReproducirSonidoDeAccion("src/Sonido/SonidoMarioMuere.wav");
    }
    
    public void SonidoDeSalto() {
    	ReproducirSonidoDeAccion("src/Sonido/SonidoSalto.wav");
    }
    
    public void SonidoDeRecoleccionDePowerUp() {
    	ReproducirSonidoDeAccion("src/Sonido/SonidoRecoleccionDePowerUp.wav");
    }
    
    public void SonidoDeHongoDeVida() {
    	ReproducirSonidoDeAccion("src/Sonido/SonidoHongoDeVida.wav");
    }
    
    public void SonidoDeBandera() {
    	ReproducirSonidoDeAccion("src/Sonido/SonidoDeBandera.wav");
    }
    
    public void SonidoDeMuerte() {
    	ReproducirSonidoDeAccion("src/Sonido/SonidoDeMuerte.wav");
    }
    
    public void SonidoRomperLadrillo() {
    	ReproducirSonidoDeAccion("src/Sonido/SonidoRomperLadrillo.wav");
    }
    
    public void SonidoBloqueSueltaPowerUp() {
    	ReproducirSonidoDeAccion("src/Sonido/BloqueSueltaPowerUp.wav");
    }
    
    public void SonidoBloqueSolido() {
    	ReproducirSonidoDeAccion("src/Sonido/BloqueSolido.wav");
    }
    
    public void SonidoPierdePowerUp() {
    	ReproducirSonidoDeAccion("src/Sonido/SonidoPierdePowerUp.wav");
    }
    
    public void IniciarReproducirCancionDelJuegoOriginal() {
    	reproducirMusicaDelJuegoEnBucle("src/Sonido/CancionDelJuego.wav");
	}
    
    public void ReproducirCancionDelJuegoCastelvania() {
    	reproducirMusicaDelJuegoEnBucle("src/Sonido/MusicaCastlevania.wav");
	}
    
    public void detenerMusicaDelJuego() {
        
    	if(musicaDelJuego == null) {
    		System.out.println("la musica es nula");
    	}

    	if (musicaDelJuego != null && musicaDelJuego.isRunning()) {
            musicaDelJuego.stop();
            musicaDelJuego.flush();
            musicaDelJuego.close();
            musicaDelJuego = null;
            System.out.println("Música detenida correctamente.");
       }
    }
    
    public void detenerTemporalmenteMusicaDelJuego() {
    	if(musicaDelJuego == null) {
    		System.out.println("la musica es nula");
    	}
    	musicaDelJuego.stop();
    }
    
    public void resumirMusicaDelJuego() {
    	if(musicaDelJuego == null) {
    		System.out.println("la musica es nula");
    	}
    	musicaDelJuego.loop(Clip.LOOP_CONTINUOUSLY);
    }
    
    public void detenerSonidoDeAccion() {
      
    	if (reproducirSonido != null && reproducirSonido.isRunning()) {
            reproducirSonido.stop();
            reproducirSonido.close();
        }
    }
 
}