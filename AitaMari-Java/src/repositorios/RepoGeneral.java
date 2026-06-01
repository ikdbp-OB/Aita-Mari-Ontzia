package repositorios;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RepoGeneral {

    public static List<Object[]> obtenerDatosTabla(String nombreTabla) {
        List<Object[]> datos = new ArrayList<>();
        String sql = "SELECT * FROM " + nombreTabla;

        try (Connection con = ConectorBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            int columnas = rs.getMetaData().getColumnCount();
            while (rs.next()) {
                Object[] fila = new Object[columnas];
                for (int i = 0; i < columnas; i++) {
                    fila[i] = rs.getObject(i + 1);
                }
                datos.add(fila);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return datos;
    }

    public static void borrarRegistro1(String nombreTabla, String nombreColumna, String valorId) {
        String sql = "DELETE FROM " + nombreTabla + " WHERE " + nombreColumna + " = ?";
        try (Connection con = ConectorBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, valorId);
            ps.executeUpdate();
            
        } catch (SQLException e) {
            System.err.println("Error al borrar: " + e.getMessage());
        }
    }

	public static void borrarRegistro(String tablaDestino, String columna, String id) {
		// TODO Auto-generated method stub
		
	}
}