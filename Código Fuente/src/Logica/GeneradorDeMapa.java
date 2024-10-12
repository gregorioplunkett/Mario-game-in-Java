package Logica;

import java.io.BufferedReader;
import java.io.FileReader;
import Fabricas.FabricaDeEntidad;
import Fabricas.FabricaDePlataforma;
import Fabricas.FabricaDePowerUp;

public class GeneradorDeMapa {
	
	private FabricaDeEntidad MiFabricaEntidad;
	private FabricaDePlataforma MiFabricaPlataforma;
	private FabricaDePowerUp MiFabricaPowerUp;
	
	
	
	public GeneradorDeMapa(FabricaDeEntidad FabricaEntidades, FabricaDePlataforma FabricaPlataformas, FabricaDePowerUp FabricaPowerUp) {	
		this.MiFabricaEntidad = FabricaEntidades;
		this.MiFabricaPlataforma = FabricaPlataformas;
		this.MiFabricaPowerUp = FabricaPowerUp;
	}
	
	
	public void Parser(String RutaArchivo) {
		
		BufferedReader LectorDeArchivo = new BufferedReader(new FileReader(RutaArchivo));
        String LineaLeida;
        while ((LineaLeida = LectorDeArchivo.readLine()) != null) {
        	String[] PartesDeLaLinea = LineaLeida.split(",");
            int TipoEntidad = Integer.parseInt(PartesDeLaLinea[0]);
            int posX = Integer.parseInt(PartesDeLaLinea[1]);
            int posY = Integer.parseInt(PartesDeLaLinea[2]);
            

            if (TipoEntidad > 200) { 
            	boolean TienePowerUp = Boolean.parseBoolean(PartesDeLaLinea[3]);
                //Faltaria Crear el bloque de preguntas con la fabrica pq es un caso especial
            } else {
            	switch (TipoEntidad) {
            		case 1: 
            			MiFabricaEntidad.getPersonajeJugable(posX, posY,3,0); 
            			break;
            	    case 2:
            			break;
            				
                        
                    }
                }
            }
        LectorDeArchivo.close();
	}
}