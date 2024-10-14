package Logica;


import Datos.Ranking;
import Vista.ControladorDeVistas;
import Vista.Input;

public class Juego {
	private Mapa miMapa; 
	private  ControladorDeVistas ControladorDeVistas;
	private static Juego InstanciaJuego;
	private Ranking MiRanking;
	private Thread hiloEnemigo;
	private Thread hiloJugador;
	private boolean JuegoCorriendo;
	private boolean JuegoEnPausa;

	public Juego() {
		//this.ControladorDeVistas = new ControladorDeVistas();
		JuegoEnPausa = false;
	}
	
	public static Juego getInstancia() {
		if (InstanciaJuego == null) {
			InstanciaJuego = new Juego();
        }
        return InstanciaJuego;
	}
	
	public void IniciarJuego() {
		JuegoCorriendo = true;
		loopJuego();
	}
	
	public void TerminarJuego() {
		JuegoCorriendo = false;
	}
	
	public void PausarJuego() {
		JuegoEnPausa = !JuegoEnPausa; //cambia entre pausar/reanudar
	}
	
	public Mapa getMapaDelJuego() {
		return miMapa;
	}
	
	private void loopJuego() {
		while(JuegoCorriendo) {
			if(JuegoEnPausa == false) {
			//	ControladorDeVistas.actualizar(); el jugador se actualiza solo cuando no esta en pausa. 
			}
			//ControladorDeVistas.renderizar();
		}
	}
	

}

