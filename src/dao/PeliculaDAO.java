package dao;

import Models.Pelicula;

import java.sql.*;
import java.util.*;

public class PeliculaDAO {

    private String url = "jdbc:mysql://localhost:3306/crud-peliculas";
    private String username = "root";
    private String password = "";

    public PeliculaDAO(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            throw new RuntimeException();
        }
    }

    public Pelicula readMovie(Integer id){
        Pelicula pelicula = new Pelicula();

        try(Connection conn = DriverManager.getConnection(url, username, password)){
            PreparedStatement statement = conn.prepareStatement("SELECT * FROM catalogo WHERE id = ?");
            statement.setInt(1, id);
            ResultSet rs = statement.executeQuery();
            while(rs.next()){
                pelicula.setId(Integer.parseInt(rs.getString("id")));
                pelicula.setTitulo(rs.getString("titulo"));
                pelicula.setTipo(rs.getString("tipo"));
                pelicula.setGenero(rs.getString("genero"));
                pelicula.setAnio(rs.getInt("anio"));
                pelicula.setPlataforma(rs.getString("plataforma"));
            }

            return pelicula;
            
        }catch(SQLException e){
            e.printStackTrace();
            return null;
        }
    }    

    //Create
    public void create(Pelicula pelicula){
        try(Connection conn = DriverManager.getConnection(url, username, password)){
            PreparedStatement statement = conn.prepareStatement("INSERT INTO catalogo (titulo,tipo,genero,anio,plataforma) VALUES(?,?,?,?,?)");

            statement.setString(1, pelicula.getTitulo());
            statement.setString(2, pelicula.getTipo());
            statement.setString(3, pelicula.getGenero());
            statement.setInt(4, pelicula.getAnio());
            statement.setString(5, pelicula.getPlataforma());

            statement.executeUpdate();
            System.out.println("Se creó la película.");

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    //Read
    public List<Pelicula> read(){
        List<Pelicula> peliculas = new ArrayList<>();
        
        try(Connection conn = DriverManager.getConnection(url, username, password)){
            Statement statement = conn.createStatement();
            ResultSet rs = statement.executeQuery("SELECT * FROM catalogo");

            while (rs.next()) {
                Pelicula pelicula = new Pelicula();
                pelicula.setId(rs.getInt("id"));
                pelicula.setTitulo(rs.getString("titulo"));
                pelicula.setTipo(rs.getString("tipo"));
                pelicula.setGenero(rs.getString("genero"));
                pelicula.setAnio(rs.getInt("anio"));
                pelicula.setPlataforma(rs.getString("plataforma"));

                peliculas.add(pelicula);
            }

            return peliculas;

        }catch(SQLException e){
            e.printStackTrace();
            throw new IllegalStateException("Error al leer las películas.", e);
        }

    }

    //Update
    public void update(Pelicula pelicula){
        try(Connection conn = DriverManager.getConnection(url, username, password)){
            PreparedStatement statement = conn.prepareStatement("UPDATE catalogo SET titulo = ?, tipo = ?, genero = ?, anio = ?, plataforma = ? WHERE id = ?");

            statement.setString(1, pelicula.getTitulo());
            statement.setString(2, pelicula.getTipo());
            statement.setString(3, pelicula.getGenero());
            statement.setInt(4, pelicula.getAnio());
            statement.setString(5, pelicula.getPlataforma());
            statement.setInt(6, pelicula.getId());

            statement.executeUpdate();
            System.out.println("Se editó la película.");

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    //Delete
    public void delete(int id){
        try(Connection conn = DriverManager.getConnection(url, username, password)){

            PreparedStatement statement = conn.prepareStatement("DELETE FROM catalogo WHERE id = ?");
            statement.setInt(1, id);
            statement.executeUpdate();
            System.out.println("Se editó la película.");
            
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}
