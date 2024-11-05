package Fabricas;

public class FabricaDeSprite {
	private String rutaDeCarpeta;
	
	public FabricaDeSprite(String rutaDeCarpetaRecibida) {
		rutaDeCarpeta = rutaDeCarpetaRecibida;
	}
	
	public Sprite getPersonajeJugablePequeñoOrientacionDerecha() { 
		String ruta = rutaDeCarpeta + "MarioPequeñoOrientacionDerecha.png";
        return new Sprite(ruta);
	} 
	
	public Sprite getPersonajeJugablePequeñoOrientacionIzquierda() { 
		String ruta = rutaDeCarpeta + "MarioPequeñoOrientacionIzquierda.png";
		return new Sprite(ruta);
	}
	
	public Sprite getPersonajeJugableCorriendoAderecha() { 
		String ruta = rutaDeCarpeta + "MarioPequeñoCorriendoALaDerecha.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getPersonajeJugableCorriendoAIzquierda() { 
		String ruta = rutaDeCarpeta + "MarioPequeñoCorriendoAizquierda.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getPersonajeJugableSaltoDerecha() { 
		String ruta = rutaDeCarpeta + "MarioPequeñoSaltandoADerecha.png";
		return new Sprite(ruta); 
	}
	
	public Sprite getPersonajeJugableSaltoIzquierda() {  
		String ruta = rutaDeCarpeta + "MarioPequeñoSaltandoAizquierda.png";
		return new Sprite(ruta);
	}
	
	public Sprite getPersonajeJugableFuegoOrientacionIzquierda() { 
		String ruta = rutaDeCarpeta + "MarioFuegoOrientacionAizquierda.png";
		return new Sprite(ruta);
	}
	
	public Sprite getPersonajeJugableFuegoOrientacionDerecha() { 
		String ruta = rutaDeCarpeta + "MarioFuegoOrientacionAderecha.png";
		return new Sprite(ruta);
	}
	
	public Sprite getPersonajeJugableFuegoCorriendoAizquierda() { 
		String ruta = rutaDeCarpeta + "SuperMarioFuegoCorriendoAIzquierda.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getPersonajeJugableFuegoCorriendoAderecha() { 
		String ruta = rutaDeCarpeta + "MarioFuegoCorriendoAderecha.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getPersonajeJugableSuperCorriendoAderecha() { 
		String ruta = rutaDeCarpeta + "SuperMarioCorriendoAderecha.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getPersonajeJugableSuperCorriendoAizquierda() { 
		String ruta = rutaDeCarpeta + "SuperMarioCorriendoAizquierda.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getPersonajeJugableSuperOrientacionAizquierda() { 
		String ruta = rutaDeCarpeta + "SuperMarioOrientacionIzquierda.png";
		return new Sprite(ruta);
	}
	
	public Sprite getPersonajeJugableSuperOrientacionAderecha() { 
		String ruta = rutaDeCarpeta + "SuperMarioOrientacionDerecha.png";
		return new Sprite(ruta);
	}
	
	public Sprite getPersonajeJugableSuperSaltandoAizquierda() { 
		String ruta = rutaDeCarpeta + "SuperMarioSaltandoAizquierda.png";
        return new Sprite(ruta);
	}
	
	public Sprite getPersonajeJugableSuperSaltandoAderecha() { 
		String ruta = rutaDeCarpeta + "SuperMarioSaltandoAderecha.png";
		return new Sprite(ruta);
	}
	
	public Sprite getPersonajeJugableInvencibleOrientacionAizquierda() { 
		String ruta = rutaDeCarpeta + "MarioInvencibleOrientacionizquierda.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getPersonajeJugableInvencibleOrientacionAderecha() { 
		String ruta = rutaDeCarpeta + "MarioInvencibleOrientacionDerecha.gif";
		return new Sprite(ruta);
	}
	
	 
	public Sprite getPersonajeJugableInvencibleCorriendoAizquierda() { 
		String ruta = rutaDeCarpeta + "MarioInvencibleCorriendoAizquierda.png";
		return new Sprite(ruta);
	}
	
	public Sprite getKoopaTroopaCaminandoAderecha() { 
		String ruta = rutaDeCarpeta + "KoopaTroopaCaminandoAderecha.gif"; 
		return new Sprite(ruta);
	}
	
	public Sprite getKoopaTroopaCaminandoAizquierda() { 
		String ruta = rutaDeCarpeta + "KoopaTroopaCaminandoAizquierda.gif"; 
		return new Sprite(ruta);
	}
	
	public Sprite getKoopaTroopaModoCaparazon() {  
		String ruta = rutaDeCarpeta + "KoopaTroopaCaparazon.png"; 
		return new Sprite(ruta);
	} 
	
	public Sprite getKoopaTroopaMuerto() { 
		String ruta = rutaDeCarpeta + "KoopaTroopaMuerto.gif"; 
		return new Sprite(ruta);
	}
	
	public Sprite getGoomba(){ 
		String ruta = rutaDeCarpeta + "Goomba.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getGoombaMuerto(){ 
		String ruta = rutaDeCarpeta + "GoombaMuerto.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getBuzzyBeetleCaminandoAizquierda() { 
		String ruta = rutaDeCarpeta + "BuzzyBeetleCaminandoAIzquierda.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getBuzzyBeetleCaminandoADerecha() { 
		String ruta = rutaDeCarpeta + "BuzzyBeetleCaminandoADerecha.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getBuzzyBeetleModoCaparazon() { 
		String ruta = rutaDeCarpeta + "BuzzyBeetleCaparazon.png";
		return new Sprite(ruta);
	}
	
	public Sprite getLakituOrientacionDerecha() {			
		String ruta = rutaDeCarpeta + "LakituOrientacionDerecha.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getLakituOrientacionIzquierda() {			
		String ruta = rutaDeCarpeta + "LakituOrientacionIzquierda.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getLakituMuerto() {			
		String ruta = rutaDeCarpeta + "LakituOMuerto.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getSpinyOrientacionDerecha() {			
		String ruta = rutaDeCarpeta + "SpinyOrientacionDerecha.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getSpinyOrientacionIzquierda() {			
		String ruta = rutaDeCarpeta + "SpinyOrientacionIzquierda.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getSpinyHuevo(){			
		String ruta = rutaDeCarpeta + "SpinyHuevo.gif";
		return new Sprite(ruta);
	}

	public Sprite getSpinyMuerto(){			
		String ruta = rutaDeCarpeta + "SpinyMuerto.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getPiranhaPlant() {	   
		String ruta = rutaDeCarpeta + "PiranaPlant.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getBloqueDePregunta() { 
		String ruta = rutaDeCarpeta + "BloqueDePregunta.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getBloqueSolido() { 
		String ruta = rutaDeCarpeta + "BloqueSolido.png";
		return new Sprite(ruta);
	}
	
	public Sprite getBloquePiso() { 
		String ruta = rutaDeCarpeta + " ";
		return new Sprite(ruta);
	}
	
	public Sprite getVacio() {  
		String ruta = rutaDeCarpeta + " ";
		return new Sprite(ruta);
	}
	
	public Sprite getTuberia() {   
		String ruta = rutaDeCarpeta + "Tuberia.png";
		return new Sprite(ruta);
	}
	
	public Sprite getLadrilloSolido() {  
		String ruta = rutaDeCarpeta + "BloqueDeLadrillo.png"; 
		return new Sprite(ruta);
	}
	
	public Sprite getBandera() {	
		String ruta = rutaDeCarpeta + "BanderaFinDelMapa.png";
		return new Sprite(ruta);
	}
	
	public Sprite getEstrella() {
		String ruta = rutaDeCarpeta + "Estrella.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getHongo() { 
		String ruta = rutaDeCarpeta + "SuperHongo.png";  
		return new Sprite(ruta);
	}
	
	public Sprite getFlorDeFuego() { 
		String ruta = rutaDeCarpeta + "FlorDeFuego.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getHongoDeVida() { 
		String ruta = rutaDeCarpeta + "HongoDeVida.png";
		return new Sprite(ruta);
	}
	
	public Sprite getMoneda() { 
		String ruta = rutaDeCarpeta + "Moneda.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getBolaDeFuego(){			
		String ruta = rutaDeCarpeta + "BolaDeFuego.gif";
		return new Sprite(ruta);
	}
	
	public Sprite getFondoDeJuego() {
		String ruta = rutaDeCarpeta + "FondoDelJuego2.png";
		return new Sprite(ruta);
	}
}
