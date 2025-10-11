package controlador;

import java.util.*;
import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import dao.PeliculaDAO;
import com.google.gson.Gson;

import Models.Pelicula;

@WebServlet("/peliculas")
public class PeliculasController extends HttpServlet{

    private PeliculaDAO dao = new PeliculaDAO();
    Gson gson = new Gson();


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        
        //Lista de todas las películas de la tabla
        List<Pelicula> peliculas = dao.read();
        request.setAttribute("peliculas", peliculas);
        RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
        rd.forward(request, response);
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{

        String id = request.getParameter("id");
        String action = request.getParameter("action");

        System.out.println("----------------------------------ID: " + id);
        System.out.println("----------------------------------ACTION: " + action);
        
        //mostrar la info de una película
        Pelicula pelicula = dao.readMovie(Integer.valueOf(id));

        try{
            
            String json = gson.toJson(pelicula);

            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().write(json);
            
        }catch(IOException e){
            e.printStackTrace();
        }

    }

}