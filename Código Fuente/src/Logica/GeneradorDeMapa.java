package Logica;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import ControladoraDeColisiones.ControladorDeColisionesParaEnemigo;
import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable;
import Fabricas.FabricaDeEntidad;
import Fabricas.FabricaDePlataforma;
import Fabricas.FabricaDePowerUp;
import PowerUps.Hongo;
import PowerUps.Estrella;
import PowerUps.FlorDeFuego;
import PowerUps.Moneda;
import PowerUps.HongoDeVida;
import Entidades.PiranhaPlant;
import Plataformas.*;
import Entidades.*;
import PowerUps.*;

public class GeneradorDeMapa {
	private FabricaDeEntidad miFabricaEntidad;
	private FabricaDePlataforma miFabricaPlataforma;
	private FabricaDePowerUp miFabricaPowerUp;
	private String [] partesDeLaLinea;
	private int tipoEntidad, posX, posY,tieneOnoElementoEspecial;
	 
	public GeneradorDeMapa(FabricaDeEntidad fabricaEntidades, FabricaDePlataforma fabricaPlataformas, FabricaDePowerUp fabricaPowerUp) {	
		miFabricaEntidad = fabricaEntidades;
		miFabricaPlataforma = fabricaPlataformas;
		miFabricaPowerUp = fabricaPowerUp; 
	}
		
	public void generadorMapa(String rutaArchivo, Mapa mapaRecibido) { 
		try (BufferedReader lectorDeArchivo = new BufferedReader(new FileReader(rutaArchivo))){ 
	        String lineaLeida;
				while ((lineaLeida = lectorDeArchivo.readLine()) != null) {
					parsearYAgregarObjetosAlMapa(lineaLeida, mapaRecibido);
				}								
        } catch (NumberFormatException | IOException e) {
            e.printStackTrace(); 
        } 	 
	}
	
	private void parsearYAgregarObjetosAlMapa(String linea, Mapa mapaRecibido) {
		partesDeLaLinea = linea.split(","); 
	    tipoEntidad = Integer.parseInt(partesDeLaLinea[0].trim());
	    posX = Integer.parseInt(partesDeLaLinea[1].trim());
	    posY = Integer.parseInt(partesDeLaLinea[2].trim());
	    tieneOnoElementoEspecial = Integer.parseInt(partesDeLaLinea[3].trim());
	    agregarElementosLeidosAlMapa(mapaRecibido, tipoEntidad, posX, posY, tieneOnoElementoEspecial);
	}
	
	private void agregarElementosLeidosAlMapa(Mapa mapaRecibido, int tipoEntidad, int posX, int posY, int tipoPowerUp) {
	    Plataforma plataformaDeMapa;
	    Enemigo enemigoDeMapa;
	    PowerUp powerUpSueltoEnMapa;
	    PersonajeJugable personajeJugableDeMapa;	    
	    if (tipoEntidad == 20) { 
	    	switch(tipoPowerUp) {
			    	case 0:
			    		plataformaDeMapa = miFabricaPlataforma.getBloqueDePregunta(posX, posY, null);
			    		mapaRecibido.agregarPlataforma(plataformaDeMapa);
			    		break;
			    	case 1:
			    		Hongo hongo = miFabricaPowerUp.getHongo(posX, posY - 1000);
			    		mapaRecibido.agregarPowerUp(hongo);
			    		plataformaDeMapa = miFabricaPlataforma.getBloqueDePregunta(posX, posY, hongo);
			    		mapaRecibido.agregarPlataforma(plataformaDeMapa);
			    		break;
			    	case 2:
			    		FlorDeFuego flordefuego = miFabricaPowerUp.getFlorDeFuego(posX, posY - 1000);
			    		mapaRecibido.agregarPowerUp(flordefuego);
			    		plataformaDeMapa = miFabricaPlataforma.getBloqueDePregunta(posX, posY, flordefuego);
			    		mapaRecibido.agregarPlataforma(plataformaDeMapa);
			    		break;
			    	case 3:
			    		HongoDeVida hongodevida = miFabricaPowerUp.getHongoDeVida(posX, posY - 1000);
			    		mapaRecibido.agregarPowerUp(hongodevida);
			    		plataformaDeMapa = miFabricaPlataforma.getBloqueDePregunta(posX, posY, hongodevida);
			    		mapaRecibido.agregarPlataforma(plataformaDeMapa);
			    		break;
			    	case 4:
			    		Moneda moneda = miFabricaPowerUp.getMoneda(posX, posY - 1000);
			    		mapaRecibido.agregarPowerUp(moneda);
			    		plataformaDeMapa = miFabricaPlataforma.getBloqueDePregunta(posX, posY, moneda);
			    		mapaRecibido.agregarPlataforma(plataformaDeMapa);
			    		break;
			    	case 5: 
			    		Estrella estrellaCreada = miFabricaPowerUp.getEstrella(posX, posY - 1000);
			    		mapaRecibido.agregarPowerUp(estrellaCreada);
			    		plataformaDeMapa = miFabricaPlataforma.getBloqueDePregunta(posX, posY, estrellaCreada);
			    		mapaRecibido.agregarPlataforma(plataformaDeMapa);
			    		break;			    	
	    	}            		    	
	    } else {
	    	switch (tipoEntidad) {		    	
		    		case 1: {
		    			if(mapaRecibido.getPersonajeJugable()==null) {
		    				personajeJugableDeMapa = miFabricaEntidad.getPersonajeJugable(posX, posY); 
		    				mapaRecibido.agregarPersonajeJugable(personajeJugableDeMapa);
		    				ControladorDeColisionesParaPersonajeJugable controladorColisionesParaAsignar = new ControladorDeColisionesParaPersonajeJugable(mapaRecibido);
		    				personajeJugableDeMapa.getControladorDeMovimientoPersonaje().setControladorDeColisiones(controladorColisionesParaAsignar);
		    			}
		    			break;
		    		}
		    	    case 2: {
		    	    	enemigoDeMapa = miFabricaEntidad.getKoopaTroopa(posX, posY);
		    	    	ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(mapaRecibido,enemigoDeMapa);
		    	    	enemigoDeMapa.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorColisionesParaAsignar);
		    	    	mapaRecibido.agregarEnemigo(enemigoDeMapa);
		    			break;
		    	    }
		    	    case 3:{
		    	    	enemigoDeMapa = miFabricaEntidad.getGoomba(posX, posY);
		    	    	ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(mapaRecibido,enemigoDeMapa);
		    	    	enemigoDeMapa.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorColisionesParaAsignar);
		    	    	mapaRecibido.agregarEnemigo(enemigoDeMapa);
		    	    	break;
		    	    }
		    	    case 4:{
		    	    	enemigoDeMapa = miFabricaEntidad.getBuzzyBeetle(posX, posY);
		    	    	ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(mapaRecibido,enemigoDeMapa);
		    	    	enemigoDeMapa.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorColisionesParaAsignar);
		    	    	mapaRecibido.agregarEnemigo(enemigoDeMapa);
		    	    	break;
		    	    }
		    	    case 5:{
		    	    	Lakitu lakituCreado = miFabricaEntidad.getLakitu(posX, posY);
		    	    	ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(mapaRecibido,lakituCreado);
		    	    	lakituCreado.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorColisionesParaAsignar);
		    	    	lakituCreado.setAdaptadorMapa(new AdaptadorMapaEnemigos(mapaRecibido,lakituCreado));
		    	    	mapaRecibido.agregarEnemigo(lakituCreado);
		    	    	break;
		    	    }
		    	    case 6:{
		    	    	enemigoDeMapa = miFabricaEntidad.getSpiny(posX, posY);
		    	    	ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(mapaRecibido,enemigoDeMapa);
		    	    	enemigoDeMapa.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorColisionesParaAsignar);
		    	    	mapaRecibido.agregarEnemigo(enemigoDeMapa);
		    	    	break;
		    	    }
		    	    case 7:{
		    	    	plataformaDeMapa = miFabricaPlataforma.getBloqueSolido(posX, posY);
		    	    	mapaRecibido.agregarPlataforma(plataformaDeMapa);
		    	    	break;
		    	    }
		    	    case 8:{
		    	    	plataformaDeMapa = miFabricaPlataforma.getTuberia(posX, posY, null);
		    	    	mapaRecibido.agregarPlataforma(plataformaDeMapa);
		    	    	break;
		    	    }
		    	    case 9:{
		    	    	PiranhaPlant piranhaDeTuberia = miFabricaEntidad.getPiranhaPlant(posX, posY);
		    	    	plataformaDeMapa = miFabricaPlataforma.getTuberia(posX, posY,piranhaDeTuberia);
		    	    	ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(mapaRecibido,piranhaDeTuberia);
		    	    	piranhaDeTuberia.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorColisionesParaAsignar);
		    	    	mapaRecibido.agregarPlataforma(plataformaDeMapa);
		    	    	mapaRecibido.agregarEnemigo(piranhaDeTuberia);		    	    	
		    	    	break;
		    	    }
		    	    case 10:{    	
		    	    	plataformaDeMapa = miFabricaPlataforma.getLadrilloSolido(posX, posY);
		    	    	mapaRecibido.agregarPlataforma(plataformaDeMapa);
		    	    	break;
		    	    }
		    	    case 11:{
		    	    	plataformaDeMapa = miFabricaPlataforma.getBandera(posX, posY);
		    	    	mapaRecibido.agregarPlataforma(plataformaDeMapa);
		    	    	break;
		    	    }
		    	    case 12:{
		    	    	Vacio vacioDeMapa = miFabricaPlataforma.getVacio(posX, posY);
		    	    	mapaRecibido.agregarVacio(vacioDeMapa);
		    	    	break;
		    	    }
		    	    case 13:{
		    	    	powerUpSueltoEnMapa= miFabricaPowerUp.getMoneda(posX, posY);
		    	    	mapaRecibido.agregarPowerUp(powerUpSueltoEnMapa);
		    	    	break;
		    	    }
		    	    case 14:{
		    	    	powerUpSueltoEnMapa = miFabricaPowerUp.getHongo(posX, posY);
		    	    	mapaRecibido.agregarPowerUp(powerUpSueltoEnMapa);
		    	    	break;
		    	    }
		    	    case 15:{
		    	    	powerUpSueltoEnMapa = miFabricaPowerUp.getFlorDeFuego(posX, posY);
		    	    	mapaRecibido.agregarPowerUp(powerUpSueltoEnMapa);
		    	    	break;
		    	    }
		    	    case 16:{
		    	    	powerUpSueltoEnMapa = miFabricaPowerUp.getHongoDeVida(posX, posY);
		    	    	mapaRecibido.agregarPowerUp(powerUpSueltoEnMapa);
		    	    	break;
		    	    }
		    	    case 17:{
		    	    	powerUpSueltoEnMapa = miFabricaPowerUp.getEstrella(posX, posY); 
		    	    	mapaRecibido.agregarPowerUp(powerUpSueltoEnMapa);
		    	    	break;
		    	    }
		    	    case 18:{
		    	    	BloquePiso bloquePisoDeMapa = miFabricaPlataforma.getBloquePiso(posX, posY);
		    	    	mapaRecibido.agregarPiso(bloquePisoDeMapa);
		    	        break;
		    	    }		
		    }		    	    
	    }
    }
}		