package Models;

public class Pelicula {
    private Integer id; 
    private String titulo; 
    private String tipo; 
    private String genero;
    private int anio;
    private String plataforma;

    public Pelicula(){}

    public Pelicula(String titulo, String tipo, String genero, int anio, String plataforma){
        this.titulo = titulo;
        this.tipo = tipo;
        this.genero = genero;        
        this.anio = anio;
        this.plataforma = plataforma;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public String getTipo(){
        return tipo;
    }

    public void setTipo(String tipo){
        this.tipo = tipo;
    }

    public String getGenero(){
        return genero;
    }

    public void setGenero(String genero){
        this.genero = genero;
    }

    public int getAnio(){
        return anio;
    }

    public void setAnio(int anio){
        this.anio = anio;
    }

    public String getPlataforma(){
        return plataforma;
    }

    public void setPlataforma(String plataforma){
        this.plataforma = plataforma;
    }

}
