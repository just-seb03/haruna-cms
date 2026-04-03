package model;

public class Musica {

    String nombre;
    String precio;
    String id;
    String interprete;
    String edicion;
    String numeroDeCanciones;

    public Musica(){}

    public Musica(String nombre, String precio, String id, String interprete, String edicion, String numeroDeCanciones){
        this.nombre = nombre;
        this.precio = precio;
        this.id = id;
        this.interprete = interprete;
        this.edicion = edicion;
        this.numeroDeCanciones = numeroDeCanciones;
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

    public String getInterprete(){
        return interprete;
    }

    public String getEdicion(){
        return edicion;
    }

    public String getCanciones(){
        return numeroDeCanciones;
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

    public void setInterprete(String interprete){
        this.interprete = interprete;
    }

    public void setEdicion(String edicion){
        this.edicion = edicion;
    }

    public void setCanciones(String numeroDeCanciones){
        this.numeroDeCanciones = numeroDeCanciones;
    }

    @Override
    public String toString(){
        return nombre+","+precio+","+id+","+interprete+","+edicion+","+numeroDeCanciones;
    }

}
