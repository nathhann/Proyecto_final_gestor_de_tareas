package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import dao.AsignaturaDAO;
import dao.TareaDAO;
import modelo.Asignatura;
import modelo.Tarea;
import vista.DlgCrearAsignatura;
import vista.DlgEliminarAsignatura;
import vista.VentanaPrincipal;

public class AsignaturaControlador {

	private VentanaPrincipal vista;
	private AsignaturaDAO asignaturaDAO;
	private TareaDAO tareaDAO;
	private List<Asignatura> listaAsignaturas;

	public AsignaturaControlador(VentanaPrincipal vista) {
		this.vista = vista;
		this.asignaturaDAO = new AsignaturaDAO();
		this.tareaDAO = new TareaDAO();
		this.listaAsignaturas = new ArrayList<>();

		inicializarEventos();
		cargarTablaAsignaturas();
	}

	private void inicializarEventos() {
		DlgCrearAsignatura dlgCrear = vista.getDlgCrearAsignatura();
		DlgEliminarAsignatura dlgEliminar = vista.getDlgEliminarAsignatura();

		ActionListener accionCrear = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				crearAsignatura();
			}
		};

		dlgCrear.getBtnCrear().addActionListener(accionCrear);
		dlgCrear.getTxtNombre().addActionListener(accionCrear);

		dlgEliminar.getBtnEliminar().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				eliminarAsignatura();
			}
		});
	}

	public void cargarTablaAsignaturas() {
		listaAsignaturas = asignaturaDAO.listar();
		List<Tarea> todasLasTareas = tareaDAO.listar();

		DefaultTableModel modelo = (DefaultTableModel) vista.getTableAsig().getModel();
		modelo.setRowCount(0);

		for (Asignatura asignatura : listaAsignaturas) {
			int totalTareas = 0;
			for (Tarea tarea : todasLasTareas) {
				if (tarea.getAsignatura() != null && tarea.getAsignatura().getId() == asignatura.getId()) {
					totalTareas++;
				}
			}
			// Se guarda el objeto Asignatura en la columna 0 (muestra nombre vía toString())
			modelo.addRow(new Object[] { asignatura, totalTareas });
		}
	}

	private void crearAsignatura() {
		DlgCrearAsignatura dlgCrear = vista.getDlgCrearAsignatura();
		String nombre = dlgCrear.getNombre().trim();

		if (nombre.isEmpty()) {
			JOptionPane.showMessageDialog(dlgCrear,
					"Ingresa el nombre de la asignatura.",
					"Campo requerido",
					JOptionPane.WARNING_MESSAGE);
			dlgCrear.getTxtNombre().requestFocus();
			return;
		}

		for (Asignatura existente : listaAsignaturas) {
			if (existente.getNombre().equalsIgnoreCase(nombre)) {
				JOptionPane.showMessageDialog(dlgCrear,
						"Ya existe una asignatura con ese nombre.",
						"Asignatura duplicada",
						JOptionPane.WARNING_MESSAGE);
				return;
			}
		}

		Asignatura nueva = new Asignatura(nombre);
		if (asignaturaDAO.insertar(nueva)) {
			dlgCrear.dispose();
			cargarTablaAsignaturas();
			JOptionPane.showMessageDialog(vista.getFrame(),
					"Asignatura \"" + nombre + "\" creada correctamente.",
					"Éxito",
					JOptionPane.INFORMATION_MESSAGE);
		} else {
			JOptionPane.showMessageDialog(dlgCrear,
					"No se pudo guardar la asignatura en la base de datos.",
					"Error de persistencia",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void eliminarAsignatura() {
		DlgEliminarAsignatura dlgEliminar = vista.getDlgEliminarAsignatura();
		String nombreSeleccionado = dlgEliminar.getClaseSeleccionada();

		if (nombreSeleccionado == null) {
			JOptionPane.showMessageDialog(dlgEliminar,
					"Selecciona una asignatura de la lista para eliminar.",
					"Selección requerida",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		Asignatura asignaturaObjetivo = null;
		for (Asignatura a : listaAsignaturas) {
			if (a.getNombre().equals(nombreSeleccionado)) {
				asignaturaObjetivo = a;
				break;
			}
		}

		if (asignaturaObjetivo == null) {
			return;
		}

		// Verificar si tiene tareas asociadas antes de eliminar
		List<Tarea> tareasAsociadas = tareaDAO.filtrar(asignaturaObjetivo);
		if (!tareasAsociadas.isEmpty()) {
			JOptionPane.showMessageDialog(dlgEliminar,
					"No se puede eliminar \"" + asignaturaObjetivo.getNombre()
							+ "\" porque tiene " + tareasAsociadas.size() + " tarea(s) asociada(s).",
					"Asignatura con tareas",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		int confirmacion = JOptionPane.showConfirmDialog(dlgEliminar,
				"¿Seguro que deseas eliminar la asignatura \"" + asignaturaObjetivo.getNombre() + "\"?",
				"Confirmar eliminación",
				JOptionPane.YES_NO_OPTION,
				JOptionPane.QUESTION_MESSAGE);

		if (confirmacion != JOptionPane.YES_OPTION) {
			return;
		}

		if (asignaturaDAO.eliminar(asignaturaObjetivo.getId())) {
			dlgEliminar.dispose();
			cargarTablaAsignaturas();
			JOptionPane.showMessageDialog(vista.getFrame(),
					"Asignatura eliminada correctamente.",
					"Éxito",
					JOptionPane.INFORMATION_MESSAGE);
		} else {
			JOptionPane.showMessageDialog(dlgEliminar,
					"Ocurrió un error al intentar eliminar la asignatura.",
					"Error de persistencia",
					JOptionPane.ERROR_MESSAGE);
		}
	}
}