package model;

public class Pelicula {

    String nombre;
    String precio;
    String id;
    String actorPrincipal;
    String genero;
    String duracion;

    public Pelicula(){}

    public Pelicula(String nombre, String precio, String id, String actorPrincipal, String genero, String duracion){

        this.nombre = nombre;
        this.precio = precio;
        this.id = id;
        this.actorPrincipal = actorPrincipal;
        this.genero = genero;
        this.duracion = duracion;
    }

    public String getNombre(){
        return nombre;
    }

    public String getPrecio(){
        return precio;
    }

    public String getId(){
        return id;
    }

    public String getActor(){
        return actorPrincipal;
    }

    public String getGenero(){
        return genero;
    }

    public String getDuracion(){
        return duracion;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setPrecio(String precio){
        this.precio = precio;
    }

    public void setId(String id){
        this.id = id;
    }

    public void setActor(String actorPrincipal){

    }

    public void setGenero(String genero){
        this.genero = genero;
    }

    public void setDuracion(String duracion){
        this.duracion = duracion;
    }

    @Override
    public String toString(){
        return nombre+","+precio+","+id+","+actorPrincipal+","+genero+","+duracion;
    }

}
