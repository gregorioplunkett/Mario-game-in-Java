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
	private FabricaDeEntidad MiFabricaEntidad;
	private FabricaDePlataforma MiFabricaPlataforma;
	private FabricaDePowerUp MiFabricaPowerUp;
	
		
	public GeneradorDeMapa(FabricaDeEntidad FabricaEntidades, FabricaDePlataforma FabricaPlataformas, FabricaDePowerUp FabricaPowerUp) {	
		MiFabricaEntidad = FabricaEntidades;
		MiFabricaPlataforma = FabricaPlataformas;
		MiFabricaPowerUp = FabricaPowerUp; 
	}
		
	public void generadorMapa(String RutaArchivo,Mapa mapa) { 

		try (BufferedReader LectorDeArchivo = new BufferedReader(new FileReader(RutaArchivo))){ 
	        String LineaLeida;
				while ((LineaLeida = LectorDeArchivo.readLine()) != null) {
						String[] PartesDeLaLinea = LineaLeida.split(",");
					    int TipoEntidad = Integer.parseInt(PartesDeLaLinea[0].trim());
					    int posX = Integer.parseInt(PartesDeLaLinea[1].trim());
					    int posY = Integer.parseInt(PartesDeLaLinea[2].trim());
					    int tieneOnoElementoEspecial = Integer.parseInt(PartesDeLaLinea[3].trim());
					    AgregarElementosLeidosAlMapa(mapa,TipoEntidad,posX,posY,tieneOnoElementoEspecial);
				}
				
        } catch (NumberFormatException | IOException e) {
            e.printStackTrace(); 
        } 	 

	}
	
	public void AgregarElementosLeidosAlMapa(Mapa mapa,int TipoEntidad, int posX, int posY, int TipoPowerUp) {
	    Plataforma plataformaDeMapa;
	    Enemigo enemigoDeMapa;
	    PowerUp powerUpSueltoEnMapa;
	    PersonajeJugable personajeJugableDeMapa;
	    PiranhaPlant piranhaDeTuberia;
	    
	    if (TipoEntidad == 20) { 
	    	switch(TipoPowerUp) {
			    	case 0:
			    		plataformaDeMapa = MiFabricaPlataforma.getBloqueDePregunta(posX, posY, null);
			    		mapa.AgregarPlataforma(MiFabricaPlataforma.getBloqueDePregunta(posX, posY, null));
			    		break;
			    	case 1:
			    		Hongo hongo = MiFabricaPowerUp.getHongo(posX, posY-1000);
			    		mapa.AgregarPowerUp(hongo);
			    		plataformaDeMapa = MiFabricaPlataforma.getBloqueDePregunta(posX, posY, hongo);
			    		mapa.AgregarPlataforma(plataformaDeMapa);
			    		break;
			    	case 2:
			    		FlorDeFuego flordefuego = MiFabricaPowerUp.getFlorDeFuego(posX, posY-1000);
			    		mapa.AgregarPowerUp(flordefuego);
			    		plataformaDeMapa = MiFabricaPlataforma.getBloqueDePregunta(posX, posY, flordefuego);
			    		mapa.AgregarPlataforma(plataformaDeMapa);
			    		break;
			    	case 3:
			    		HongoDeVida hongodevida = MiFabricaPowerUp.getHongoDeVida(posX, posY-1000);
			    		mapa.AgregarPowerUp(hongodevida);
			    		plataformaDeMapa = MiFabricaPlataforma.getBloqueDePregunta(posX, posY, hongodevida);
			    		mapa.AgregarPlataforma(plataformaDeMapa);
			    		break;
			    	case 4:
			    		Moneda Moneda = MiFabricaPowerUp.getMoneda(posX, posY-1000);
			    		mapa.AgregarPowerUp(Moneda);
			    		plataformaDeMapa = MiFabricaPlataforma.getBloqueDePregunta(posX, posY, Moneda);
			    		mapa.AgregarPlataforma(plataformaDeMapa);
			    		break;
			    	case 5: 
			    		Estrella Estrella = MiFabricaPowerUp.getEstrella(posX, posY-1000);
			    		mapa.AgregarPowerUp(Estrella);
			    		plataformaDeMapa = MiFabricaPlataforma.getBloqueDePregunta(posX, posY, Estrella);
			    		mapa.AgregarPlataforma(plataformaDeMapa);
			    		break;			    	
	    	}            	
	    	
	    } else {
	    	switch (TipoEntidad) {		    	
		    		case 1: {
		    			personajeJugableDeMapa = MiFabricaEntidad.getPersonajeJugable(posX, posY,3); 
		    			ControladorDeColisionesParaPersonajeJugable controladorColisionesParaAsignar = new ControladorDeColisionesParaPersonajeJugable(mapa);
		    			personajeJugableDeMapa.getControladorDeMovimientoPersonaje().setControladorDeColisiones(controladorColisionesParaAsignar);
		    			mapa.AgregarPersonajeJugable(personajeJugableDeMapa);
		    			break;
		    		}
		    	    case 2: {
		    	    	enemigoDeMapa = MiFabricaEntidad.getKoopaTroopa(posX, posY);
		    	    	ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(mapa,enemigoDeMapa);
		    	    	enemigoDeMapa.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorColisionesParaAsignar);
		    	    	mapa.AgregarEnemigo(enemigoDeMapa);
		    			break;
		    	    }
		    	    case 3:{
		    	    	enemigoDeMapa = MiFabricaEntidad.getGoomba(posX, posY);
		    	    	ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(mapa,enemigoDeMapa);
		    	    	enemigoDeMapa.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorColisionesParaAsignar);
		    	    	mapa.AgregarEnemigo(enemigoDeMapa);
		    	    	break;
		    	    }
		    	    case 4:{
		    	    	enemigoDeMapa = MiFabricaEntidad.getBuzzyBeetle(posX, posY);
		    	    	ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(mapa,enemigoDeMapa);
		    	    	enemigoDeMapa.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorColisionesParaAsignar);
		    	    	mapa.AgregarEnemigo(enemigoDeMapa);
		    	    	break;
		    	    }
		    	    case 5:{
		    	    	Lakitu lakituCreado = MiFabricaEntidad.getLakitu(posX, posY);
		    	    	ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(mapa,lakituCreado);
		    	    	lakituCreado.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorColisionesParaAsignar);
		    	    	//CAMBIAR LUEGO
		    	    	lakituCreado.setAdaptadorMapa(new AdaptadorMapaEnemigos(mapa,lakituCreado));
		    	    	mapa.AgregarEnemigo(lakituCreado);
		    	    	break;
		    	    }
		    	    case 6:{
		    	    	enemigoDeMapa = MiFabricaEntidad.getSpiny(posX, posY);
		    	    	ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(mapa,enemigoDeMapa);
		    	    	enemigoDeMapa.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorColisionesParaAsignar);
		    	    	mapa.AgregarEnemigo(enemigoDeMapa);
		    	    	break;
		    	    }
		    	    case 7:{
		    	    	plataformaDeMapa = MiFabricaPlataforma.getBloqueSolido(posX, posY);
		    	    	mapa.AgregarPlataforma(MiFabricaPlataforma.getBloqueSolido(posX, posY));
		    	    	break;
		    	    }
		    	    case 8:{
		    	    	//plataformaDeMapa = MiFabricaPlataforma.getTuberia(posX, posY, null);
		    	    	mapa.AgregarPlataforma(MiFabricaPlataforma.getTuberia(posX, posY, null));
		    	    	break;
		    	    }
		    	    case 9:{
		    	    	piranhaDeTuberia = MiFabricaEntidad.getPiranhaPlant(posX, posY);
		    	    	plataformaDeMapa = MiFabricaPlataforma.getTuberia(posX, posY,piranhaDeTuberia);
		    	    	ControladorDeColisionesParaEnemigo controladorColisionesParaAsignar = new ControladorDeColisionesParaEnemigo(mapa,piranhaDeTuberia);
		    	    	piranhaDeTuberia.getControladorDeMovimientoEnemigo().setControladorDeColisiones(controladorColisionesParaAsignar);
		    	    	mapa.AgregarEnemigo(piranhaDeTuberia);
		    	        //	System.out.println("Se creo una pirania --------------------" + piranhaDeTuberia);
		    	    	//plataformaDeMapa = MiFabricaPlataforma.getTuberia(posX, posY,piranhaDeTuberia);
		    	    	mapa.AgregarPlataforma(plataformaDeMapa);
		    	    	break;
		    	    }
		    	    case 10:{	    	
		    	    	//plataformaDeMapa = MiFabricaPlataforma.getLadrilloSolido(posX, posY);
		    	    	mapa.AgregarPlataforma(MiFabricaPlataforma.getLadrilloSolido(posX, posY));
		    	    	break;
		    	    }
		    	    case 11:{
		    	    	plataformaDeMapa = MiFabricaPlataforma.getBandera(posX, posY);
		    	    	mapa.AgregarPlataforma(plataformaDeMapa);
		    	    	break;
		    	    }
		    	    case 12:{

		    	    	Vacio vacio = MiFabricaPlataforma.getVacio(posX, posY);
		    	    //	mapa.AgregarPlataforma(plataformaDeMapa);
		    	  //  	mapa.AgregarPlataforma(plataformaDeMapa);
		    	    	mapa.AgregarVacio(vacio);
		    	    	break;
		    	    }
		    	    case 13:{
		    	    	powerUpSueltoEnMapa= MiFabricaPowerUp.getMoneda(posX, posY);
		    	    	mapa.AgregarPowerUp(powerUpSueltoEnMapa);
		    	    	break;
		    	    }
		    	    case 14:{
		    	    	powerUpSueltoEnMapa = MiFabricaPowerUp.getHongo(posX, posY);
		    	    	mapa.AgregarPowerUp(powerUpSueltoEnMapa);
		    	    	break;
		    	    }
		    	    case 15:{
		    	    	powerUpSueltoEnMapa = MiFabricaPowerUp.getFlorDeFuego(posX, posY);
		    	    	mapa.AgregarPowerUp(powerUpSueltoEnMapa);
		    	    	break;
		    	    }
		    	    case 16:{
		    	    	powerUpSueltoEnMapa = MiFabricaPowerUp.getHongoDeVida(posX, posY);
		    	    	mapa.AgregarPowerUp(powerUpSueltoEnMapa);
		    	    	break;
		    	    }
		    	    case 17:{
		    	    	powerUpSueltoEnMapa = MiFabricaPowerUp.getEstrella(posX, posY); 
		    	    	mapa.AgregarPowerUp(powerUpSueltoEnMapa);
		    	    	break;
		    	    }
		    	    case 18:{
		    	    	//plataformaDeMapa = MiFabricaPlataforma.getBloquePiso(posX, posY);
		    	    	mapa.AgregarPiso(MiFabricaPlataforma.getBloquePiso(posX, posY));
		    	    	break;
		    	    }
//		    	    case 19:{
//		    	    	plataformaDeMapa = MiFabricaPlataforma.getBloqueEscalera(posX, posY);
//		    	    	mapa.AgregarPlataforma(plataformaDeMapa);
//		    	    	break;		
		    	   	}		    	    
	            }
	        }
	}		