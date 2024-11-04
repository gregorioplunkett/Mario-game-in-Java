package Datos;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import Datos.Ranking.JugadorRanking;

public class Ranking {
	private String rutaDeRankingDeJugadores;
	private List<JugadorRanking> listaDeJugadores;
		
	public Ranking(String rutaArchivoDeJugadores) {
		rutaDeRankingDeJugadores = rutaArchivoDeJugadores;
		listaDeJugadores = new ArrayList<JugadorRanking>();
		leerRanking();	
	}
	
	public void agregarJugador(JugadorRanking personajeJugable) {
		 
		if(listaDeJugadores.size() <= 5) {
			listaDeJugadores.add(personajeJugable);	
			ordenarRanking();	
		}
		
		if(listaDeJugadores.size() > 5)
			eliminarJugador();
		
		guardarRanking();
	}
	
	private void guardarRanking() {
		
	    try (BufferedWriter writer = new BufferedWriter(new FileWriter(rutaDeRankingDeJugadores))) {
	        for (JugadorRanking jugador : listaDeJugadores) {
	            writer.write(jugador.getNombre() + "," + jugador.getPuntos());
	            writer.newLine();
	        }
	        
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
	
    public void eliminarJugador() {
    	listaDeJugadores.remove(listaDeJugadores.size() - 1);  	
    }
	
    public void leerRanking() {
    	 try(BufferedReader LectorDelRanking = new BufferedReader(new FileReader(rutaDeRankingDeJugadores))) {
             String lineaLeida;
             while ((lineaLeida = LectorDelRanking.readLine()) != null) {
               establecerLineaDeRanking(lineaLeida);
             }
             ordenarRanking();
         } catch (IOException e) {
             e.printStackTrace();
         }
    
    }
    
    private void establecerLineaDeRanking(String lineaLeida) {
    	  String[] PartesDeLaLinea = lineaLeida.split(",");
          String nombreJugador = PartesDeLaLinea[0];
          int puntosJugador = Integer.parseInt(PartesDeLaLinea[1]);
          JugadorRanking Jugador = new JugadorRanking(nombreJugador, puntosJugador);
          listaDeJugadores.add(Jugador);
    }
    
    private void ordenarRanking() {    	
    	listaDeJugadores.sort(Comparator.comparingInt(JugadorRanking::getPuntos).reversed());
    }
    
    public List<JugadorRanking> getListaJugadores() {
    	return listaDeJugadores;
    }
    
    public static class JugadorRanking {
        private String nombre;
        private int puntos;

        public JugadorRanking(String nombre, int puntos) {
            this.nombre = nombre;
            this.puntos = puntos;
        }

        public int getPuntos() {
            return puntos;
        }
        
        public String getNombre() {
        	return nombre;
        }
    }        	
}

