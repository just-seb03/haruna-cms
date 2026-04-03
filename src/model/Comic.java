package model;

public class Comic {

    String nombre;
    String precio;
    String id;
    String autor;
    String numeroDePaginas;
    String editorial;

    public Comic(){}

    public Comic(String nombre, String precio, String id, String autor, String numeroDePaginas, String editorial){
        this.nombre = nombre;
        this.precio = precio;
        this.id = id;
        this.autor = autor;
        this.numeroDePaginas = numeroDePaginas;
        this.editorial = editorial;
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

    public String getAutor(){
        return autor;
    }

    public String getPaginas(){
        return numeroDePaginas;
    }

    public String getEditorial(){
        return editorial;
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

    public void setAutor(String autor){
        this.autor = autor;
    }

    public void setPaginas(String numeroDePaginas){
        this.numeroDePaginas = numeroDePaginas;
    }

    public void setEditorial(String editorial){
        this.editorial = editorial;
    }

    @Override
    public String toString(){
        return nombre+","+precio+","+id+","+autor+","+numeroDePaginas+","+editorial;
    }
}
