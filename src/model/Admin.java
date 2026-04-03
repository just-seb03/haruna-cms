package model;

import java.util.ArrayList;

public class Admin {

    private static Admin instancia;
    String nombre;
    String contraseña;
    ArrayList<Contenido> baseDeDatos;
    ArrayList<Usuario> baseDeUsuarios;

    public static synchronized Admin obtenerInstancia() {
        if (instancia == null) {
            instancia = new Admin();
        }
        return instancia;
    }
    public Admin(){
        this.baseDeDatos = new ArrayList<Contenido>();
        this.baseDeUsuarios = new ArrayList<Usuario>();
    }

    public Admin(String nombre, String contraseña){
        this.nombre = nombre;
        this.contraseña = contraseña;
        this.baseDeDatos = new ArrayList<Contenido>();
        this.baseDeUsuarios = new ArrayList<Usuario>();
    }

    public String getNombre(){
        return nombre;
    }

    public String getContraseña(){
        return contraseña;
    }

    public ArrayList<Contenido> getBaseDeDatos(){
        return baseDeDatos;
    }

    public ArrayList<Usuario> getBaseDeUsuarios(){
        return baseDeUsuarios;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setContraseña(String contraseña){
        this.contraseña = contraseña;
    }

    public void setBaseDeDatos(ArrayList<Contenido> baseDeDatos){
        this.baseDeDatos = baseDeDatos;
    }

    public void setBaseDeUsuarios(ArrayList<Usuario> baseDeUsuarios){
        this.baseDeUsuarios = baseDeUsuarios;
    }

    public void agregarPelicula(String nombre, String precio, String id, String actorPrincipal, String genero, String duracion){
        baseDeDatos.get(0).getPeliculas().add(new Pelicula(nombre, precio, id, actorPrincipal, genero, duracion));
        System.out.println(nombre+" se ah añadido a la base de datos");
    }

    public void agregarMusica(String nombre, String precio, String id, String interprete, String edicion, String numeroDeCanciones){
        baseDeDatos.get(0).getMusicas().add(new Musica(nombre, precio, id, interprete, edicion, numeroDeCanciones));
    }

    public void agregarComic(String nombre, String precio, String id, String autor, String numeroDePaginas, String editorial){
        baseDeDatos.get(0).getComics().add(new Comic(nombre, precio, id, autor, numeroDePaginas, editorial));
    }

    public void eliminarPelicula(String nombre){
        for(int i=0; i<baseDeDatos.get(0).getPeliculas().size(); i++){
            Pelicula peliculaActual = baseDeDatos.get(0).getPeliculas().get(i);
            if (peliculaActual.getNombre().equals(nombre)) {
                baseDeDatos.get(0).getPeliculas().remove(peliculaActual);
            }
        }
    }

    public void eliminarMusica(String nombre){
        for(int i=0; i<baseDeDatos.get(0).getMusicas().size(); i++){
            Musica albumActual = baseDeDatos.get(0).getMusicas().get(i);
            if (albumActual.getNombre().equals(nombre)) {
                baseDeDatos.get(0).getMusicas().remove(albumActual);
            }
        }
    }

    public void eliminarComic(String nombre){
        for(int i=0; i<baseDeDatos.get(0).getComics().size(); i++){
            Comic comicActual = baseDeDatos.get(0).getComics().get(i);
            if (comicActual.getNombre().equals(nombre)) {
                baseDeDatos.get(0).getComics().remove(comicActual);
            }
        }
    }
}
