package vista;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class DlgTareas extends JDialog {

	private static final long serialVersionUID = 1L;

	private static final int ANCHO = 460;
	private static final int ALTO = 365;

	private static final Color AZUL_OSCURO = new Color(8, 35, 95);
	private static final Color AZUL_CLARO = new Color(25, 120, 225);
	private static final Color AZUL_TEXTO = new Color(25, 85, 160);
	private static final Color AZUL_BORDE = new Color(150, 185, 230);
	private static final Color VERDE_VALIDO = new Color(20, 140, 80);
	private static final Color ROJO_ERROR = new Color(200, 40, 40);

	private static final String PLACEHOLDER_ASIG = "Selecciona una asignatura";

	private JPanel panel;
	private JLabel lblTitulo;
	private JLabel lblNombre;
	private JLabel lblFecha;
	private JLabel lblAsignatura;
	private JTextField txtNombre;
	private JTextField txtFecha;
	private JComboBox<Object> cmbAsignatura;
	private JButton btnGuardar;
	private Point puntoArrastre;
	private Color colorBordePanel = AZUL_TEXTO;

	public DlgTareas(Frame padre) {
		super(padre, true);
		setUndecorated(true);
		setSize(ANCHO, ALTO);
		setShape(new RoundRectangle2D.Float(0, 0, ANCHO, ALTO, 22, 22));
		setLocationRelativeTo(padre);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);

		panel = new JPanel(null) {
			private static final long serialVersionUID = 1L;

			@Override
			protected void paintChildren(Graphics g) {
				super.paintChildren(g);
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(colorBordePanel);
				g2.setStroke(new BasicStroke(2f));
				g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 22, 22);
				g2.dispose();
			}
		};
		panel.setBackground(Color.WHITE);
		setContentPane(panel);

		// Franja azul con degradado
		JPanel franja = new JPanel(null) {
			private static final long serialVersionUID = 1L;

			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setPaint(new GradientPaint(0, 0, AZUL_OSCURO, getWidth(), 0, AZUL_CLARO));
				g2.fillRect(0, 0, getWidth(), getHeight());
				g2.dispose();
			}
		};
		franja.setBounds(0, 0, ANCHO, 50);
		panel.add(franja);

		MouseAdapter arrastre = new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				puntoArrastre = e.getPoint();
			}

			@Override
			public void mouseDragged(MouseEvent e) {
				Point p = getLocation();
				setLocation(p.x + e.getX() - puntoArrastre.x, p.y + e.getY() - puntoArrastre.y);
			}
		};
		franja.addMouseListener(arrastre);
		franja.addMouseMotionListener(arrastre);

		lblTitulo = new JLabel("Crear una nueva tarea");
		lblTitulo.setFont(new Font("Trebuchet MS", Font.BOLD, 18));
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setBounds(25, 10, 350, 30);
		franja.add(lblTitulo);

		JButton btnX = new JButton("✕");
		btnX.setForeground(Color.WHITE);
		btnX.setFont(new Font("Arial", Font.BOLD, 14));
		btnX.setContentAreaFilled(false);
		btnX.setBorderPainted(false);
		btnX.setFocusPainted(false);
		btnX.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnX.setBounds(418, 10, 30, 30);
		btnX.addActionListener(e -> dispose());
		franja.add(btnX);

		// Campo 1: Nombre de la tarea
		lblNombre = new JLabel("Nombre de la tarea");
		lblNombre.setFont(new Font("Trebuchet MS", Font.BOLD, 14));
		lblNombre.setForeground(AZUL_TEXTO);
		lblNombre.setBounds(25, 62, 300, 22);
		panel.add(lblNombre);

		txtNombre = crearCampoConPlaceholder("Ej: Proyecto final de Java");
		txtNombre.setBounds(25, 88, 410, 38);
		panel.add(txtNombre);

		// Campo 2: Fecha de entrega (AAAA-MM-DD)
		lblFecha = new JLabel("Fecha de entrega (AAAA-MM-DD)");
		lblFecha.setFont(new Font("Trebuchet MS", Font.BOLD, 14));
		lblFecha.setForeground(AZUL_TEXTO);
		lblFecha.setBounds(25, 138, 320, 22);
		panel.add(lblFecha);

		txtFecha = crearCampoConPlaceholder("2026-12-15");
		txtFecha.setBounds(25, 164, 410, 38);
		txtFecha.getDocument().addDocumentListener(new DocumentListener() {
			@Override
			public void insertUpdate(DocumentEvent e) {
				actualizarBordeFecha();
			}

			@Override
			public void removeUpdate(DocumentEvent e) {
				actualizarBordeFecha();
			}

			@Override
			public void changedUpdate(DocumentEvent e) {
				actualizarBordeFecha();
			}
		});
		panel.add(txtFecha);

		// Campo 3: Asignatura asociada
		lblAsignatura = new JLabel("Asignatura");
		lblAsignatura.setFont(new Font("Trebuchet MS", Font.BOLD, 14));
		lblAsignatura.setForeground(AZUL_TEXTO);
		lblAsignatura.setBounds(25, 214, 300, 22);
		panel.add(lblAsignatura);

		cmbAsignatura = new JComboBox<>();
		cmbAsignatura.addItem(PLACEHOLDER_ASIG);
		cmbAsignatura.setFont(new Font("Trebuchet MS", Font.PLAIN, 14));
		cmbAsignatura.setBackground(Color.WHITE);
		cmbAsignatura.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		cmbAsignatura.setBorder(new LineBorder(AZUL_BORDE, 2, true));
		cmbAsignatura.setBounds(25, 240, 410, 38);
		panel.add(cmbAsignatura);

		// Botón verde redondeado
		btnGuardar = new JButton("Crear tarea") {
			private static final long serialVersionUID = 1L;

			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				Color c = getModel().isRollover() ? new Color(30, 165, 95) : new Color(20, 140, 80);
				g2.setPaint(new GradientPaint(0, 0, c, 0, getHeight(), c.darker()));
				g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
				g2.dispose();
				super.paintComponent(g);
			}
		};
		btnGuardar.setForeground(Color.WHITE);
		btnGuardar.setFont(new Font("Trebuchet MS", Font.BOLD, 15));
		btnGuardar.setContentAreaFilled(false);
		btnGuardar.setBorderPainted(false);
		btnGuardar.setFocusPainted(false);
		btnGuardar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnGuardar.setBounds(25, 302, 410, 40);
		panel.add(btnGuardar);

		getRootPane().registerKeyboardAction(e -> dispose(),
				KeyStroke.getKeyStroke("ESCAPE"), JComponent.WHEN_IN_FOCUSED_WINDOW);
	}

	private JTextField crearCampoConPlaceholder(String placeholder) {
		JTextField campo = new JTextField() {
			private static final long serialVersionUID = 1L;

			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				if (getText().isEmpty()) {
					Graphics2D g2 = (Graphics2D) g.create();
					g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
					g2.setColor(new Color(150, 150, 160));
					g2.setFont(getFont());
					g2.drawString(placeholder, getInsets().left, getHeight() / 2 + g2.getFontMetrics().getAscent() / 2 - 2);
					g2.dispose();
				}
			}
		};
		campo.setFont(new Font("Trebuchet MS", Font.PLAIN, 14));
		campo.setBorder(new CompoundBorder(
				new LineBorder(AZUL_BORDE, 2, true),
				new EmptyBorder(0, 10, 0, 10)));
		return campo;
	}

	private void actualizarBordeFecha() {
		String texto = txtFecha.getText().trim();
		Color colorBorde;
		if (texto.isEmpty()) {
			colorBorde = AZUL_BORDE;
		} else if (esFormatoFechaValido()) {
			colorBorde = VERDE_VALIDO;
		} else {
			colorBorde = ROJO_ERROR;
		}
		txtFecha.setBorder(new CompoundBorder(
				new LineBorder(colorBorde, 2, true),
				new EmptyBorder(0, 10, 0, 10)));
	}

	public boolean esFormatoFechaValido() {
		String texto = txtFecha.getText().trim();
		if (texto.isEmpty()) {
			return false;
		}
		try {
			LocalDate.parse(texto, DateTimeFormatter.ISO_LOCAL_DATE);
			return true;
		} catch (DateTimeParseException e) {
			return false;
		}
	}

	public boolean validarFormulario() {
		if (txtNombre.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Ingresa el nombre de la tarea.", "Campo requerido", JOptionPane.WARNING_MESSAGE);
			txtNombre.requestFocus();
			return false;
		}
		if (!esFormatoFechaValido()) {
			JOptionPane.showMessageDialog(this,
					"Ingresa una fecha válida con el formato AAAA-MM-DD (ejemplo: 2026-12-15).",
					"Formato de fecha incorrecto", JOptionPane.WARNING_MESSAGE);
			txtFecha.requestFocus();
			return false;
		}
		if (cmbAsignatura.getSelectedIndex() <= 0) {
			JOptionPane.showMessageDialog(this, "Selecciona una asignatura de la lista.", "Campo requerido", JOptionPane.WARNING_MESSAGE);
			cmbAsignatura.requestFocus();
			return false;
		}
		return true;
	}

	public void cargarAsignaturas(JTable tableAsig) {
		cmbAsignatura.removeAllItems();
		cmbAsignatura.addItem(PLACEHOLDER_ASIG);
		if (tableAsig != null) {
			for (int i = 0; i < tableAsig.getRowCount(); i++) {
				Object valor = tableAsig.getValueAt(i, 0);
				if (valor != null) {
					cmbAsignatura.addItem(valor);
				}
			}
		}
		cmbAsignatura.setSelectedIndex(0);
	}

	public void prepararCreacion(JTable tableAsig) {
		lblTitulo.setText("Crear una nueva tarea");
		btnGuardar.setText("Crear tarea");
		txtNombre.setText("");
		txtFecha.setText("");
		cargarAsignaturas(tableAsig);
	}

	public void prepararEdicion(JTable tableAsig, String nombre, LocalDate fecha, Object asignatura) {
		lblTitulo.setText("Editar tarea");
		btnGuardar.setText("Guardar cambios");
		txtNombre.setText(nombre != null ? nombre : "");
		txtFecha.setText(fecha != null ? fecha.toString() : "");
		cargarAsignaturas(tableAsig);
		if (asignatura != null) {
			cmbAsignatura.setSelectedItem(asignatura);
		}
	}

	public void aplicarTema(boolean modoOscuro) {
		if (modoOscuro) {
			panel.setBackground(new Color(50, 50, 50));
			Color azulClaroTema = new Color(120, 175, 245);
			lblNombre.setForeground(azulClaroTema);
			lblFecha.setForeground(azulClaroTema);
			lblAsignatura.setForeground(azulClaroTema);

			Color fondoInput = new Color(65, 65, 65);
			txtNombre.setBackground(fondoInput);
			txtNombre.setForeground(Color.WHITE);
			txtNombre.setCaretColor(Color.WHITE);

			txtFecha.setBackground(fondoInput);
			txtFecha.setForeground(Color.WHITE);
			txtFecha.setCaretColor(Color.WHITE);

			cmbAsignatura.setBackground(fondoInput);
			cmbAsignatura.setForeground(Color.WHITE);
			colorBordePanel = new Color(100, 145, 210);
		} else {
			panel.setBackground(Color.WHITE);
			lblNombre.setForeground(AZUL_TEXTO);
			lblFecha.setForeground(AZUL_TEXTO);
			lblAsignatura.setForeground(AZUL_TEXTO);

			txtNombre.setBackground(Color.WHITE);
			txtNombre.setForeground(Color.BLACK);
			txtNombre.setCaretColor(Color.BLACK);

			txtFecha.setBackground(Color.WHITE);
			txtFecha.setForeground(Color.BLACK);
			txtFecha.setCaretColor(Color.BLACK);

			cmbAsignatura.setBackground(Color.WHITE);
			cmbAsignatura.setForeground(Color.BLACK);
			colorBordePanel = AZUL_TEXTO;
		}
		panel.repaint();
	}

	// ==================== GETTERS PARA TAREACONTROLADOR ====================

	public String getNombre() {
		return txtNombre.getText().trim();
	}

	public LocalDate getFechaEntrega() {
		if (!esFormatoFechaValido()) {
			return null;
		}
		return LocalDate.parse(txtFecha.getText().trim(), DateTimeFormatter.ISO_LOCAL_DATE);
	}

	public Object getAsignaturaSeleccionada() {
		if (cmbAsignatura.getSelectedIndex() <= 0) {
			return null;
		}
		return cmbAsignatura.getSelectedItem();
	}

	public JTextField getTxtNombre() {
		return txtNombre;
	}

	public JTextField getTxtFecha() {
		return txtFecha;
	}

	public JComboBox<Object> getCmbAsignatura() {
		return cmbAsignatura;
	}

	public JButton getBtnGuardar() {
		return btnGuardar;
	}
}