package repositorios;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectorBD {
    private static Connection conexion;

    public static Connection getConexion() {
        // Automatically connect if connection is null or closed
        try {
            if (conexion == null || conexion.isClosed()) {
                conectar();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return conexion;
    }

    public static void conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection("jdbc:mysql://localhost:3306/aita_mari", "root", "1daw3_bbdd");
            System.out.println("Conexion establecida");
        } catch (Exception e) {
            System.out.println("Error en la conexion: " + e.getMessage());
        }
    }

    public static void cerrarConexion() throws SQLException {
        if (conexion != null) {
            conexion.close();
        }
    }
}