import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;

public class BaseDatos {

    public Connection DBConnection(){
        String url = "jdbc:mysql://localhost:3306/crud-peliculas";
        String username = "root";
        String password = "";

        try{

            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("¡Conexión a la base de datos establecida!");
            return conn;

        }catch(SQLException e){
            throw new IllegalStateException("No se pudo conectar a la base :c");
        }

    }

    public List<HashMap<String, Object>> select(String query){

        List<HashMap<String, Object>> result = new ArrayList<>();

        try{
            Connection conn = DBConnection();
            Statement statement = conn.createStatement();
            ResultSet rs = statement.executeQuery(query);

            while (rs.next()) {
                HashMap<String, Object> elemento = new HashMap<>();
                elemento.put("id", rs.getString("id"));
                elemento.put("titulo", rs.getString("titulo"));
                result.add(elemento);
            }

            return result;

        }catch(SQLException e){
            throw new IllegalStateException("Error al hacer la query.");
        }
    }
    
} 
