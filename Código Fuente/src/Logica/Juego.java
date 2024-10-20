package Logica;


import Datos.Ranking;
import Fabricas.FabricaDeEntidad;
import Fabricas.FabricaDePlataforma;
import Fabricas.FabricaDePowerUp;
import Fabricas.FabricaDeSprite;
import Vista.ControladorDeVistas;


public class Juego {
	private Mapa miMapa; 
	private  ControladorDeVistas ControladorDeVistas;
	private static Juego InstanciaJuego;
	private Ranking MiRanking;
	private Thread hiloEnemigo;
	private Thread hiloJugador;
	private boolean JuegoCorriendo;
	private boolean JuegoEnPausa;
	private GeneradorDeMapa GeneradorMapaAsociado;

	private Juego() {
		//this.ControladorDeVistas = new ControladorDeVistas();
		FabricaDeSprite miFabricaSprite = new FabricaDeSprite("ruta");
		FabricaDeEntidad miFabricaEntidad = new FabricaDeEntidad(miFabricaSprite);
		FabricaDePlataforma miFabricaPlataforma = new FabricaDePlataforma(miFabricaSprite); 
		FabricaDePowerUp miFabricaPowerUp = new FabricaDePowerUp(miFabricaSprite);
		GeneradorMapaAsociado = new GeneradorDeMapa(miFabricaEntidad , miFabricaPlataforma , miFabricaPowerUp);
		miMapa = GeneradorMapaAsociado.generadorMapa("src/ParserNiveles/nivel1.txt"); 
	}
	
	public static Juego getInstancia() {
		if (InstanciaJuego == null) {
			InstanciaJuego = new Juego();
        }
        return InstanciaJuego;
	}
	
	public void IniciarJuego() {
		JuegoCorriendo = true;
		hiloEnemigo = new Thread(new Mover_Enemigo());
		hiloJugador = new Thread(new Mover_Jugador(ControladorDeVistas.getPantallaDeJuego()));
		hiloJugador.run();
		//hiloEnemigo.run(); deberia ir aca o en el constructor
		//loopJuego(); dudoso si esto se refiere a algo que necesitemos hacer que no se contemple en uno de los dos hilos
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
	
	/*private void loopJuego() {
		while(JuegoCorriendo) {
			if(JuegoEnPausa == false) {
			//	ControladorDeVistas.actualizar(); el jugador se actualiza solo cuando no esta en pausa. 
			//	miMapa.ActualizarEnemigos();
			//	miMapa.ActualizarPlataformas();
			//	miMapa.ActualizarPowerUps();
			//	
			}
			//ControladorDeVistas.renderizar();
			
		}
	}
	*/

}

