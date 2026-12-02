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
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Dimension;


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
		frame.setBounds(100, 100, 1016, 589);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		pHeader = new JPanel() {
		    @Override
		    protected void paintComponent(Graphics g) {
		        Graphics2D g2 = (Graphics2D) g.create();
		        g2.setPaint(new GradientPaint(
		            0, 0, new Color(8, 35, 95),
		            getWidth(), 0, new Color(25, 120, 225)
		        ));
		        g2.fillRect(0, 0, getWidth(), getHeight());
		        g2.dispose();
		        
		    }
		    
		};
		
		pHeader.setBackground(new Color(255, 255, 255));
		pHeader.setBounds(0, 0, 1000, 130);
		frame.getContentPane().add(pHeader);
		pHeader.setLayout(null);

		JLabel lblTitulo = new JLabel("<html><font color='white'>GESTOR DE TAREAS</font></html>");
		lblTitulo.setBackground(new Color(255, 255, 255));
		lblTitulo.setFont(new Font("Trebuchet MS", Font.BOLD, 30));
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setBounds(145, 25, 650, 55);
		pHeader.add(lblTitulo);
		
		JLabel lblSubtitulo = new JLabel("<html><font color='white'>Organiza • Administra • Cumple tus tareas</font></html>");
		lblSubtitulo.setFont(new Font("Trebuchet MS", Font.ITALIC, 20));
		lblSubtitulo.setForeground(Color.WHITE);
		lblSubtitulo.setBounds(145, 80, 650, 30);
		pHeader.add(lblSubtitulo);
		
		lblTitulo.setForeground(Color.WHITE);
		
		JLabel lblLogo = new JLabel("");
		ImageIcon iconoLogo = new ImageIcon("imagenes/logo.png");
		lblLogo.setIcon(new ImageIcon(iconoLogo.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH)));
		lblLogo.setBounds(25, 32, 70, 70);
		pHeader.add(lblLogo);
		
		JPanel lineaLogo = new JPanel();
		lineaLogo.setBounds(115, 25, 2, 80);
		lineaLogo.setBackground(new Color(255, 255, 255, 180));
		pHeader.add(lineaLogo);
	
		
		lblLogo.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
		
		JToggleButton btnTema = new JToggleButton("");
		
		btnTema.setIcon(new ImageIcon(
			    new ImageIcon("imagenes/dark (2).png").getImage()
			    .getScaledInstance(30, 30, Image.SCALE_SMOOTH)
			));
		
		ImageIcon iconoClaro = new ImageIcon("imagenes/summer (2).png");
		btnTema.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				
				if (e.getStateChange() == ItemEvent.SELECTED) {
		            applyTheme(DARK_BG, DARK_FG);
		            btnTema.setIcon(new ImageIcon(
		            	    iconoClaro.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH)
		            	));

		        } else {
		        	
		        	applyTheme(LIGHT_BG, LIGHT_FG);
		            
		            btnTema.setIcon(new ImageIcon(
		            	    new ImageIcon("imagenes/dark (2).png").getImage()
		            	    .getScaledInstance(30, 30, Image.SCALE_SMOOTH)
		            	));

		        }
			}
		});
		
		
		btnTema.setForeground(new Color(255, 255, 255));
		btnTema.setOpaque(false);
		btnTema.setContentAreaFilled(false);
		btnTema.setBorderPainted(false);
		btnTema.setFocusPainted(false);
		btnTema.setBounds(885, 45, 40, 40);
		pHeader.add(btnTema);
		
		pClases = new JPanel();
		pClases.setBackground(new Color(255, 255, 255));
		pClases.setBorder(new LineBorder(new Color(210, 220, 235), 1, true));
		pClases.setBounds(10, 140, 247, 395);
		frame.getContentPane().add(pClases);
		pClases.setLayout(null);
		
		JLabel lblClases = new JLabel("CLASES");
		ImageIcon iconoClases = new ImageIcon("imagenes/clases.png");
		lblClases.setIcon(new ImageIcon(
		    iconoClases.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH)
		));
		
		lblClases.setFont(new Font("Trebuchet MS", Font.BOLD, 16));
		lblClases.setForeground(new Color(25, 85, 160));
		lblClases.setFont(new Font("Trebuchet MS", Font.BOLD, 20));
		lblClases.setBounds(10, 11, 184, 31);
		pClases.add(lblClases);
	
		
		JButton btnAsignatura = new JButton("Asignatura");
		btnAsignatura.setIcon(new ImageIcon(new ImageIcon("imagenes/asignatura.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
		btnAsignatura.setBackground(new Color(25, 85, 160));
		btnAsignatura.setForeground(Color.WHITE);
		btnAsignatura.setFont(new Font("Arial", Font.BOLD, 12));
		btnAsignatura.setFocusPainted(false);
		btnAsignatura.setBorderPainted(false);
		btnAsignatura.setOpaque(true);
		btnAsignatura.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnAsignatura.setBounds(10, 53, 108, 30);
		btnAsignatura.setMargin(new java.awt.Insets(0, 4, 0, 4));
		btnAsignatura.setIconTextGap(4);
		pClases.add(btnAsignatura);

		JButton btnTareasClase = new JButton("Tareas");
		btnTareasClase.setIcon(new ImageIcon(new ImageIcon("imagenes/listing.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
		btnTareasClase.setBackground(new Color(25, 85, 160));
		btnTareasClase.setForeground(Color.WHITE);
		btnTareasClase.setFont(new Font("Arial", Font.BOLD, 12));
		btnTareasClase.setFocusPainted(false);
		btnTareasClase.setBorderPainted(false);
		btnTareasClase.setOpaque(true);
		btnTareasClase.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnTareasClase.setBounds(128, 53, 109, 30);
		pClases.add(btnTareasClase);
	
		
		JButton btnAgregarClase = new JButton("Crear ");
		ImageIcon iconoAsignatura = new ImageIcon("imagenes/crear.png");

		btnAgregarClase.setIcon(new ImageIcon(
		    iconoAsignatura.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)
		));
		
		btnAgregarClase.setBackground(new Color(25, 85, 160));
		btnAgregarClase.setForeground(Color.WHITE);
		btnAgregarClase.setFont(new Font("Arial", Font.BOLD, 12));
		btnAgregarClase.setFocusPainted(false);
		btnAgregarClase.setBorderPainted(false);
		btnAgregarClase.setOpaque(true);
		btnAgregarClase.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		
		btnAgregarClase.setBounds(10, 100, 108, 23);
		pClases.add(btnAgregarClase);
		
		JButton btnEliminarClase = new JButton("Eliminar ");
		ImageIcon iconoEliminar = new ImageIcon("imagenes/eliminar.png");

		btnEliminarClase.setIcon(new ImageIcon(
		    iconoEliminar.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)
		));
		
		btnEliminarClase.setBackground(new Color(210, 45, 55));
		btnEliminarClase.setForeground(Color.WHITE);
		btnEliminarClase.setFont(new Font("Arial", Font.BOLD, 12));
		btnEliminarClase.setFocusPainted(false);
		btnEliminarClase.setBorderPainted(false);
		btnEliminarClase.setOpaque(true);
		btnEliminarClase.setContentAreaFilled(true);
		btnEliminarClase.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		
		btnEliminarClase.setBounds(128, 100, 109, 23);
		pClases.add(btnEliminarClase);
		
		JLabel lblIlustracion = new JLabel(new ImageIcon(new ImageIcon("imagenes/libros.1.png").getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH)));
		lblIlustracion.setBounds(23, 160, 200, 200);
		pClases.add(lblIlustracion);
		
		pTareas = new JPanel();
		pTareas.setBackground(new Color(255, 255, 255));
		pTareas.setBorder(null);
		pTareas.setBounds(267, 130, 733, 417);
		frame.getContentPane().add(pTareas);
		pTareas.setLayout(null);
		
		JLabel lblTareas = new JLabel("TAREAS");
		ImageIcon iconoTareas = new ImageIcon("imagenes/clipboard.png");
		lblTareas.setIcon(new ImageIcon(
		    iconoTareas.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH)
		));
		
		lblTareas.setForeground(new Color(25, 85, 160));
		lblTareas.setFont(new Font("Trebuchet MS", Font.BOLD, 20));
		lblTareas.setBounds(10, 11, 243, 31);
		pTareas.add(lblTareas);
		
		JButton btnCrearTarea = new JButton("Crear Tarea");
		ImageIcon iconoLapiz = new ImageIcon("imagenes/crear.png");

		btnCrearTarea.setIcon(new ImageIcon(
		    iconoLapiz.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)
		));
		
		btnCrearTarea.setBackground(new Color(25, 85, 160));
		btnCrearTarea.setForeground(Color.WHITE);
		btnCrearTarea.setFont(new Font("Arial", Font.BOLD, 12));
		btnCrearTarea.setFocusPainted(false);
		btnCrearTarea.setBorderPainted(false);
		btnCrearTarea.setOpaque(true);
		btnCrearTarea.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		
		btnCrearTarea.setBounds(500, 20, 160, 30);
		pTareas.add(btnCrearTarea);
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(10, 60, 710, 340);
		scrollPane_1.setBorder(new LineBorder(new Color(150, 185, 230), 1, true));
		pTareas.add(scrollPane_1);
		
		tableTareas = new JTable();
		tableTareas.setForeground(Color.WHITE);
		tableTareas.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Tarea", "Fecha", "Asignatura"
			}
		));
		scrollPane_1.setViewportView(tableTareas);
		ImageIcon iconoFecha = new ImageIcon(new ImageIcon("imagenes/calendar.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
		ImageIcon iconoAsig = new ImageIcon(new ImageIcon("imagenes/pencil.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
		ImageIcon iconoTarea = new ImageIcon(new ImageIcon("imagenes/tareas_tabla.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));

		tableTareas.getTableHeader().setPreferredSize(new Dimension(630, 28));
		tableTareas.getTableHeader().setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
			@Override
			public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
				JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
				label.setOpaque(true);
				label.setBackground(new Color(190, 215, 245));
				label.setForeground(new Color(8, 35, 95));
				label.setFont(new Font("Trebuchet MS", Font.BOLD, 14));
				label.setHorizontalAlignment(JLabel.CENTER);
				label.setIconTextGap(8);
				label.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(150, 185, 230)));

				if (column == 1) {
					label.setIcon(iconoFecha);
				} else if (column == 2) {
					label.setIcon(iconoAsig);
				} else {
					label.setIcon(iconoTarea);
				}
				return label;
			}
		});
		
	
		tableTareas.setShowGrid(true);
		tableTareas.setGridColor(new Color(190, 215, 245));
		tableTareas.setRowHeight(28);
		
        applyTheme(LIGHT_BG, LIGHT_FG);
        
        lblClases.setForeground(new Color(25, 85, 160));
        lblTareas.setForeground(new Color(25, 85, 160));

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
		    

		    tableTareas.setBackground(background);
		    tableTareas.setForeground(foreground);
		    

		    tableTareas.getTableHeader().setBackground(background);
		    tableTareas.getTableHeader().setForeground(foreground);
		    
		 

		    tableTareas.setSelectionBackground(new Color(100, 100, 100));
		    tableTareas.setSelectionForeground(Color.WHITE);
		    
		    
	 }
	
	 private void cambiarComponentes(JPanel panel, Color fondo, Color texto) {

		    for (Component c : panel.getComponents()) {
		    	if (c instanceof JButton && "Cerrar".equals(((JButton) c).getText())) continue;

		        c.setBackground(fondo);
		        c.setForeground(texto);

		    }
		}
}
