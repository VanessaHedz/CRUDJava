package controlador;

import java.util.*;
import java.util.stream.Gatherer.Integrator;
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

        Integer id = Integer.parseInt(request.getParameter("id"));

        System.out.println("ID: " + id);

        String action = request.getParameter("action");

        switch(action){
            case "create": 

                try {
                    dao.create(obtenerDatos(request));
                    
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.getWriter().write("{\"success\": " + true + "}");                    
                } catch (Exception e) {
                    e.printStackTrace();

                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.getWriter().write("{\"success\": " + false + "}");
                }
                break;

            case "read": 
                mostrarPelicula(response, id);
                break;

            case "edit": 
                mostrarPelicula(response, id);
                break;
            
            case "update": 
                Pelicula updatePelicula = dao.readMovie(id);

                Pelicula tempUpdate = obtenerDatos(request);
                
                updatePelicula.setAnio(tempUpdate.getAnio());
                updatePelicula.setTipo(tempUpdate.getTipo());
                updatePelicula.setGenero(tempUpdate.getGenero());
                updatePelicula.setPlataforma(tempUpdate.getPlataforma());
                updatePelicula.setTitulo(tempUpdate.getTitulo());

                try{
                    dao.update(updatePelicula);

                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.getWriter().write("{\"success\": " + true + "}");
                }catch(Exception e){
                    e.printStackTrace();

                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.getWriter().write("{\"success\": " + false + "}");
                }

                break;

            case "delete":  
                try{
                    dao.delete(id);
                }catch(Exception e){
                    e.printStackTrace();
                }
                break;

            default:
                System.out.println("Se activó la opción default.");
                break;
        }
        
    }

    protected void mostrarPelicula(HttpServletResponse response, Integer id){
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

    protected Pelicula obtenerDatos(HttpServletRequest request){
        
        //Parámetos del formulario
        String titulo = request.getParameter("titulo");
        String tipo = request.getParameter("formato");
        String plataforma = request.getParameter("plataforma");
        String genero = request.getParameter("genero");
        Integer anio = Integer.parseInt(request.getParameter("anio"));

        Pelicula peli = new Pelicula(titulo, tipo, genero, anio, plataforma);
        
        return peli;
    }

}