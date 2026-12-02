package vista;

import java.awt.*;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;


public class MenuAcciones extends JPopupMenu {

	private static final long serialVersionUID = 1L;

	private static final Color AZUL_TEXTO = new Color(25, 85, 160);
	private static final Color AZUL_BORDE = new Color(150, 185, 230);
	private static final Color VERDE = new Color(20, 140, 80);
	private static final Color ROJO = new Color(200, 40, 40);

	private enum Tipo { COMPLETAR, EDITAR, ELIMINAR }

	public MenuAcciones() {
		setBackground(Color.WHITE);
		setBorder(new CompoundBorder(new LineBorder(AZUL_BORDE, 2, true), new EmptyBorder(6, 6, 6, 6)));

		JLabel lblTitulo = new JLabel("Acciones");
		lblTitulo.setFont(new Font("Trebuchet MS", Font.BOLD, 14));
		lblTitulo.setForeground(AZUL_TEXTO);
		lblTitulo.setBorder(new EmptyBorder(4, 8, 6, 8));
		add(lblTitulo);

		add(new ItemAccion("¡Completar!", VERDE, Tipo.COMPLETAR));
		add(new ItemAccion("Editar", AZUL_TEXTO, Tipo.EDITAR));

		JSeparator sep = new JSeparator();
		sep.setForeground(AZUL_BORDE);
		sep.setBackground(Color.WHITE);
		add(sep);

		add(new ItemAccion("Eliminar", ROJO, Tipo.ELIMINAR));
	}

	/** Opción del menú con icono dibujado y resaltado al pasar el mouse. */
	private static class ItemAccion extends JMenuItem {

		private static final long serialVersionUID = 1L;

		private final Color color;
		private final Tipo tipo;

		ItemAccion(String texto, Color color, Tipo tipo) {
			super(texto);
			this.color = color;
			this.tipo = tipo;
			setOpaque(false);
			setBorderPainted(false);
			setFocusPainted(false);
			setFont(new Font("Trebuchet MS", Font.BOLD, 14));
			setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			setPreferredSize(new Dimension(180, 36));
		}

		@Override
		protected void paintComponent(Graphics g) {
			Graphics2D g2 = (Graphics2D) g.create();
			g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
			g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

			// Resaltado suave al pasar el mouse
			if (isArmed() || getModel().isRollover()) {
				g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 28));
				g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
			}

			g2.setColor(color);
			dibujarIcono(g2, 12, (getHeight() - 16) / 2);

			g2.setFont(getFont());
			FontMetrics fm = g2.getFontMetrics();
			int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
			g2.drawString(getText(), 38, y);
			g2.dispose();
		}

		private void dibujarIcono(Graphics2D g2, int x, int y) {
			g2.translate(x, y);
			g2.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
			switch (tipo) {
			case COMPLETAR:
				g2.drawPolyline(new int[] { 2, 6, 14 }, new int[] { 9, 13, 4 }, 3);
				break;
			case EDITAR:
				g2.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
				g2.drawLine(5, 11, 12, 4);
				g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
				g2.drawLine(2, 15, 7, 15);
				break;
			case ELIMINAR:
				g2.setStroke(new BasicStroke(1.7f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
				g2.drawLine(2, 4, 14, 4);
				g2.drawLine(6, 2, 10, 2);
				g2.drawRoundRect(4, 5, 8, 10, 2, 2);
				g2.drawLine(7, 7, 7, 12);
				g2.drawLine(9, 7, 9, 12);
				break;
			}
			g2.translate(-x, -y);
		}
	}

	// Prueba visual: haz clic en la ventana para ver el menú
	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			JFrame f = new JFrame("Prueba MenuAcciones");
			f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			f.setSize(400, 300);
			f.setLocationRelativeTo(null);
			JPanel p = new JPanel();
			p.setBackground(Color.WHITE);
			p.add(new JLabel("Haz clic en cualquier parte"));
			p.addMouseListener(new java.awt.event.MouseAdapter() {
				@Override
				public void mousePressed(java.awt.event.MouseEvent e) {
					new MenuAcciones().show(e.getComponent(), e.getX(), e.getY());
				}
			});
			f.setContentPane(p);
			f.setVisible(true);
		});
	}
}