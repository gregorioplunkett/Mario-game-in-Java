package Datos;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import Entidades.*;
public class Ranking {
	private String rutaDeRankingDeJugadores;
	
	public Ranking(String rutaArchivoDeJugadores) {
		rutaDeRankingDeJugadores = rutaArchivoDeJugadores;
	}
	
	public void AgregarJugador(PersonajeJugable personajejugable) {
		String nombre = personajejugable.getNombreJugador();
		int puntosdelPersonajeJugable = personajejugable.getPuntos();
		
	}
	
    public void EliminarJugador() {
    	
    }
	
    public void LeerRanking() {
    
    }
    
    public void OrdenarRanking() {    	
    
    }
        	
}
