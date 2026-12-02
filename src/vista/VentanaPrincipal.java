package vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.awt.Component;

import javax.swing.border.SoftBevelBorder;
import javax.swing.border.BevelBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.Cursor;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import javax.swing.JToggleButton;

public class VentanaPrincipal {

	private JFrame frame;
	private JTable tableAsig;
	private JTable tableTareas;
	private JPanel pHeader, pClases, pTareas;
	
	private static final Color LIGHT_BG = Color.WHITE;
	private static final Color LIGHT_FG = Color.BLACK;
	private static final Color DARK_BG = new Color(50, 50, 50);
	private static final Color DARK_FG = Color.white;



	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaPrincipal window = new VentanaPrincipal();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public VentanaPrincipal() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setResizable(false);
		frame.setBounds(100, 100, 933, 517);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		pHeader = new JPanel();
		pHeader.setBackground(new Color(255, 255, 255));
		pHeader.setBorder(new SoftBevelBorder(BevelBorder.LOWERED, null, null, null, null));
		pHeader.setBounds(0, 0, 917, 61);
		frame.getContentPane().add(pHeader);
		pHeader.setLayout(null);

		JLabel lblTitulo = new JLabel("GESTOR DE TAREAS");
		lblTitulo.setBackground(new Color(255, 255, 255));
		lblTitulo.setFont(new Font("Trebuchet MS", Font.BOLD, 20));
		lblTitulo.setBounds(60, 14, 252, 36);
		pHeader.add(lblTitulo);
		
		JLabel lblLogo = new JLabel("");
		lblLogo.setBounds(10, 0, 54, 60);
		pHeader.add(lblLogo);
		lblLogo.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
		lblLogo.setIcon(new ImageIcon("C:\\Users\\Anis\\eclipse-workspace\\Proyecto_final_gestor_de_tareas\\imagenes\\checklist (1).png"));
		
		ImageIcon iconoClaro = new ImageIcon("C:\\Users\\Anis\\eclipse-workspace\\Proyecto_final_gestor_de_tareas\\imagenes\\summer (2).png");
		JToggleButton btnTema = new JToggleButton("");
		btnTema.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				
				if (e.getStateChange() == ItemEvent.SELECTED) {
		            applyTheme(DARK_BG, DARK_FG);
		            btnTema.setIcon(iconoClaro);

		        } else {
		            applyTheme(LIGHT_BG, LIGHT_FG);
		    		btnTema.setIcon(new ImageIcon("C:\\Users\\Anis\\eclipse-workspace\\Proyecto_final_gestor_de_tareas\\imagenes\\dark (2).png"));

		        }
			}
		});
		
		
		btnTema.setForeground(new Color(255, 255, 255));
		btnTema.setBackground(new Color(255, 255, 255));
		btnTema.setIcon(new ImageIcon("C:\\Users\\Anis\\eclipse-workspace\\Proyecto_final_gestor_de_tareas\\imagenes\\dark (2).png"));
		btnTema.setBounds(836, 14, 49, 36);
		pHeader.add(btnTema);
		
		pClases = new JPanel();
		pClases.setBackground(new Color(255, 255, 255));
		pClases.setBorder(new SoftBevelBorder(BevelBorder.LOWERED, null, null, null, null));
		pClases.setBounds(0, 61, 247, 417);
		frame.getContentPane().add(pClases);
		pClases.setLayout(null);
		
		JLabel lblClases = new JLabel("CLASES");
		lblClases.setFont(new Font("Trebuchet MS", Font.BOLD, 16));
		lblClases.setBounds(10, 11, 184, 31);
		pClases.add(lblClases);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 53, 216, 23);
		pClases.add(scrollPane);
		
		tableAsig = new JTable();
		tableAsig.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Asignatura ", "Tareas"
			}
		));
		scrollPane.setViewportView(tableAsig);
		
		JButton btnAgregarClase = new JButton("Crear ");
		btnAgregarClase.setBounds(10, 100, 108, 23);
		pClases.add(btnAgregarClase);
		
		JButton btnEliminarClase = new JButton("Eliminar ");
		btnEliminarClase.setBounds(128, 100, 109, 23);
		pClases.add(btnEliminarClase);
		
		pTareas = new JPanel();
		pTareas.setBackground(new Color(255, 255, 255));
		pTareas.setBorder(new SoftBevelBorder(BevelBorder.LOWERED, null, null, null, null));
		pTareas.setBounds(247, 61, 670, 417);
		frame.getContentPane().add(pTareas);
		pTareas.setLayout(null);
		
		JLabel lblTareas = new JLabel("TAREAS");
		lblTareas.setFont(new Font("Trebuchet MS", Font.BOLD, 16));
		lblTareas.setBounds(10, 11, 243, 37);
		pTareas.add(lblTareas);
		
		JButton btnCrearTarea = new JButton("Crear Tarea");
		btnCrearTarea.setBounds(547, 20, 113, 23);
		pTareas.add(btnCrearTarea);
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(10, 54, 630, 23);
		pTareas.add(scrollPane_1);
		
		tableTareas = new JTable();
		tableTareas.setForeground(Color.WHITE);
		tableTareas.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Tarea", "Fecha", "Asignatura", ""
			}
		));
		scrollPane_1.setViewportView(tableTareas);
		
		tableAsig.setBorder(null);
		tableTareas.setBorder(null);
		tableAsig.setShowGrid(false);
		tableTareas.setShowGrid(false);
		
		
        applyTheme(LIGHT_BG, LIGHT_FG);

	}
	
	// Funciones
	 public void applyTheme(Color background, Color foreground) {
		 frame.getContentPane().setBackground(background);

		    pHeader.setBackground(background);
		    pClases.setBackground(background);
		    pTareas.setBackground(background);

		    cambiarComponentes(pHeader, background, foreground);
		    cambiarComponentes(pClases, background, foreground);
		    cambiarComponentes(pTareas, background, foreground);
		    
		    tableAsig.setBackground(background);
		    tableAsig.setForeground(foreground);

		    tableTareas.setBackground(background);
		    tableTareas.setForeground(foreground);
		    
		    tableAsig.getTableHeader().setBackground(background);
		    tableAsig.getTableHeader().setForeground(foreground);

		    tableTareas.getTableHeader().setBackground(background);
		    tableTareas.getTableHeader().setForeground(foreground);
		    
		    
		    tableAsig.setSelectionBackground(new Color(100, 100, 100));
		    tableAsig.setSelectionForeground(Color.WHITE);

		    tableTareas.setSelectionBackground(new Color(100, 100, 100));
		    tableTareas.setSelectionForeground(Color.WHITE);
		    
		    
	 }
	
	 private void cambiarComponentes(JPanel panel, Color fondo, Color texto) {

		    for (Component c : panel.getComponents()) {

		        c.setBackground(fondo);
		        c.setForeground(texto);

		    }
		}
}
