package modelo;

import java.time.LocalDate;

public class Tarea extends EntidadBase {
    private String nombre;
    private LocalDate fechaEntrega;
    private boolean completada;
    private Asignatura asignatura;

    public Tarea() {
        super();
    }

    public Tarea(String nombre, LocalDate fechaEntrega, Asignatura asignatura) {
        super();
        this.nombre = nombre;
        this.fechaEntrega = fechaEntrega;
        this.asignatura = asignatura;
        this.completada = false;
    }

    public Tarea(int id, String nombre, LocalDate fechaEntrega, boolean completada, Asignatura asignatura) {
        super(id);
        this.nombre = nombre;
        this.fechaEntrega = fechaEntrega;
        this.completada = completada;
        this.asignatura = asignatura;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }

    public Asignatura getAsignatura() {
        return asignatura;
    }

    public void setAsignatura(Asignatura asignatura) {
        this.asignatura = asignatura;
    }

    @Override
    public String toString() {
        String estado = completada ? "[Completada]" : "[Pendiente]";
        String nombreAsignatura = (asignatura != null) ? asignatura.getNombre() : "Sin asignatura";
        return estado + " " + nombre + " (" + nombreAsignatura + " - Entrega: " + fechaEntrega + ")";
    }
}