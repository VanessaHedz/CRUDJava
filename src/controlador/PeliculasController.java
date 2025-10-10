package controlador;

import java.util.*;
import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import dao.PeliculaDAO;

import Models.Pelicula;

@WebServlet("/peliculas")
public class PeliculasController extends HttpServlet{

    private PeliculaDAO dao = new PeliculaDAO();
    
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Pelicula> peliculas = dao.read();
        List<Integer> numeros = Arrays.asList(1,2,3,4,5,6,7,8);
        
        request.setAttribute("peliculas", peliculas);
        request.setAttribute("numeros", numeros);
        
        RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
        rd.forward(request, response);
    }

}