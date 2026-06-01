package repositorios;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RepoUsuario {
	
	
	public static boolean verificarUsuario(String usuario, String password){
		
		
		    String query = "SELECT COUNT(*) FROM usuarios WHERE username = ? AND password = ?";
		    
		    try (PreparedStatement stmt = ConectorBD.getConexion().prepareStatement(query)) {
		        stmt.setString(1, usuario);
		        stmt.setString(2, password);
		        
		        ResultSet rs = stmt.executeQuery();
		        rs.next();
		        if (rs.getInt(1) > 0) {
		            return true; // Si el conteo es mayor que 0, el usuario existe
		        }
		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		    
		    return false; // En caso de error, se asume que el usuario no está registrado.
		}

	
	
		
    

}
