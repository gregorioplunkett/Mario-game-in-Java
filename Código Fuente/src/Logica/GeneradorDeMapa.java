package Logica;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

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
/*
	private FabricaDeEntidad MiFabricaEntidad;
	private FabricaDePlataforma MiFabricaPlataforma;
	private FabricaDePowerUp MiFabricaPowerUp;
	
	
	
	public GeneradorDeMapa(FabricaDeEntidad FabricaEntidades, FabricaDePlataforma FabricaPlataformas, FabricaDePowerUp FabricaPowerUp) {	
		this.MiFabricaEntidad = FabricaEntidades;
		this.MiFabricaPlataforma = FabricaPlataformas;
		this.MiFabricaPowerUp = FabricaPowerUp;
	}
	
	
	public Mapa generadorMapa(String RutaArchivo) {
		Mapa mapa = new Mapa();
		BufferedReader LectorDeArchivo = null;
		try {
			LectorDeArchivo = new BufferedReader(new FileReader(RutaArchivo));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
        String LineaLeida;
        try {
			while ((LineaLeida = LectorDeArchivo.readLine()) != null) {
				String[] PartesDeLaLinea = LineaLeida.split(",");
			    int TipoEntidad = Integer.parseInt(PartesDeLaLinea[0]);
			    int posX = Integer.parseInt(PartesDeLaLinea[1]);
			    int posY = Integer.parseInt(PartesDeLaLinea[2]);
			    Plataforma plataformaDeMapa;
			    Enemigo enemigoDeMapa;
			    PowerUp powerUpSueltoEnMapa;
			    PersonajeJugable personajeJugableDeMapa;
			    
			    

			    if (TipoEntidad == 20) { 
			    	int TipoPowerUp = Integer.parseInt(PartesDeLaLinea[3]);
			    	switch(TipoPowerUp) {
			    	case 0:
			    		plataformaDeMapa = MiFabricaPlataforma.getBloqueDePregunta(posX, posY, null);
			    		mapa.AgregarPlataforma(plataformaDeMapa);
			    		break;
			    	case 1:
			    		Hongo hongo = MiFabricaPowerUp.getHongo(posX, posY);
			    		plataformaDeMapa = MiFabricaPlataforma.getBloqueDePregunta(posX, posY, hongo);
			    		mapa.AgregarPlataforma(plataformaDeMapa);
			    		break;
			    	case 2:
			    		FlorDeFuego flordefuego = MiFabricaPowerUp.getFlorDeFuego(posX, posY);
			    		plataformaDeMapa = MiFabricaPlataforma.getBloqueDePregunta(posX, posY, flordefuego);
			    		mapa.AgregarPlataforma(plataformaDeMapa);
			    		break;
			    	case 3:
			    		HongoDeVida hongodevida = MiFabricaPowerUp.getHongoDeVida(posX, posY);
			    		plataformaDeMapa = MiFabricaPlataforma.getBloqueDePregunta(posX, posY, hongodevida);
			    		mapa.AgregarPlataforma(plataformaDeMapa);
			    		break;
			    	case 4:
			    		Moneda Moneda = MiFabricaPowerUp.getMoneda(posX, posY);
			    		plataformaDeMapa = MiFabricaPlataforma.getBloqueDePregunta(posX, posY, Moneda);
			    		mapa.AgregarPlataforma(plataformaDeMapa);
			    		break;
			    	case 5: 
			    		Estrella Estrella = MiFabricaPowerUp.getEstrella(posX, posY);
			    		plataformaDeMapa = MiFabricaPlataforma.getBloqueDePregunta(posX, posY, Estrella);
			    		mapa.AgregarPlataforma(plataformaDeMapa);
			    		break;			    	
			    	}            	
			    	
			    } else {
			    	switch (TipoEntidad) {		    	
			    		case 1: 
			    			personajeJugableDeMapa = MiFabricaEntidad.getPersonajeJugable(posX, posY,3); 
			    			mapa.AgregarPersonajeJugable(personajeJugableDeMapa);
			    			break;
			    	    case 2:
			    	    	enemigoDeMapa = MiFabricaEntidad.getKoopaTroopa(posX, posY);
			    	    	mapa.AgregarEnemigo(enemigoDeMapa);
			    			break;
			    	    case 3:
			    	    	enemigoDeMapa = MiFabricaEntidad.getGoomba(posX, posY);
			    	    	mapa.AgregarEnemigo(enemigoDeMapa);
			    	    	break;
			    	    case 4:
			    	    	enemigoDeMapa = MiFabricaEntidad.getBuzzyBeetle(posX, posY);
			    	    	mapa.AgregarEnemigo(enemigoDeMapa);
			    	    	break;
			    	    case 5:
			    	    	enemigoDeMapa = MiFabricaEntidad.getLakitu(posX, posY);
			    	    	mapa.AgregarEnemigo(enemigoDeMapa);
			    	    	break;
			    	    case 6:
			    	    	enemigoDeMapa = MiFabricaEntidad.getSpiny(posX, posY);
			    	    	mapa.AgregarEnemigo(enemigoDeMapa);
			    	    	break;
			    	    case 7:
			    	    	plataformaDeMapa = MiFabricaPlataforma.getBloqueSolido(posX, posY);
			    	    	mapa.AgregarPlataforma(plataformaDeMapa);
			    	    	break;
			    	    case 8:
			    	    	plataformaDeMapa = MiFabricaPlataforma.getTuberia(posX, posY, null);
			    	    	mapa.AgregarPlataforma(plataformaDeMapa);
			    	    	break;
			    	    case 9:
			    	    	enemigoDeMapa = MiFabricaEntidad.getPiranhaPlant(posX, posY);
			    	    	mapa.AgregarEnemigo(enemigoDeMapa);
			    	    	plataformaDeMapa = MiFabricaPlataforma.getTuberia(posX, posY, enemigoDeMapa);
			    	    	mapa.AgregarPlataforma(plataformaDeMapa);
			    	    	break;
			    	    case 10:
			    	    	plataformaDeMapa = MiFabricaPlataforma.getLadrilloSolido(posX, posY);
			    	    	mapa.AgregarPlataforma(plataformaDeMapa);
			    	    	break;
			    	    case 11:
			    	    	plataformaDeMapa = MiFabricaPlataforma.getBandera(posX, posY);
			    	    	mapa.AgregarPlataforma(plataformaDeMapa);
			    	    	break;
			    	    case 12:
			    	    	plataformaDeMapa = MiFabricaPlataforma.getVacio(posX, posY);
			    	    	mapa.AgregarPlataforma(plataformaDeMapa);
			    	    	break;
			    	    case 13:
			    	    	powerUpSueltoEnMapa= MiFabricaPowerUp.getMoneda(posX, posY);
			    	    	mapa.AgregarPowerUp(powerUpSueltoEnMapa);
			    	    	break;
			    	    case 14:
			    	    	powerUpSueltoEnMapa = MiFabricaPowerUp.getHongo(posX, posY);
			    	    	mapa.AgregarPowerUp(powerUpSueltoEnMapa);
			    	    	break;
			    	    case 15:
			    	    	powerUpSueltoEnMapa = MiFabricaPowerUp.getFlorDeFuego(posX, posY);
			    	    	mapa.AgregarPowerUp(powerUpSueltoEnMapa);
			    	    	break;
			    	    case 16:
			    	    	powerUpSueltoEnMapa = MiFabricaPowerUp.getHongoDeVida(posX, posY);
			    	    	mapa.AgregarPowerUp(powerUpSueltoEnMapa);
			    	    	break;
			    	    case 17:
			    	    	powerUpSueltoEnMapa = MiFabricaPowerUp.getEstrella(posX, posY);
			    	    	mapa.AgregarPowerUp(powerUpSueltoEnMapa);
			    	    	break;					                
			            }
			        }
			    }
		} catch (NumberFormatException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
        try {
			LectorDeArchivo.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
        return mapa;
	}
	*/
}