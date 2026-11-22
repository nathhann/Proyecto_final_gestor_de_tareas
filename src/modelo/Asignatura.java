package modelo;

public class Asignatura extends EntidadBase {
    private String nombre;

    public Asignatura() {
        super();
    }

    public Asignatura(String nombre) {
        super();
        this.nombre = nombre;
    }

    public Asignatura(int id, String nombre) {
        super(id);
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}