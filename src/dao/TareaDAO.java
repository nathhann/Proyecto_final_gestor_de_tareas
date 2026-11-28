package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import modelo.Asignatura;
import modelo.Tarea;

public class TareaDAO implements IOperacionesDAO<Tarea> {
    private Connection conexion;

    private static final String SELECT_BASE =
        "SELECT t.id, t.nombre, t.fecha_entrega, t.completada, " +
        "a.id AS asignatura_id, a.nombre AS asignatura_nombre " +
        "FROM dbo.tarea t " +
        "INNER JOIN dbo.asignatura a ON t.asignatura_id = a.id ";

    public TareaDAO() {
        this.conexion = ConexionDB.getInstancia().getConexion();
    }

    @Override
    public boolean insertar(Tarea tarea) {
        String sql = "INSERT INTO dbo.tarea (nombre, fecha_entrega, completada, asignatura_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, tarea.getNombre());
            ps.setDate(2, Date.valueOf(tarea.getFechaEntrega()));
            ps.setBoolean(3, tarea.isCompletada());
            ps.setInt(4, tarea.getAsignatura().getId());

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        tarea.setId(rs.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error al insertar tarea: " + e.getMessage());
        }
        return false;
    }

    @Override
    public List<Tarea> listar() {
        List<Tarea> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY t.completada ASC, t.fecha_entrega ASC";

        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearTarea(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar tareas: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public boolean actualizar(Tarea tarea) {
        String sql = "UPDATE dbo.tarea SET nombre = ?, fecha_entrega = ?, completada = ?, asignatura_id = ? WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, tarea.getNombre());
            ps.setDate(2, Date.valueOf(tarea.getFechaEntrega()));
            ps.setBoolean(3, tarea.isCompletada());
            ps.setInt(4, tarea.getAsignatura().getId());
            ps.setInt(5, tarea.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar tarea: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM dbo.tarea WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar tarea: " + e.getMessage());
        }
        return false;
    }

    public boolean actualizarEstadoCompletada(int id, boolean completada) {
        String sql = "UPDATE dbo.tarea SET completada = ? WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setBoolean(1, completada);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar estado de tarea: " + e.getMessage());
        }
        return false;
    }

    public List<Tarea> filtrar(Asignatura asignatura) {
        List<Tarea> lista = new ArrayList<>();
        String sql = SELECT_BASE + "WHERE t.asignatura_id = ? ORDER BY t.completada ASC, t.fecha_entrega ASC";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, asignatura.getId());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearTarea(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al filtrar tareas por asignatura: " + e.getMessage());
        }
        return lista;
    }

    public List<Tarea> filtrar(boolean completada) {
        List<Tarea> lista = new ArrayList<>();
        String sql = SELECT_BASE + "WHERE t.completada = ? ORDER BY t.fecha_entrega ASC";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setBoolean(1, completada);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearTarea(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al filtrar tareas por estado: " + e.getMessage());
        }
        return lista;
    }

    public List<Tarea> filtrar(Asignatura asignatura, boolean completada) {
        List<Tarea> lista = new ArrayList<>();
        String sql = SELECT_BASE + "WHERE t.asignatura_id = ? AND t.completada = ? ORDER BY t.fecha_entrega ASC";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, asignatura.getId());
            ps.setBoolean(2, completada);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearTarea(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al filtrar tareas por asignatura y estado: " + e.getMessage());
        }
        return lista;
    }

    public List<Tarea> filtrar(LocalDate fechaEntrega) {
        List<Tarea> lista = new ArrayList<>();
        String sql = SELECT_BASE + "WHERE t.fecha_entrega = ? ORDER BY t.completada ASC, t.nombre ASC";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(fechaEntrega));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearTarea(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al filtrar tareas por fecha: " + e.getMessage());
        }
        return lista;
    }

    private Tarea mapearTarea(ResultSet rs) throws SQLException {
        Asignatura asignatura = new Asignatura(
            rs.getInt("asignatura_id"),
            rs.getString("asignatura_nombre")
        );

        return new Tarea(
            rs.getInt("id"),
            rs.getString("nombre"),
            rs.getDate("fecha_entrega").toLocalDate(),
            rs.getBoolean("completada"),
            asignatura
        );
    }
}