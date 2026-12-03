package controlador;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import dao.TareaDAO;
import modelo.Asignatura;
import modelo.Tarea;
import vista.DlgAccionesTareas;
import vista.DlgTareas;
import vista.VentanaPrincipal;

public class TareaControlador {

	private VentanaPrincipal vista;
	private TareaDAO tareaDAO;
	private List<Tarea> listaTareas;
	private Tarea tareaEnEdicion;
	private int filaAsignaturaFiltrada = -1;
	private Runnable onTareasCambiadas;

	public TareaControlador(VentanaPrincipal vista) {
		this.vista = vista;
		this.tareaDAO = new TareaDAO();
		this.listaTareas = new ArrayList<>();
		this.tareaEnEdicion = null;

		configurarRenderizadorTablaTareas();
		inicializarEventos();
		cargarTablaTareas();
	}

	public void setOnTareasCambiadas(Runnable onTareasCambiadas) {
		this.onTareasCambiadas = onTareasCambiadas;
	}

	private void inicializarEventos() {
		DlgTareas dlgTareas = vista.getDlgTareas();
		DlgAccionesTareas popupAcciones = vista.getPopupAccionesTareas();

		// Guardar (crear o actualizar) desde DlgTareas
		dlgTareas.getBtnGuardar().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				guardarTarea();
			}
		});

		// Resetear modo edición si el usuario cierra el diálogo con X o ESC
		dlgTareas.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosed(WindowEvent e) {
				tareaEnEdicion = null;
			}
		});

		// Opciones del menú emergente DlgAccionesTareas
		popupAcciones.getItemCompletar().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				alternarEstadoCompletada();
			}
		});

		popupAcciones.getItemEditar().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				abrirEdicionTarea();
			}
		});

		popupAcciones.getItemEliminar().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				eliminarTarea();
			}
		});

		// Filtrar tareas al seleccionar una asignatura en tableAsig (clic repetido quita el filtro)
		vista.getTableAsig().addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				JTable tablaAsig = vista.getTableAsig();
				int fila = tablaAsig.rowAtPoint(e.getPoint());
				if (fila < 0) {
					return;
				}

				if (fila == filaAsignaturaFiltrada) {
					tablaAsig.clearSelection();
					filaAsignaturaFiltrada = -1;
				} else {
					filaAsignaturaFiltrada = fila;
				}
				cargarTablaTareas();
			}
		});
	}

	public void cargarTablaTareas() {
		JTable tablaAsig = vista.getTableAsig();

		if (filaAsignaturaFiltrada >= 0 && filaAsignaturaFiltrada < tablaAsig.getRowCount()) {
			Object valor = tablaAsig.getValueAt(filaAsignaturaFiltrada, 0);
			if (valor instanceof Asignatura) {
				listaTareas = tareaDAO.filtrar((Asignatura) valor);
			} else {
				listaTareas = tareaDAO.listar();
			}
		} else {
			filaAsignaturaFiltrada = -1;
			listaTareas = tareaDAO.listar();
		}

		DefaultTableModel modelo = (DefaultTableModel) vista.getTableTareas().getModel();
		modelo.setRowCount(0);

		for (Tarea tarea : listaTareas) {
			String textoTarea = tarea.isCompletada() ? "✔ " + tarea.getNombre() : tarea.getNombre();
			String textoFecha = (tarea.getFechaEntrega() != null) ? tarea.getFechaEntrega().toString() : "";
			String textoAsignatura = (tarea.getAsignatura() != null) ? tarea.getAsignatura().getNombre() : "";

			modelo.addRow(new Object[] {
				textoTarea,
				textoFecha,
				textoAsignatura,
				"•••"
			});
		}
	}

	private void guardarTarea() {
		DlgTareas dlgTareas = vista.getDlgTareas();

		if (!dlgTareas.validarFormulario()) {
			return;
		}

		String nombre = dlgTareas.getNombre();
		LocalDate fechaEntrega = dlgTareas.getFechaEntrega();
		Object seleccionAsig = dlgTareas.getAsignaturaSeleccionada();

		if (!(seleccionAsig instanceof Asignatura)) {
			JOptionPane.showMessageDialog(dlgTareas,
					"No se pudo identificar la asignatura seleccionada.",
					"Error de selección",
					JOptionPane.ERROR_MESSAGE);
			return;
		}

		Asignatura asignatura = (Asignatura) seleccionAsig;
		boolean exito;

		if (tareaEnEdicion == null) {
			Tarea nuevaTarea = new Tarea(nombre, fechaEntrega, asignatura);
			exito = tareaDAO.insertar(nuevaTarea);
		} else {
			tareaEnEdicion.setNombre(nombre);
			tareaEnEdicion.setFechaEntrega(fechaEntrega);
			tareaEnEdicion.setAsignatura(asignatura);
			exito = tareaDAO.actualizar(tareaEnEdicion);
		}

		if (exito) {
			boolean eraEdicion = (tareaEnEdicion != null);
			tareaEnEdicion = null;
			dlgTareas.dispose();
			cargarTablaTareas();
			notificarCambioTareas();

			JOptionPane.showMessageDialog(vista.getFrame(),
					eraEdicion ? "Tarea actualizada correctamente." : "Tarea creada correctamente.",
					"Éxito",
					JOptionPane.INFORMATION_MESSAGE);
		} else {
			JOptionPane.showMessageDialog(dlgTareas,
					"No se pudo guardar la tarea en la base de datos.",
					"Error de persistencia",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void alternarEstadoCompletada() {
		Tarea tarea = obtenerTareaSeleccionadaPopup();
		if (tarea == null) {
			return;
		}

		boolean nuevoEstado = !tarea.isCompletada();
		if (tareaDAO.actualizarEstadoCompletada(tarea.getId(), nuevoEstado)) {
			cargarTablaTareas();
			notificarCambioTareas();
		} else {
			JOptionPane.showMessageDialog(vista.getFrame(),
					"No se pudo actualizar el estado de la tarea.",
					"Error de persistencia",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void abrirEdicionTarea() {
		Tarea tarea = obtenerTareaSeleccionadaPopup();
		if (tarea == null) {
			return;
		}

		tareaEnEdicion = tarea;
		DlgTareas dlgTareas = vista.getDlgTareas();
		dlgTareas.prepararEdicion(
				vista.getTableAsig(),
				tarea.getNombre(),
				tarea.getFechaEntrega(),
				tarea.getAsignatura());
		dlgTareas.aplicarTema(vista.isModoOscuro());
		dlgTareas.setLocationRelativeTo(vista.getFrame());
		dlgTareas.setVisible(true);
	}

	private void eliminarTarea() {
		Tarea tarea = obtenerTareaSeleccionadaPopup();
		if (tarea == null) {
			return;
		}

		int confirmacion = JOptionPane.showConfirmDialog(vista.getFrame(),
				"¿Seguro que deseas eliminar la tarea \"" + tarea.getNombre() + "\"?",
				"Confirmar eliminación",
				JOptionPane.YES_NO_OPTION,
				JOptionPane.QUESTION_MESSAGE);

		if (confirmacion != JOptionPane.YES_OPTION) {
			return;
		}

		if (tareaDAO.eliminar(tarea.getId())) {
			cargarTablaTareas();
			notificarCambioTareas();
			JOptionPane.showMessageDialog(vista.getFrame(),
					"Tarea eliminada correctamente.",
					"Éxito",
					JOptionPane.INFORMATION_MESSAGE);
		} else {
			JOptionPane.showMessageDialog(vista.getFrame(),
					"No se pudo eliminar la tarea.",
					"Error de persistencia",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private Tarea obtenerTareaSeleccionadaPopup() {
		int fila = vista.getPopupAccionesTareas().getFilaSeleccionada();
		if (fila < 0 || fila >= listaTareas.size()) {
			return null;
		}
		return listaTareas.get(fila);
	}

	private void notificarCambioTareas() {
		if (onTareasCambiadas != null) {
			onTareasCambiadas.run();
		}
	}

	private void configurarRenderizadorTablaTareas() {
		vista.getTableTareas().setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
			private static final long serialVersionUID = 1L;

			@Override
			public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
				JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

				if (column == 0) {
					label.setHorizontalAlignment(JLabel.LEFT);
				} else {
					label.setHorizontalAlignment(JLabel.CENTER);
				}

				if (!isSelected && row >= 0 && row < listaTareas.size()) {
					if (listaTareas.get(row).isCompletada()) {
						label.setForeground(new Color(40, 155, 95));
						label.setFont(new Font("Trebuchet MS", Font.ITALIC, 12));
					} else {
						label.setForeground(table.getForeground());
						label.setFont(new Font("Trebuchet MS", Font.PLAIN, 12));
					}
				}

				if (column == 3 && !isSelected) {
					label.setFont(new Font("Trebuchet MS", Font.BOLD, 14));
				}

				return label;
			}
		});
	}
}