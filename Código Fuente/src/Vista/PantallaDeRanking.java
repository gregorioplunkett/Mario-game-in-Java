package Vista;
import Logica.Juego;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.RasterFormatException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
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
import javax.swing.table.JTableHeader;

import Datos.Ranking;
import Datos.Ranking.JugadorRanking;

public class PantallaDeRanking extends JPanel {
	private ControladorDeVistas ControladorDeVistasAsociado;
	private JButton Regresar;
	private JTable tablaRanking;
	private DefaultTableModel modeloTabla;
	private Image imagenFondo; 
	
	
	public PantallaDeRanking (ControladorDeVistas controladorDeVistasRecibido,Ranking ranking) {
		ControladorDeVistasAsociado = controladorDeVistasRecibido;
		
		cargarImagenFondo();
		setLayout(new BorderLayout());
		
		

		 
        JLabel titulo = new JLabel("RANKING JUGADORES ", SwingConstants.CENTER);
        titulo.setFont(new Font("Press Start", Font.BOLD, 32));
        titulo.setForeground(Color.WHITE);
        add(titulo, BorderLayout.NORTH);
        
        configurarTabla(ranking);
	        
		Regresar = new JButton("Regresar");
        Regresar.addActionListener(e -> ControladorDeVistasAsociado.mostrarPantallaDeInicio());
        add(Regresar, BorderLayout.SOUTH);
        

	}
    
	 private void configurarTabla(Ranking ranking) {
	        // Crear el modelo de la tabla y asignar columnas
	        String[] columnas = {"Posición", "Nombre", "Puntos"};
	        modeloTabla = new DefaultTableModel(columnas, 0) {
	            @Override
	            public boolean isCellEditable(int row, int column) {
	                return false;  // Hacer todas las celdas no editables
	            }
	        };

	        // Crear la tabla con el modelo
	        tablaRanking = new JTable(modeloTabla);
	        tablaRanking.setFont(new Font("Press Start", Font.PLAIN, 18));
	        tablaRanking.setRowHeight(30);
	        tablaRanking.setShowGrid(false);
	        tablaRanking.setSelectionBackground(new Color(184, 207, 229));
	        
	        
	        // Personalizar el encabezado de la tabla
	        JTableHeader encabezado = tablaRanking.getTableHeader();
	        encabezado.setFont(new Font("Press Start", Font.BOLD, 20));
	        encabezado.setForeground(Color.WHITE);
	        encabezado.setBackground(new Color(0, 51, 102));  // Color oscuro para el encabezado
	        encabezado.setPreferredSize(new Dimension(encabezado.getWidth(), 35));

	        // Colocar la tabla en un JScrollPane y añadir al panel
	        JScrollPane scrollPane = new JScrollPane(tablaRanking);
	        scrollPane.setBorder(BorderFactory.createEmptyBorder());
	        add(scrollPane, BorderLayout.CENTER);

	        // Cargar datos en la tabla
	        cargarRanking(ranking);
	    }
	
	 private void cargarRanking(Ranking ranking) {
		 modeloTabla.setRowCount(0);  // Limpiar la tabla antes de cargar los datos
	        List<JugadorRanking> listaJugadores = ranking.getListaJugadores();

	        for (int i = 0; i < listaJugadores.size(); i++) {
	            JugadorRanking jugador = listaJugadores.get(i);
	            modeloTabla.addRow(new Object[]{(i + 1) + "°", jugador.getNombre(), jugador.getPuntos()});
	        }
	 }
	 
	 private void cargarImagenFondo() {
	        // Cargar la imagen de fondo
	        ImageIcon iconoImagen = new ImageIcon(getClass().getClassLoader().getResource("Imagenes/fondomarioranking4.jpg"));
	        imagenFondo = iconoImagen.getImage().getScaledInstance(1500, 700, Image.SCALE_SMOOTH);
	    }

	    @Override
	 protected void paintComponent(Graphics g) {
	      super.paintComponent(g);

	        // Dibujar la imagen de fondo que cubre todo el panel
	        if (imagenFondo != null) {
	            g.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), this);
	        }
	    }
	}
