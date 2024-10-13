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
	
	
	public void Parser(String RutaArchivo) {
		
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
			    

			    if (TipoEntidad == 20) { 
			    	int TipoPowerUp = Integer.parseInt(PartesDeLaLinea[3]);
			    	switch(TipoPowerUp) {
			    	case 0:
			    		MiFabricaPlataforma.getBloqueDePregunta(posX, posY, null);
			    		break;
			    	case 1:
			    		Hongo hongo = MiFabricaPowerUp.getHongo(posX, posY);
			    		MiFabricaPlataforma.getBloqueDePregunta(posX, posY, hongo);
			    		break;
			    	case 2:
			    		FlorDeFuego flordefuego = MiFabricaPowerUp.getFlorDeFuego(posX, posY);
			    		MiFabricaPlataforma.getBloqueDePregunta(posX, posY, flordefuego);
			    		break;
			    	case 3:
			    		HongoDeVida hongodevida = MiFabricaPowerUp.getHongoDeVida(posX, posY);
			    		MiFabricaPlataforma.getBloqueDePregunta(posX, posY, hongodevida);
			    		break;
			    	case 4:
			    		Moneda Moneda = MiFabricaPowerUp.getMoneda(posX, posY);
			    		MiFabricaPlataforma.getBloqueDePregunta(posX, posY, Moneda);
			    		break;
			    	case 5: 
			    		Estrella Estrella = MiFabricaPowerUp.getEstrella(posX, posY);
			    		MiFabricaPlataforma.getBloqueDePregunta(posX, posY, Estrella);
			    		break;
			    	
			    	
			    	}            	
			    	
			    } else {
			    	switch (TipoEntidad) {
			    		case 1: 
			    			MiFabricaEntidad.getPersonajeJugable(posX, posY,3); 
			    			break;
			    	    case 2:
			    	    	MiFabricaEntidad.getKoopaTroopa(posX, posY);
			    			break;
			    	    case 3:
			    	    	MiFabricaEntidad.getGoomba(posX, posY);
			    	    	break;
			    	    case 4:
			    	    	MiFabricaEntidad.getBuzzyBeetle(posX, posY);
			    	    	break;
			    	    case 5:
			    	    	MiFabricaEntidad.getLakitu(posX, posY);
			    	    	break;
			    	    case 6:
			    	    	MiFabricaEntidad.getSpiny(posX, posY);
			    	    	break;
			    	    case 7:
			    	    	MiFabricaEntidad.getPiranhaPlant(posX, posY);
			    	    	break;
			    	    case 8:
			    	    	MiFabricaPlataforma.getBloqueSolido(posX, posY);
			    	    	break;
			    	    case 9:
			    	    	MiFabricaPlataforma.getTuberia(posX, posY, null);
			    	    	break;
			    	    case 10:
			    	    	PiranhaPlant piranhaplant = MiFabricaEntidad.getPiranhaPlant(posX, posY);
			    	    	MiFabricaPlataforma.getTuberia(posX, posY, piranhaplant);
			    	    	break;
			    	    case 11:
			    	    	MiFabricaPlataforma.getLadrilloSolido(posX, posY);
			    	    	break;
			    	    case 12:
			    	    	MiFabricaPlataforma.getBandera(posX, posY);
			    	    	break;
			    	    case 13:
			    	    	MiFabricaPlataforma.getVacio(posX, posY);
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
	}
	*/
}