package Logica;

import Entidades.BuzzyBeetle;
import Entidades.Enemigo;
import Entidades.Goomba;
import Entidades.KoopaTroopa;
import Entidades.Lakitu;
import Entidades.PiranhaPlant;
import Entidades.Spiny;
import Estados.*;
import Plataformas.Bandera;
import Plataformas.BloqueDePregunta;
import Plataformas.BloqueEscalera;
import Plataformas.BloquePiso;
import Plataformas.BloqueSolido;
import Plataformas.LadrilloSolido;
import Plataformas.Plataforma;
import Plataformas.Tuberia;
import Plataformas.Vacio;
import PowerUps.Estrella;
import PowerUps.FlorDeFuego;
import PowerUps.Hongo;
import PowerUps.HongoDeVida;
import PowerUps.Moneda;
import PowerUps.PowerUp;
import Vista.ControladorDeColisionesParaPersonajeJugable.DireccionColision;

public interface VisitorPersonaje {
	public void visitarEstrella(Estrella estrella,DireccionColision direccion);
	public void visitarFlorDeFuego(FlorDeFuego flordefuego,DireccionColision direccion);
	public void visitarHongo(Hongo hongo,DireccionColision direccion);
	public void visitarHongoDeVida(HongoDeVida hongodevida,DireccionColision direccion);
	public void visitarMoneda(Moneda moneda,DireccionColision direccion);
	public void visitarBandera(Bandera bandera, DireccionColision direccion);
	public void visitarBloqueDePregunta(BloqueDePregunta bloquedepregunta, DireccionColision direccion);
	public void visitarBloqueEscalera(BloqueEscalera bloqueescalera, DireccionColision direccion);
	public void visitarBloquePiso(BloquePiso bloquepiso, DireccionColision direccion);
	public void visitarBloqueSolido(BloqueSolido bloquesolido, DireccionColision direccion);
	public void visitarLadrilloSolido(LadrilloSolido ladrillosolido, DireccionColision direccion);
	public void visitarTuberia(Tuberia tuberia, DireccionColision direccion);
	public void visitarVacio(Vacio vacio, DireccionColision direccion);
	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, DireccionColision direccion);
	public void visitarGoomba(Goomba goomba, DireccionColision direccion);
	public void visitarKoopaTroopa(KoopaTroopa koopatroopa, DireccionColision direccion);
	public void visitarLakitu(Lakitu lakitu,DireccionColision direccion);
	public void visitarPiranhaPlant(PiranhaPlant piranhaplant, DireccionColision direccion);
	public void visitarSpiny(Spiny spiny,DireccionColision direccion);
	

}
