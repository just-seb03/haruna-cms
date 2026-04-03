package model;

import java.util.ArrayList;

public class Contenido {

    ArrayList<Pelicula> peliculas;
    ArrayList<Musica> musicas;
    ArrayList<Comic> comics;

    public Contenido(){
        this.peliculas = new ArrayList<Pelicula>();
        this.musicas = new ArrayList<Musica>();
        this.comics = new ArrayList<Comic>();
    }

    public ArrayList<Pelicula> getPeliculas(){
        return peliculas;
    }

    public ArrayList<Musica> getMusicas(){
        return musicas;
    }

    public ArrayList<Comic> getComics(){
        return comics;
    }

    public void setPeliculas(ArrayList<Pelicula> peliculas){
        this.peliculas = peliculas;
    }

    public void setMusica(ArrayList<Musica> musicas){
        this.musicas = musicas;
    }

    public void setComics(ArrayList<Comic> comics){
        this.comics = comics;
    }
    
    
}
