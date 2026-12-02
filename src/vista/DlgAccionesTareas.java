package vista;

import java.awt.*;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class DlgAccionesTareas extends JPopupMenu {

	private static final long serialVersionUID = 1L;

	private static final Color AZUL_TEXTO = new Color(25, 85, 160);
	private static final Color AZUL_BORDE = new Color(150, 185, 230);
	private static final Color VERDE = new Color(20, 140, 80);
	private static final Color ROJO = new Color(200, 40, 40);

	private enum Tipo { COMPLETAR, EDITAR, ELIMINAR }

	private JLabel lblTitulo;
	private JSeparator sep;
	private ItemAccion itemCompletar;
	private ItemAccion itemEditar;
	private ItemAccion itemEliminar;
	private int filaSeleccionada = -1;

	public DlgAccionesTareas() {
		setBackground(Color.WHITE);
		setBorder(new CompoundBorder(new LineBorder(AZUL_BORDE, 2, true), new EmptyBorder(6, 6, 6, 6)));

		lblTitulo = new JLabel("Acciones");
		lblTitulo.setFont(new Font("Trebuchet MS", Font.BOLD, 14));
		lblTitulo.setForeground(AZUL_TEXTO);
		lblTitulo.setBorder(new EmptyBorder(4, 8, 6, 8));
		add(lblTitulo);

		itemCompletar = new ItemAccion("¡Completar!", VERDE, Tipo.COMPLETAR);
		itemEditar = new ItemAccion("Editar", AZUL_TEXTO, Tipo.EDITAR);
		itemEliminar = new ItemAccion("Eliminar", ROJO, Tipo.ELIMINAR);

		add(itemCompletar);
		add(itemEditar);

		sep = new JSeparator();
		sep.setForeground(AZUL_BORDE);
		sep.setBackground(Color.WHITE);
		add(sep);

		add(itemEliminar);
	}

	public void aplicarTema(boolean modoOscuro) {
		if (modoOscuro) {
			Color fondoOscuro = new Color(50, 50, 50);
			setBackground(fondoOscuro);
			lblTitulo.setForeground(new Color(120, 175, 245));
			sep.setBackground(fondoOscuro);
			itemCompletar.setColor(new Color(55, 200, 125));
			itemEditar.setColor(new Color(110, 175, 250));
			itemEliminar.setColor(new Color(245, 95, 95));
		} else {
			setBackground(Color.WHITE);
			lblTitulo.setForeground(AZUL_TEXTO);
			sep.setBackground(Color.WHITE);
			itemCompletar.setColor(VERDE);
			itemEditar.setColor(AZUL_TEXTO);
			itemEliminar.setColor(ROJO);
		}
		repaint();
	}

	public JMenuItem getItemCompletar() {
		return itemCompletar;
	}

	public JMenuItem getItemEditar() {
		return itemEditar;
	}

	public JMenuItem getItemEliminar() {
		return itemEliminar;
	}

	public int getFilaSeleccionada() {
		return filaSeleccionada;
	}

	public void setFilaSeleccionada(int filaSeleccionada) {
		this.filaSeleccionada = filaSeleccionada;
	}

	/** Opción del menú con icono dibujado y resaltado al pasar el mouse. */
	private static class ItemAccion extends JMenuItem {

		private static final long serialVersionUID = 1L;

		private Color color;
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

		public void setColor(Color color) {
			this.color = color;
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
}