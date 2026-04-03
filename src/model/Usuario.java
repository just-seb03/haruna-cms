package model;
import java.util.ArrayList;

public class Usuario {

    Admin admin = new Admin();
    Contenido contenido = new Contenido();

    String nombre;
    String contraseña;
    String correo;
    String biografia;
    ArrayList<Pelicula> listaDePeliculas;
    ArrayList<Musica> listaDeMusica;
    ArrayList<Comic> listaDeComics;
    ArrayList<String> listaDeDeseos;
    ArrayList<Usuario> listaDeAmigos;
    String indicePelis;
    String indiceAlbums;
    String indiceComics;
    String indiceAmigos;


    public Usuario(String nombre, String contraseña, String correo, String biografia){
        this.nombre = nombre;
        this.contraseña = contraseña;
        this.correo = correo;
        this.biografia = biografia;
        this.listaDePeliculas = new ArrayList<Pelicula>();
        this.listaDeMusica = new ArrayList<Musica>();
        this.listaDeComics = new ArrayList<Comic>();
        this.listaDeDeseos = new ArrayList<String>();
        this.listaDeAmigos = new ArrayList<Usuario>();
    }

    public String getNombre(){
        return nombre;
    }

    public String getContraseña(){
        return contraseña;
    }

    public String getCorreo(){
        return correo;
    }

    public String getBiografia(){
        return biografia;
    }

    public String getIndicePelis(){
        return indicePelis;
    }

    public String getIndiceAlbums(){
        return indiceAlbums;
    }

    public String getIndiceComics(){
        return indiceComics;
    }

    public String getIndiceAmigos(){
        return indiceAmigos;
    }

    public ArrayList<Pelicula> getPeliculas(){
        return listaDePeliculas;
    }

    public ArrayList<Musica> getMusica(){
        return listaDeMusica;
    }

    public ArrayList<Comic> getComics(){
        return listaDeComics;
    }

    public ArrayList<String> getDeseos(){
        return listaDeDeseos;
    }

    public ArrayList<Usuario> getAmigos(){
        return listaDeAmigos;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setContraseña(String contraseña){
        this.contraseña = contraseña;
    }

    public void setCorreo(String correo){
        this.correo = correo;
    }

    public void setBiografia(String biografia){
        this.biografia = biografia;
    }

    public void setPeliculas(ArrayList<Pelicula> listaDPeliculas){
        this.listaDePeliculas = listaDPeliculas;
    }

    public void setMusica(ArrayList<Musica> listaDeMusica){
        this.listaDeMusica = listaDeMusica;
    }

    public void setComics(ArrayList<Comic> listaDeComics){
        this.listaDeComics = listaDeComics;
    }

    public void setDeseos(ArrayList<String> listaDeDeseos){
        this.listaDeDeseos = listaDeDeseos;
    }

    public void setAmigos(ArrayList<Usuario> listaDeAmigos){
        this.listaDeAmigos = listaDeAmigos;
    }

    public void setIndicePelis(String indicePelis){
        this.indicePelis = indicePelis;
    }

    public void setIndiceAlbums(String indiceAlbums){
        this.indiceAlbums = indiceAlbums;
    }

    public void setIndiceComis(String indiceComics){
        this.indiceComics = indiceComics;
    }

    public void setIndiceAmigos(String indiceAmigos){
        this.indiceAmigos = indiceAmigos;
    }


    public void comprarPelicula(String nombre){
        for(int i=0; i<contenido.getPeliculas().size(); i++){
            Pelicula peliculaActual = contenido.getPeliculas().get(i);
            if (peliculaActual.getNombre().equals(nombre)) {
                listaDePeliculas.add(peliculaActual);
                System.out.println("Has adquirido "+peliculaActual.getNombre());
            }
        }
    }

    public void comprarMusica(String nombre){
        for(int i=0; i<contenido.getMusicas().size(); i++){
            Musica albumActual = contenido.getMusicas().get(i);
            if (albumActual.getNombre().equals(nombre)) {
                listaDeMusica.add(albumActual);
                System.out.println("Has adquirido "+albumActual.getNombre());
            }
        }
    }

    public void comprarComic(String nombre){
        for(int i=0; i<contenido.getComics().size(); i++){
            Comic comicActual = contenido.getComics().get(i);
            if (comicActual.getNombre().equals(nombre)) {
                listaDeComics.add(comicActual);
                System.out.println("Has adquirido "+comicActual.getNombre());
            }
        }
    }

    public void usarPelicula(String nombre){
        for(int i=0; i<listaDePeliculas.size(); i++){
            Pelicula peliculaActual = listaDePeliculas.get(i);
            if (peliculaActual.getNombre().equals(nombre)) {
                System.out.println("Se esta reproduciendo "+peliculaActual.getNombre());
            }
        }
    }

    public void usarMusica(String nombre){
        for(int i=0; i<listaDeMusica.size(); i++){
            Musica albumActual = listaDeMusica.get(i);
            if (albumActual.getNombre().equals(nombre)) {
                System.out.println("Se esta reproduciendo "+albumActual.getNombre());
            }
        }
    }

    public void usarComic(String nombre){
        for(int i=0; i<listaDeComics.size(); i++){
            Comic comicActual = listaDeComics.get(i);
            if (comicActual.getNombre().equals(nombre)) {
                System.out.println("Se esta reproduciendo "+comicActual.getNombre());
            }
        }
    }

    public void agregarDeseoPelicula(String nombre){
        for(int i=0; i<contenido.getPeliculas().size(); i++){
            Pelicula peliculaActual = contenido.getPeliculas().get(i);
            if (peliculaActual.getNombre().equals(nombre)) {
                listaDeDeseos.add(nombre);
                System.out.println("Has agregado "+nombre+" a tu lista de deseos");
            }
        }
    }

    public void agregarDeseoMusica(String nombre){
        for(int i=0; i<contenido.getMusicas().size(); i++){
            Musica albumActual = contenido.getMusicas().get(i);
            if (albumActual.getNombre().equals(nombre)) {
                listaDeDeseos.add(nombre);
                System.out.println("Has agregado "+nombre+" a tu lista de deseos");
            }
        }
    }

    public void agregarDeseoComic(String nombre){
        for(int i=0; i<contenido.getComics().size(); i++){
            Comic comicActual = contenido.getComics().get(i);
            if (comicActual.getNombre().equals(nombre)) {
                listaDeDeseos.add(nombre);
                System.out.println("Has agregado "+nombre+" a tu lista de deseos");
            }
        }
    }

    public void eliminarDeseo(String nombre){
        for(int i=0; i<listaDeDeseos.size(); i++){
            if (listaDeDeseos.get(i).equals(nombre)) {
                listaDeDeseos.remove(i);
                System.out.println("Has eliminado "+nombre+" de tu lista de deseos");
            }
        }
    }

    public void agregarAmigo(String nombre){
        for(int i=0; i<admin.getBaseDeUsuarios().size(); i++){
            Usuario usuarioActual = admin.getBaseDeUsuarios().get(i);
            if (usuarioActual.getNombre().equals(nombre)) {
                listaDeAmigos.add(usuarioActual);
                System.out.println("Has añadido a "+usuarioActual.getNombre()+" a tu lista de amigos");
            }
        }
    }

    public void eliminarAmigo(String nombre){
        for(int i=0; i<listaDeAmigos.size(); i++){
            if (listaDeAmigos.get(i).getNombre().equals(nombre)) {
                listaDeAmigos.remove(i);
                System.out.println("Has eliminado a "+nombre+" de tu lista de amigos");
            }
        }
    }

    public void regalarPelicula(String nombre, String usuario){
        for(int i=0; i<contenido.getPeliculas().size(); i++){
            Pelicula peliculaActual = contenido.getPeliculas().get(i);
            if (peliculaActual.getNombre().equals(nombre)) {
                for(int z=0; z<admin.getBaseDeUsuarios().size(); z++){
                    Usuario usuarioActual = admin.getBaseDeUsuarios().get(i);
                    if (usuarioActual.getNombre().equals(usuario)) {
                        usuarioActual.getPeliculas().add(peliculaActual);
                        System.out.println("Le has regalado "+peliculaActual.getNombre()+" a "+usuarioActual.getNombre());
                    }
                }
            }
        }
    }

    public void buscarNombre(String nombre){
        ArrayList<String> listaDeResultados = new ArrayList<String>();
        for(int i=0; i<contenido.getPeliculas().size(); i++){
            String peliculaActual = contenido.getPeliculas().get(i).getNombre();
            if (peliculaActual.contains(nombre)) {
                listaDeResultados.add(peliculaActual);
            }
        }
        for(int i=0; i<contenido.getMusicas().size(); i++){
            String albumActual = contenido.getMusicas().get(i).getNombre();
            if (albumActual.contains(nombre)) {
                listaDeResultados.add(albumActual);
            }
        }
        for(int i=0; i<contenido.getComics().size(); i++){
            String comicActual = contenido.getComics().get(i).getNombre();
            if (comicActual.contains(nombre)) {
                listaDeResultados.add(comicActual);
            }
        }

        System.out.println("Resultados de busqueda");
        System.out.println(listaDeResultados);
    }

    public void buscarParticipante(String nombre){
        ArrayList<String> listaDeResultados = new ArrayList<String>();
        for(int i=0; i<contenido.getPeliculas().size(); i++){
            Pelicula participanteActual = contenido.getPeliculas().get(i);
            if (participanteActual.getActor().contains(nombre)) {
                listaDeResultados.add(participanteActual.getNombre());
            }
        }
        for(int i=0; i<contenido.getMusicas().size(); i++){
            Musica participanteActual = contenido.getMusicas().get(i);
            if (participanteActual.getInterprete().contains(nombre)) {
                listaDeResultados.add(participanteActual.getNombre());
            }
        }
        for(int i=0; i<contenido.getComics().size(); i++){
            Comic participanteActual = contenido.getComics().get(i);
            if (participanteActual.getAutor().contains(nombre)) {
                listaDeResultados.add(participanteActual.getNombre());
            }
        }
        System.out.println("Lista de resultados por autor");
        System.out.println(listaDeResultados);
    }

    @Override
    public String toString(){
        return nombre+","+contraseña+","+correo+","+biografia+","+indicePelis+","+indiceAlbums+","+indiceComics+","+indiceAmigos;
    }
}