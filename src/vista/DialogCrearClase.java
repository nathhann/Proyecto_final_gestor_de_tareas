package vista;

import java.awt.*;
import java.awt.geom.RoundRectangle2D;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class DialogCrearClase extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextField txtNombre;

	public DialogCrearClase(Frame padre) {
		super(padre, true);
		setUndecorated(true);
		setSize(460, 205);
		setShape(new RoundRectangle2D.Float(0, 0, 460, 205, 22, 22));
		setLocationRelativeTo(padre);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);

		JPanel panel = new JPanel(null);
		panel.setBackground(Color.WHITE);
		setContentPane(panel);

		//Franja azul con degradado (igual que el header)
		JPanel franja = new JPanel(null) {
			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setPaint(new GradientPaint(0, 0, new Color(8, 35, 95), getWidth(), 0, new Color(25, 120, 225)));
				g2.fillRect(0, 0, getWidth(), getHeight());
				g2.dispose();
			}
		};
		franja.setBounds(0, 0, 460, 50);
		panel.add(franja);

		JLabel lblTitulo = new JLabel("Crear una nueva clase");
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

		
		//Etiqueta y caja de texto
		JLabel lblNombre = new JLabel("Nombre de la clase");
		lblNombre.setFont(new Font("Trebuchet MS", Font.BOLD, 14));
		lblNombre.setForeground(new Color(25, 85, 160));
		lblNombre.setBounds(25, 62, 300, 22);
		panel.add(lblNombre);

		txtNombre = new JTextField() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				if (getText().isEmpty()) {
					Graphics2D g2 = (Graphics2D) g.create();
					g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
					g2.setColor(new Color(150, 150, 160));
					g2.setFont(getFont());
					g2.drawString("Cálculo AB", getInsets().left, getHeight() / 2 + g2.getFontMetrics().getAscent() / 2 - 2);
					g2.dispose();
				}
			}
		};
		txtNombre.setFont(new Font("Trebuchet MS", Font.PLAIN, 14));
		txtNombre.setBorder(new CompoundBorder(
				new LineBorder(new Color(150, 185, 230), 2, true),
				new EmptyBorder(0, 10, 0, 10)));
		txtNombre.setBounds(25, 88, 410, 38);
		panel.add(txtNombre);

		
		//Boton verde redondeado
		JButton btnCrear = new JButton("Crear clase") {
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
		btnCrear.setForeground(Color.WHITE);
		btnCrear.setFont(new Font("Trebuchet MS", Font.BOLD, 15));
		btnCrear.setContentAreaFilled(false);
		btnCrear.setBorderPainted(false);
		btnCrear.setFocusPainted(false);
		btnCrear.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnCrear.setBounds(25, 146, 410, 40);
		panel.add(btnCrear);
	}

	public String getNombre() {
		return txtNombre.getText();
	}

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			DialogCrearClase d = new DialogCrearClase(null);
			d.setVisible(true);
		});
	}
}