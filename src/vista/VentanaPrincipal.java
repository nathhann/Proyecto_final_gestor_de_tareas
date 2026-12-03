package vista;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JToggleButton;
import javax.swing.border.LineBorder;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import controlador.AsignaturaControlador;
import controlador.TareaControlador;
import dao.ConexionDB;

public class VentanaPrincipal {

	private JFrame frame;
	private JTable tableAsig;
	private JTable tableTareas;
	private JScrollPane scrollPaneAsig;
	private JScrollPane scrollPane_1;
	private JPanel pHeader, pClases, pTareas;
	private JButton btnAgregarClase, btnEliminarClase, btnCrearTarea;

	private DlgCrearAsignatura dlgCrearAsignatura;
	private DlgTareas dlgTareas;
	private DlgEliminarAsignatura dlgEliminarAsignatura;
	private DlgAccionesTareas popupAccionesTareas;
	
	private AsignaturaControlador asignaturaControlador;
	private TareaControlador tareaControlador;

	private boolean modoOscuro = false;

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
		inicializarDialogos();
		inicializarControladores();
	}
	
	private void inicializarControladores() {
		asignaturaControlador = new AsignaturaControlador(this);
		tareaControlador = new TareaControlador(this);
		tareaControlador.setOnTareasCambiadas(() -> asignaturaControlador.cargarTablaAsignaturas());

		frame.addWindowListener(new java.awt.event.WindowAdapter() {
			@Override
			public void windowClosing(java.awt.event.WindowEvent e) {
				ConexionDB.getInstancia().cerrarConexion();
			}
		});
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
					modoOscuro = true;
					applyTheme(DARK_BG, DARK_FG);
					btnTema.setIcon(new ImageIcon(
						iconoClaro.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH)
					));
				} else {
					modoOscuro = false;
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

		// ==================== PANEL IZQUIERDO (ASIGNATURAS) ====================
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
		lblClases.setForeground(new Color(25, 85, 160));
		lblClases.setFont(new Font("Trebuchet MS", Font.BOLD, 20));
		lblClases.setBounds(10, 11, 184, 31);
		pClases.add(lblClases);

		scrollPaneAsig = new JScrollPane();
		scrollPaneAsig.setBounds(10, 53, 227, 30);
		scrollPaneAsig.setBorder(new LineBorder(new Color(150, 185, 230), 1, true));
		pClases.add(scrollPaneAsig);

		DefaultTableModel modeloAsig = new DefaultTableModel(
			new Object[][] {},
			new String[] { "Asignatura", "Tareas" }
		) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		tableAsig = new JTable(modeloAsig);
		tableAsig.setShowGrid(true);
		tableAsig.setGridColor(new Color(190, 215, 245));
		tableAsig.setRowHeight(28);
		tableAsig.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		tableAsig.getColumnModel().getColumn(0).setPreferredWidth(137);
		tableAsig.getColumnModel().getColumn(1).setPreferredWidth(90);
		scrollPaneAsig.setViewportView(tableAsig);

		ImageIcon iconoHeaderAsig = new ImageIcon(
			new ImageIcon("imagenes/asignatura.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)
		);
		ImageIcon iconoHeaderTareas = new ImageIcon(
			new ImageIcon("imagenes/listing.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)
		);

		tableAsig.getTableHeader().setPreferredSize(new Dimension(227, 28));
		tableAsig.getTableHeader().setReorderingAllowed(false);
		tableAsig.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
			@Override
			public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
				JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
				label.setOpaque(true);
				label.setBackground(new Color(190, 215, 245));
				label.setForeground(new Color(8, 35, 95));
				label.setFont(new Font("Trebuchet MS", Font.BOLD, 13));
				label.setHorizontalAlignment(JLabel.CENTER);
				label.setIconTextGap(6);
				label.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(150, 185, 230)));

				if (column == 0) {
					label.setIcon(iconoHeaderAsig);
				} else if (column == 1) {
					label.setIcon(iconoHeaderTareas);
				} else {
					label.setIcon(null);
				}
				return label;
			}
		});

		btnAgregarClase = new JButton("Crear ");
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
		btnAgregarClase.setBounds(10, 91, 108, 23);
		btnAgregarClase.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				abrirDlgCrearAsignatura();
			}
		});
		pClases.add(btnAgregarClase);

		btnEliminarClase = new JButton("Eliminar ");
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
		btnEliminarClase.setBounds(128, 91, 109, 23);
		btnEliminarClase.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				abrirDlgEliminarAsignatura();
			}
		});
		pClases.add(btnEliminarClase);

		modeloAsig.addTableModelListener(new TableModelListener() {
			@Override
			public void tableChanged(TableModelEvent e) {
				actualizarPosicionTablaAsignaturas();
			}
		});
		actualizarPosicionTablaAsignaturas();

		// ==================== PANEL DERECHO (TAREAS) ====================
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

		btnCrearTarea = new JButton("Crear Tarea");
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
		btnCrearTarea.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				abrirDlgTareas();
			}
		});
		pTareas.add(btnCrearTarea);

		scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(10, 60, 710, 340);
		scrollPane_1.setBorder(new LineBorder(new Color(150, 185, 230), 1, true));
		pTareas.add(scrollPane_1);

		tableTareas = new JTable();
		tableTareas.setForeground(Color.WHITE);
		tableTareas.setModel(new DefaultTableModel(
			new Object[][] {},
			new String[] { "Tarea", "Fecha", "Asignatura", "Acciones" }
		) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		});
		scrollPane_1.setViewportView(tableTareas);

		ImageIcon iconoFecha = new ImageIcon(new ImageIcon("imagenes/calendar.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
		ImageIcon iconoAsig = new ImageIcon(new ImageIcon("imagenes/pencil.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
		ImageIcon iconoTarea = new ImageIcon(new ImageIcon("imagenes/tareas_tabla.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));

		tableTareas.getTableHeader().setPreferredSize(new Dimension(710, 28));
		tableTareas.getTableHeader().setReorderingAllowed(false);
		tableTareas.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
			@Override
			public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
				JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
				label.setOpaque(true);
				label.setBackground(new Color(190, 215, 245));
				label.setForeground(new Color(8, 35, 95));
				label.setFont(new Font("Trebuchet MS", Font.BOLD, 14));
				label.setHorizontalAlignment(JLabel.CENTER);
				label.setIconTextGap(8);
				label.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(150, 185, 230)));

				if (column == 0) {
					label.setIcon(iconoTarea);
				} else if (column == 1) {
					label.setIcon(iconoFecha);
				} else if (column == 2) {
					label.setIcon(iconoAsig);
				} else {
					label.setIcon(null);
				}
				return label;
			}
		});

		tableTareas.setShowGrid(true);
		tableTareas.setGridColor(new Color(190, 215, 245));
		tableTareas.setRowHeight(28);
		tableTareas.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int fila = tableTareas.rowAtPoint(e.getPoint());
				int columna = tableTareas.columnAtPoint(e.getPoint());
				if (fila >= 0 && (columna == 3 || e.getClickCount() == 2)) {
					tableTareas.setRowSelectionInterval(fila, fila);
					abrirDlgAccionesTareas(fila, e.getX(), e.getY());
				}
			}
		});

		applyTheme(LIGHT_BG, LIGHT_FG);

		lblClases.setForeground(new Color(25, 85, 160));
		lblTareas.setForeground(new Color(25, 85, 160));
	}

	// ==================== INICIALIZACIÓN Y APERTURA DE DIÁLOGOS ====================

	private void inicializarDialogos() {
		dlgCrearAsignatura = new DlgCrearAsignatura(frame);
		dlgEliminarAsignatura = new DlgEliminarAsignatura(frame, new ArrayList<>());
		dlgTareas = new DlgTareas(frame);
		popupAccionesTareas = new DlgAccionesTareas();
	}

	private void abrirDlgCrearAsignatura() {
		dlgCrearAsignatura.limpiarFormulario();
		dlgCrearAsignatura.aplicarTema(modoOscuro);
		dlgCrearAsignatura.setLocationRelativeTo(frame);
		dlgCrearAsignatura.setVisible(true);
	}

	private void abrirDlgEliminarAsignatura() {
		List<String> clasesActuales = new ArrayList<>();
		for (int i = 0; i < tableAsig.getRowCount(); i++) {
			Object valor = tableAsig.getValueAt(i, 0);
			if (valor != null) {
				clasesActuales.add(valor.toString());
			}
		}
		dlgEliminarAsignatura.cargarClases(clasesActuales);
		dlgEliminarAsignatura.aplicarTema(modoOscuro);
		dlgEliminarAsignatura.setLocationRelativeTo(frame);
		dlgEliminarAsignatura.setVisible(true);
	}

	private void abrirDlgTareas() {
		dlgTareas.prepararCreacion(tableAsig);
		dlgTareas.aplicarTema(modoOscuro);
		dlgTareas.setLocationRelativeTo(frame);
		dlgTareas.setVisible(true);
	}

	private void abrirDlgAccionesTareas(int filaSeleccionada, int x, int y) {
		popupAccionesTareas.setFilaSeleccionada(filaSeleccionada);
		popupAccionesTareas.aplicarTema(modoOscuro);
		popupAccionesTareas.show(tableTareas, x, y);
	}

	// ==================== AJUSTE DINÁMICO DE TABLA Y TEMA ====================

	public void actualizarPosicionTablaAsignaturas() {
		int alturaHeader = 28;
		int alturaFila = tableAsig.getRowHeight();
		int totalFilas = tableAsig.getRowCount();

		int alturaCalculada = alturaHeader + (totalFilas * alturaFila) + 2;
		int alturaMaxima = 299;
		int alturaFinal = Math.min(alturaCalculada, alturaMaxima);

		scrollPaneAsig.setBounds(10, 53, 227, alturaFinal);

		int yBotones = scrollPaneAsig.getY() + alturaFinal + 8;
		btnAgregarClase.setBounds(10, yBotones, 108, 23);
		btnEliminarClase.setBounds(128, yBotones, 109, 23);

		pClases.revalidate();
		pClases.repaint();
	}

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
		tableAsig.getTableHeader().setBackground(background);
		tableAsig.getTableHeader().setForeground(foreground);
		tableAsig.setSelectionBackground(new Color(100, 100, 100));
		tableAsig.setSelectionForeground(Color.WHITE);
		scrollPaneAsig.getViewport().setBackground(background);

		tableTareas.setBackground(background);
		tableTareas.setForeground(foreground);
		tableTareas.getTableHeader().setBackground(background);
		tableTareas.getTableHeader().setForeground(foreground);
		tableTareas.setSelectionBackground(new Color(100, 100, 100));
		tableTareas.setSelectionForeground(Color.WHITE);
		scrollPane_1.getViewport().setBackground(background);
	}

	private void cambiarComponentes(JPanel panel, Color fondo, Color texto) {
		for (Component c : panel.getComponents()) {
			if (c instanceof JButton && "Cerrar".equals(((JButton) c).getText())) continue;
			if (c instanceof JScrollPane) continue;

			c.setBackground(fondo);
			c.setForeground(texto);
		}
	}

	// ==================== GETTERS PARA ASIGNATURACONTROLADOR Y TAREACONTROLADOR ====================

	public boolean isModoOscuro() {
		return modoOscuro;
	}

	public JFrame getFrame() {
		return frame;
	}

	public JTable getTableAsig() {
		return tableAsig;
	}

	public JTable getTableTareas() {
		return tableTareas;
	}

	public JButton getBtnAgregarClase() {
		return btnAgregarClase;
	}

	public JButton getBtnEliminarClase() {
		return btnEliminarClase;
	}

	public JButton getBtnCrearTarea() {
		return btnCrearTarea;
	}

	public DlgCrearAsignatura getDlgCrearAsignatura() {
		return dlgCrearAsignatura;
	}
	
	public DlgTareas getDlgTareas() {
		return dlgTareas;
	}

	public DlgEliminarAsignatura getDlgEliminarAsignatura() {
		return dlgEliminarAsignatura;
	}

	public DlgAccionesTareas getPopupAccionesTareas() {
		return popupAccionesTareas;
	}
}