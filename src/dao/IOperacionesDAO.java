package dao;

import java.util.List;

public interface IOperacionesDAO<T> {
	boolean insertar(T objeto);
    List<T> listar();
    boolean actualizar(T objeto);
    boolean eliminar(int id);
}
