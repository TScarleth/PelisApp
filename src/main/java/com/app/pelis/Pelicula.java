package com.app.pelis;

public class Pelicula {
    private int id;
    public String titulo;
    public int año;
    public String director;
    public String genero;
    public String sinopsis;

    public Pelicula(
        int id, 
        String titulo, 
        int año, 
        String director,
        String genero,
        String sinopsis
    ){
        this.id = id;
        this.titulo = titulo;
        this.año = año;
        this.director = director;
        this.genero = genero;
        this.sinopsis = sinopsis;
    }
    
    public int getId(){
        return id;
    }
}
