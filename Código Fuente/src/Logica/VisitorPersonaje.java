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

public interface VisitorPersonaje {
	public void visitarEstrella(Estrella estrella,String direccion);
	public void visitarFlorDeFuego(FlorDeFuego flordefuego,String direccion);
	public void visitarHongo(Hongo hongo,String direccion);
	public void visitarHongoDeVida(HongoDeVida hongodevida,String direccion);
	public void visitarMoneda(Moneda moneda,String direccion);
	public void visitarBandera(Bandera bandera, String direccion);
	public void visitarBloqueDePregunta(BloqueDePregunta bloquedepregunta, String direccion);
	public void visitarBloqueEscalera(BloqueEscalera bloqueescalera, String direccion);
	public void visitarBloquePiso(BloquePiso bloquepiso, String direccion);
	public void visitarBloqueSolido(BloqueSolido bloquesolido, String direccion);
	public void visitarLadrilloSolido(LadrilloSolido ladrillosolido, String direccion);
	public void visitarTuberia(Tuberia tuberia, String direccion);
	public void visitarVacio(Vacio vacio, String direccion);
	public void visitarBuzzyBeetle(BuzzyBeetle buzzybeetle, String direccion);
	public void visitarGoomba(Goomba goomba, String direccion);
	public void visitarKoopaTroopa(KoopaTroopa koopatroopa, String direccion);
	public void visitarLakitu(Lakitu lakitu, String direccion);
	public void visitarPiranhaPlant(PiranhaPlant piranhaplant, String direccion);
	public void visitarSpiny(Spiny spiny, String direccion);
	

}
