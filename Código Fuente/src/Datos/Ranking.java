package Datos;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import Entidades.*;
public class Ranking {
	private String rutaDeRankingDeJugadores;
	private List<JugadorRanking> listaDeJugadores;
	
	public Ranking(String rutaArchivoDeJugadores) {
		this.rutaDeRankingDeJugadores = rutaArchivoDeJugadores;
		this.listaDeJugadores = new ArrayList();
		LeerRanking(); //tenes que cargar el ranking
		
	}
	
	public void AgregarJugador(JugadorRanking Personajejugable) {
		listaDeJugadores.add(Personajejugable);
		
		OrdenarRanking();
		
		if(listaDeJugadores.size()>10) {
			EliminarJugador();
		}
		
	}
	
    public void EliminarJugador() {
    	listaDeJugadores.remove(listaDeJugadores.size()-1);  	
    }
	
    public void LeerRanking() {
    	 try (BufferedReader LectorDelRanking = new BufferedReader(new FileReader(rutaDeRankingDeJugadores))) {
             String LineaLeida;
             while ((LineaLeida = LectorDelRanking.readLine()) != null) {
                 String[] PartesDeLaLinea = LineaLeida.split(",");
                 String nombreJugador = PartesDeLaLinea[0];
                 int puntosJugador = Integer.parseInt(PartesDeLaLinea[1]);
                 JugadorRanking Jugador = new JugadorRanking(nombreJugador, puntosJugador);
                 listaDeJugadores.add(Jugador);
             }
             OrdenarRanking();
         } catch (IOException e) {
             e.printStackTrace();
         }
    
    }
    
    public void OrdenarRanking() {    	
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

