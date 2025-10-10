import Models.Pelicula;
import dao.PeliculaDAO;
import java.util.*;
import controlador.PeliculasController;

public class App{
    public static void main(String[] args) throws Exception {

        PeliculaDAO dao = new PeliculaDAO();
        dao.read();
        
    }
}
