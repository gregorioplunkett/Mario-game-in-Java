package Vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;

import Datos.Ranking;
import Datos.Ranking.JugadorRanking;
import Fuente.ManagerFuente;

public class PantallaDeRanking extends JPanel {
	private ControladorDeVistas controladorDeVistasAsociado;
	private JButton regresar;
	private JTable tablaRanking;
	private DefaultTableModel modeloTabla;
	private Image imagenFondo; 
	private ManagerFuente managerFuente;
	
	public PantallaDeRanking (ControladorDeVistas controladorDeVistasRecibido,Ranking ranking) {
		controladorDeVistasAsociado = controladorDeVistasRecibido;	
		managerFuente = new ManagerFuente();
		
		cargarImagenFondo();
		setLayout(new BorderLayout());
	 
        JLabel titulo = new JLabel("RANKING JUGADORES ", SwingConstants.CENTER);
        //titulo.setFont(new Font("Snap ITC", Font.BOLD, 32));
        titulo.setFont(managerFuente.getFont(30));
        titulo.setForeground(Color.WHITE);
        add(titulo, BorderLayout.NORTH);        
        configurarTabla(ranking);
	        
		regresar = new JButton("Regresar");
        regresar.addActionListener(e -> controladorDeVistasAsociado.mostrarPantallaDeInicio());
        regresar.setBackground(new Color(50, 120, 220));  
        regresar.setForeground(Color.BLUE);              
        regresar.setOpaque(true);   
        regresar.setFont(managerFuente.getFont(14));
        
        regresar.setBorder(BorderFactory.createRaisedBevelBorder());
        add(regresar, BorderLayout.SOUTH);       
	}
    
	 private void configurarTabla(Ranking ranking) {
	        // Crear el modelo de la tabla y asignar columnas
	        String[] columnas = {"Posición", "Nombre", "Puntos"};
	        modeloTabla = new DefaultTableModel(columnas, 0) {
	            public boolean isCellEditable(int row, int column) {
	                return false;  // Hacer todas las celdas no editables
	            }
	        };
	        
	        // Crear la tabla con el modelo
	        tablaRanking = new JTable(modeloTabla);
	        tablaRanking.getTableHeader().setReorderingAllowed(false);
	        tablaRanking.setFont(managerFuente.getFont(16));
	        tablaRanking.setRowHeight(30);
	        tablaRanking.setShowGrid(false);
	        tablaRanking.setSelectionBackground(new Color(184, 207, 229));
	        
	        // Establecer anchos fijos para las columnas
	        TableColumnModel columnModel = tablaRanking.getColumnModel();

	        // Establecer ancho para cada columna
	        columnModel.getColumn(0).setPreferredWidth(100);  // Posición
	        columnModel.getColumn(1).setPreferredWidth(200);  // Nombre
	        columnModel.getColumn(2).setPreferredWidth(100);  // Puntos

	        // Opcional: Deshabilitar el redimensionamiento de columnas
	        columnModel.getColumn(0).setResizable(false);
	        columnModel.getColumn(1).setResizable(false);
	        columnModel.getColumn(2).setResizable(false);
	        
	        // Personalizar el encabezado de la tabla
	        JTableHeader encabezado = tablaRanking.getTableHeader();
	        encabezado.setFont(managerFuente.getFont(18));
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

	 protected void paintComponent(Graphics g) {
	      super.paintComponent(g);

	        // Dibujar la imagen de fondo que cubre todo el panel
	        if (imagenFondo != null) {
	            g.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), this);
	        }
	    }
	}
