package Vista;
import Logica.Juego;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.RasterFormatException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import Datos.Ranking;
import Datos.Ranking.JugadorRanking;

public class PantallaDeRanking extends JPanel {
	private ControladorDeVistas ControladorDeVistasAsociado;
	private Image FondoDePantalla;
	private JButton Regresar;
	private JTable tablaRanking;
	private DefaultTableModel modeloTabla;
	
	  private JTextArea areaRanking;
	
	public PantallaDeRanking (ControladorDeVistas controladorDeVistasRecibido,Ranking ranking) {
		ControladorDeVistasAsociado = controladorDeVistasRecibido;
		setLayout(new BorderLayout());
		 
        JLabel titulo = new JLabel("Ranking Jugadores: ", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        add(titulo, BorderLayout.NORTH);
        
        areaRanking = new JTextArea();
     //   areaRanking.setEditable(false); 
        areaRanking.setFont(new Font("Arial", Font.PLAIN, 16));
        add(new JScrollPane(areaRanking), BorderLayout.CENTER); 
        
        
		 
		String[] columnas = {"Nombre", "Puntos"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaRanking = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaRanking);
        add(scrollPane, BorderLayout.CENTER);
		 
        cargarRanking(ranking);

		//agregar_imagen_Fondo();
        
		Regresar = new JButton("Regresar");
        Regresar.addActionListener(e -> ControladorDeVistasAsociado.mostrarPantallaDeInicio());
        add(Regresar, BorderLayout.SOUTH);
	}
    
	 private void cargarRanking(Ranking ranking) {
		 modeloTabla.setRowCount(0); 
		 areaRanking.setText("");
		 List<JugadorRanking> listaJugadores = ranking.getListaJugadores();

		 for (int i = 0; i < listaJugadores.size(); i++) {
			 JugadorRanking jugador = listaJugadores.get(i);
		        		 
			 areaRanking.append((i + 1) + "# " + jugador.getNombre() + " - " + jugador.getPuntos() + " puntos");

			modeloTabla.addRow(new Object[]{jugador.getNombre(), jugador.getPuntos()});
		 }
	 }
}
