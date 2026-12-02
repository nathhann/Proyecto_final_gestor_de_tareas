package vista;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

import javax.swing.*;
import javax.swing.border.LineBorder;

public class DialogEliminarClase extends JDialog {

	private static final long serialVersionUID = 1L;

	private static final int ANCHO = 460;
	private static final int ALTO = 236;

	private static final Color AZUL_OSCURO = new Color(8, 35, 95);
	private static final Color AZUL_CLARO = new Color(25, 120, 225);
	private static final Color AZUL_TEXTO = new Color(25, 85, 160);
	private static final Color AZUL_BORDE = new Color(150, 185, 230);

	private static final String PLACEHOLDER = "Selecciona una clase para eliminar.";

	private JComboBox<String> cmbClases;
	private Point puntoArrastre;

	public DialogEliminarClase(Frame padre, java.util.List<String> clases) {
		super(padre, true);
		setUndecorated(true);
		setSize(ANCHO, ALTO);
		setShape(new RoundRectangle2D.Float(0, 0, ANCHO, ALTO, 22, 22));
		setLocationRelativeTo(padre);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);

		// Panel principal con contorno azul fino
		JPanel panel = new JPanel(null) {
			private static final long serialVersionUID = 1L;

			@Override
			protected void paintChildren(Graphics g) {
				super.paintChildren(g);
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(AZUL_TEXTO);
				g2.setStroke(new BasicStroke(2f));
				g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 22, 22);
				g2.dispose();
			}
		};
		panel.setBackground(Color.WHITE);
		setContentPane(panel);

		// Franja azul con degradado (igual que el header)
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

		// Mover la ventana arrastrando la franja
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

		JLabel lblTitulo = new JLabel("Eliminar una clase");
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

		// Etiqueta y selector de clase
		JLabel lblClase = new JLabel("Clase");
		lblClase.setFont(new Font("Trebuchet MS", Font.BOLD, 14));
		lblClase.setForeground(AZUL_TEXTO);
		lblClase.setBounds(25, 62, 300, 22);
		panel.add(lblClase);

		cmbClases = new JComboBox<>();
		cmbClases.addItem(PLACEHOLDER);
		if (clases != null) {
			for (String c : clases) {
				cmbClases.addItem(c);
			}
		}
		cmbClases.setFont(new Font("Trebuchet MS", Font.PLAIN, 14));
		cmbClases.setBackground(Color.WHITE);
		cmbClases.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		cmbClases.setBorder(new LineBorder(AZUL_BORDE, 2, true));
		cmbClases.setBounds(25, 88, 410, 38);
		panel.add(cmbClases);

		// Nota informativa
		JLabel lblNota = new JLabel(
				"<html>Nota: no se pueden eliminar clases que tengan tareas activas.</html>");
		lblNota.setFont(new Font("Trebuchet MS", Font.PLAIN, 12));
		lblNota.setForeground(new Color(110, 110, 120));
		lblNota.setBounds(25, 132, 410, 34);
		panel.add(lblNota);

		// Boton rojo redondeado
		JButton btnEliminar = new JButton("Eliminar clase") {
			private static final long serialVersionUID = 1L;

			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				Color c = getModel().isRollover() ? new Color(225, 60, 60) : new Color(200, 40, 40);
				g2.setPaint(new GradientPaint(0, 0, c, 0, getHeight(), c.darker()));
				g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
				g2.dispose();
				super.paintComponent(g);
			}
		};
		btnEliminar.setForeground(Color.WHITE);
		btnEliminar.setFont(new Font("Trebuchet MS", Font.BOLD, 15));
		btnEliminar.setContentAreaFilled(false);
		btnEliminar.setBorderPainted(false);
		btnEliminar.setFocusPainted(false);
		btnEliminar.setRolloverEnabled(true);
		btnEliminar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnEliminar.setBounds(25, 176, 410, 40);
		panel.add(btnEliminar);

		// Escape = cerrar
		getRootPane().registerKeyboardAction(e -> dispose(),
				KeyStroke.getKeyStroke("ESCAPE"), JComponent.WHEN_IN_FOCUSED_WINDOW);
	}

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			DialogEliminarClase d = new DialogEliminarClase(null,
					java.util.Arrays.asList("Cálculo AB", "Física", "Programación"));
			d.setVisible(true);
		});
	}
}