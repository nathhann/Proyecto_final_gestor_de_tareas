package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static ConexionDB instancia;
    private Connection conexion;

    private static final String DRIVER = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=gestor_de_tareas;integratedSecurity=true;encrypt=true;trustServerCertificate=true;loginTimeout=3;";
    private static final String USUARIO = "";
    private static final String CONTRASENA = "";

    private ConexionDB() {
        try {
            Class.forName(DRIVER);
            this.conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
            System.out.println("Conexión establecida con SQL Server.");
        } catch (ClassNotFoundException e) {
            System.err.println("Error crítico: No se encontró el driver JDBC (" + DRIVER + ").");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Error al conectar con SQL Server: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static synchronized ConexionDB getInstancia() {
        try {
            if (instancia == null || instancia.conexion == null || instancia.conexion.isClosed()) {
                instancia = new ConexionDB();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return instancia;
    }

    public Connection getConexion() {
        return conexion;
    }

    public void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                System.out.println("Conexión a SQL Server cerrada.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}