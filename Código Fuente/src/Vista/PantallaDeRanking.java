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
	private JButton regresarAlMenuPrincipal;
	private JTable tablaRanking;
	private DefaultTableModel modeloTabla;
	private Image imagenFondo; 
	private ManagerFuente managerFuente;
	
	public PantallaDeRanking (ControladorDeVistas controladorDeVistasRecibido,Ranking ranking) {
		controladorDeVistasAsociado = controladorDeVistasRecibido;	
		managerFuente = new ManagerFuente();
		cargarImagenFondo();  
        configurarTabla(ranking);
        configurarBotonVolverAlMenuPrincipal();
	}
    
	 private void cargarImagenFondo() {
		ImageIcon iconoImagen = new ImageIcon(getClass().getClassLoader().getResource("Imagenes/fondomarioranking4.jpg"));
		imagenFondo = iconoImagen.getImage().getScaledInstance(1500, 700, Image.SCALE_SMOOTH);
		setLayout(new BorderLayout());
        JLabel titulo = new JLabel("RANKING JUGADORES ", SwingConstants.CENTER);
        titulo.setFont(managerFuente.getFont(30));
        titulo.setForeground(Color.WHITE);
        add(titulo, BorderLayout.NORTH);      
	 }
	
	 private void configurarTabla(Ranking ranking) {
		 setearTablaDeRanking();   
	     setearColumnasDeLaTabla();
	     setearEncabezadoDeLaTabla();   
	     setearScrollPane();
	     cargarRanking(ranking);
	  }

	 private void setearTablaDeRanking() {
		 String[] columnas = {"Posición", "Nombre", "Puntos"};
	        modeloTabla = new DefaultTableModel(columnas, 0) {
	            public boolean isCellEditable(int row, int column) {
	                return false;
	            }
	        };
	        
	        tablaRanking = new JTable(modeloTabla);
	        tablaRanking.getTableHeader().setReorderingAllowed(false);
	        tablaRanking.setFont(managerFuente.getFont(16));
	        tablaRanking.setRowHeight(30);
	        tablaRanking.setShowGrid(false);
	        tablaRanking.setSelectionBackground(new Color(184, 207, 229));
	 }
	 
	 private void setearColumnasDeLaTabla() {
		TableColumnModel columnModel = tablaRanking.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(100);
        columnModel.getColumn(1).setPreferredWidth(200);
        columnModel.getColumn(2).setPreferredWidth(100); 
        columnModel.getColumn(0).setResizable(false);
        columnModel.getColumn(1).setResizable(false);
        columnModel.getColumn(2).setResizable(false);
	 }
	 
	 private void setearEncabezadoDeLaTabla() {
	        JTableHeader encabezado = tablaRanking.getTableHeader();
	        encabezado.setFont(managerFuente.getFont(18));
	        encabezado.setForeground(Color.WHITE);
	        encabezado.setBackground(new Color(0, 51, 102));
	        encabezado.setPreferredSize(new Dimension(encabezado.getWidth(), 35));
	 }
	 
	 private void setearScrollPane() {
		   JScrollPane scrollPane = new JScrollPane(tablaRanking);
	        scrollPane.setBorder(BorderFactory.createEmptyBorder());
	        add(scrollPane, BorderLayout.CENTER);
	 }
	 
	 private void cargarRanking(Ranking ranking) {
		modeloTabla.setRowCount(0); 
	    List<JugadorRanking> listaJugadores = ranking.getListaJugadores();
        for (int i = 0; i < listaJugadores.size(); i++) {
            JugadorRanking jugador = listaJugadores.get(i);
            modeloTabla.addRow(new Object[]{(i + 1) + "°", jugador.getNombre(), jugador.getPuntos()});
        }
	 }
	 
	private void configurarBotonVolverAlMenuPrincipal() {
		regresarAlMenuPrincipal = new JButton("Regresar al menu principal");
		regresarAlMenuPrincipal.addActionListener(e -> controladorDeVistasAsociado.mostrarPantallaDeInicio());
		regresarAlMenuPrincipal.setBackground(Color.RED);  
		regresarAlMenuPrincipal.setForeground(Color.WHITE);              
		regresarAlMenuPrincipal.setOpaque(true);   
		regresarAlMenuPrincipal.setFont(managerFuente.getFont(14));
		regresarAlMenuPrincipal.setBorder(BorderFactory.createRaisedBevelBorder());
        add(regresarAlMenuPrincipal, BorderLayout.SOUTH);    
	}
	
	

	 protected void paintComponent(Graphics g) {
	      super.paintComponent(g);
	        if (imagenFondo != null) {
	            g.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), this);
	        	}
	    	}
		}
