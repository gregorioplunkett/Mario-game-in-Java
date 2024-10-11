package Logica;

import java.io.BufferedReader;
import java.io.FileReader;

public class GeneradorDeMapa {
	private FabricaDeEntidad MiFabricaEntidad;
	private FabricaDePlataforma MiFabricaPlataforma;
	
	public GeneradorDeMapa(FabricaDeEntidad FabricaEntidades, FabricaDePlataforma FabricaPlataformas) {	
		this.MiFabricaEntidad = FabricaEntidades;
		this.MiFabricaPlataforma = FabricaPlataformas;
	}
	
	
	public void Parser(String RutaArchivo) {
		BufferedReader LectorDeArchivo = new BufferedReader(new FileReader(RutaDelArchivo));
        String LineaLeida;
        while ((LineaLeida = LectorDeArchivo.readLine()) != null) {
        	if (ContadorEntidades >= EntidadesMaximas) {
        		System.out.println("Límite de entidades alcanzado, se ignorarán las siguientes.");
                break; 
            }
        	String[] PartesDeLaLinea = LineaLeida.split(",");
            int TipoEntidad = Integer.parseInt(PartesDeLaLinea[0]);
            int posX = Integer.parseInt(PartesDeLaLinea[1]);
            int posY = Integer.parseInt(PartesDeLaLinea[2]);

            if (TipoEntidad > 150) { 
            	boolean TienePowerUp = Boolean.parseBoolean(PartesDeLaLinea[3]);
                //Faltaria Crear el bloque de preguntas con la fabrica pq es un caso especial
            } else {
            	switch (TipoEntidad) {
            		case 1: //ejemplo mario
            			MiFabricaEntidad.crearMario(posX, posY);
            			break;
            	    case 2:
            				
            				break;
            				//Faltaria Agregar todos los casos y crearlos
                        
                    }
                }
            }

	}
}