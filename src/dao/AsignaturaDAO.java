package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import modelo.Asignatura;

public class AsignaturaDAO implements IOperacionesDAO<Asignatura> {
    private Connection conexion;

    public AsignaturaDAO() {
        this.conexion = ConexionDB.getInstancia().getConexion();
    }

    @Override
    public boolean insertar(Asignatura asignatura) {
        String sql = "INSERT INTO dbo.asignatura (nombre) VALUES (?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, asignatura.getNombre());
            int filasAfectadas = ps.executeUpdate();

            if (filasAfectadas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        asignatura.setId(rs.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error al insertar asignatura: " + e.getMessage());
        }
        return false;
    }

    @Override
    public List<Asignatura> listar() {
        List<Asignatura> lista = new ArrayList<>();
        String sql = "SELECT id, nombre FROM dbo.asignatura ORDER BY nombre ASC";

        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Asignatura asignatura = new Asignatura(
                    rs.getInt("id"),
                    rs.getString("nombre")
                );
                lista.add(asignatura);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar asignaturas: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public boolean actualizar(Asignatura asignatura) {
        String sql = "UPDATE dbo.asignatura SET nombre = ? WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, asignatura.getNombre());
            ps.setInt(2, asignatura.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar asignatura: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM dbo.asignatura WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar asignatura: " + e.getMessage());
        }
        return false;
    }

    public Asignatura buscarPorId(int id) {
        String sql = "SELECT id, nombre FROM dbo.asignatura WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Asignatura(
                        rs.getInt("id"),
                        rs.getString("nombre")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar asignatura por ID: " + e.getMessage());
        }
        return null;
    }
}