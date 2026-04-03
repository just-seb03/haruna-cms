package model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

import javax.swing.JOptionPane;


public class Data {

    private String linea;
    private String partes[] = null;
    ArrayList<Usuario> baseDeUsuarios;
    ArrayList<Contenido> baseDeDatos;
    ArrayList<Admin> listaDeAdmins;

    public Data() {
        baseDeUsuarios = new ArrayList<>();
        baseDeDatos = new ArrayList<>();
        listaDeAdmins = new ArrayList<>();
        baseDeDatos.add(new Contenido());
    }

    public void leerPelis(String ruta1){
        try{
            BufferedReader lector = new BufferedReader(new FileReader(ruta1));
            while ((linea = lector.readLine()) != null) {
                partes = linea.split(",");
                String nombre = partes[0];
                String precio = partes[1];
                String id = partes[2];
                String actor = partes[3];
                String genero = partes[4];
                String duracion = partes[5];

                baseDeDatos.get(0).getPeliculas().add(new Pelicula(nombre, precio, id, actor, genero, duracion));
            }
            lector.close();
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, e, ruta1, 0);
        }
    }

    public void leerMusica(String ruta2){
        try{
             BufferedReader lector = new BufferedReader(new FileReader(ruta2));
            while ((linea = lector.readLine()) !=null) {
                partes = linea.split(",");
                String nombre = partes[0];
                String precio = partes[1];
                String id = partes[2];
                String interprete = partes[3];
                String edicion = partes[4];
                String canciones = partes[5];

                baseDeDatos.get(0).getMusicas().add(new Musica(nombre, precio, id, interprete, edicion, canciones));
            }
            lector.close();
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, e, ruta2, 0);
        }

    }

    public void leerComics(String ruta3){
        try{
            BufferedReader lector = new BufferedReader(new FileReader(ruta3));
            while ((linea = lector.readLine()) != null) {
                partes = linea.split(",");
                String nombre = partes[0];
                String precio = partes[1];
                String id = partes[2];
                String autor = partes[3];
                String paginas = partes[4];
                String editorial = partes[5];

                baseDeDatos.get(0).getComics().add(new Comic(nombre, precio, id, autor, paginas, editorial));

            }
            lector.close();
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, e, ruta3, 0);
        }
    }

    public void leerUsuarios(String ruta4) {
        try (BufferedReader lector = new BufferedReader(new FileReader(ruta4))) {

            while ((linea = lector.readLine()) != null) {
                partes = linea.split(",");
                String nombre = partes[0];
                String contraseña = partes[1];
                String correo = partes[2];
                String biografia = partes[3];
                String pelis = partes[4];
                String musicas = partes[5];
                String comics = partes[6];
                String amigos = partes[7];
                Usuario nuevoUsuario = new Usuario(nombre, contraseña, correo, biografia);
                baseDeUsuarios.add(nuevoUsuario);


                for (int i = 0; i < pelis.length(); i++) {
                    int indicePelicula = Integer.parseInt(String.valueOf(pelis.charAt(i)));

                    if (indicePelicula < baseDeDatos.get(0).getPeliculas().size()){
                        Pelicula peliculaActual = baseDeDatos.get(0).getPeliculas().get(indicePelicula);
                        nuevoUsuario.getPeliculas().add(peliculaActual);
                        String indiceActual = nuevoUsuario.getIndicePelis() == null ? "" : nuevoUsuario.getIndicePelis();
                        nuevoUsuario.setIndicePelis(indiceActual + indicePelicula);
                    } else {
                        System.out.println("Error: Índice de película fuera de límites");
                    }
                }

                for (int i = 0; i < musicas.length(); i++) {
                    int indiceAlbum = Integer.parseInt(String.valueOf(musicas.charAt(i)));

                    if (indiceAlbum < baseDeDatos.get(0).getMusicas().size()) {
                        Musica albumActual = baseDeDatos.get(0).getMusicas().get(indiceAlbum);
                        nuevoUsuario.getMusica().add(albumActual);
                        String indiceActual = nuevoUsuario.getIndiceAlbums() == null ? "" : nuevoUsuario.getIndiceAlbums();
                        nuevoUsuario.setIndiceAlbums(indiceActual + indiceAlbum);
                    } else {
                        System.out.println("Error: Índice de álbum fuera de límites");
                    }
                }

                for (int i = 0; i < comics.length(); i++) {
                    int indiceComic = Integer.parseInt(String.valueOf(comics.charAt(i)));

                    if (indiceComic < baseDeDatos.get(0).getComics().size()) {
                        Comic comicActual = baseDeDatos.get(0).getComics().get(indiceComic);
                        nuevoUsuario.getComics().add(comicActual);
                        String indiceActual = nuevoUsuario.getIndiceComics() == null ? "" : nuevoUsuario.getIndiceComics();
                        nuevoUsuario.setIndiceComis(indiceActual + indiceComic);
                    } else {
                        System.out.println("Error: Índice de cómic fuera de límites");
                    }
                }

                for (int i = 0; i < amigos.length(); i++) {
                    int indiceAmigo = Integer.parseInt(String.valueOf(amigos.charAt(i)));

                    if (indiceAmigo < baseDeUsuarios.size()) {
                        Usuario usuarioActual = baseDeUsuarios.get(indiceAmigo);
                        nuevoUsuario.getAmigos().add(usuarioActual);
                        String indiceActual = nuevoUsuario.getIndiceAmigos() == null ? "" : nuevoUsuario.getIndiceAmigos();
                        nuevoUsuario.setIndiceAmigos(indiceActual + indiceAmigo);
                    } else {
                        System.out.println("Error: Índice de amigo fuera de límites");
                    }
                }
            }

            lector.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void leerAdmins(String ruta5){
        try{
            BufferedReader lector = new BufferedReader(new FileReader(ruta5));
            while ((linea = lector.readLine()) != null) {
                partes = linea.split(",");
                String nombre = partes[0];
                String contraseña = partes[1];

                listaDeAdmins.add(new Admin(nombre, contraseña));

            }
            lector.close();
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, e, ruta5, 0);
        }
    }

    public void banearMiembro(String nombre){
        for(int i=0; i<baseDeUsuarios.size(); i++){
            Usuario usuarioActual = baseDeUsuarios.get(i);
            if (usuarioActual.getNombre().equals(nombre)) {
                baseDeUsuarios.remove(i);
            }
        }
    }

    public void crearUsuario(String nombre, String contraseña, String correo, String bio){
        baseDeUsuarios.add(new Usuario(nombre, contraseña, correo, bio));
    }

    public void sobreEscribirUsuarios(String ruta){
        try{
            BufferedWriter escritor = new BufferedWriter(new FileWriter(ruta));
            for(Usuario usuario: baseDeUsuarios){
                escritor.write(usuario.toString()+"\n");
            }
            escritor.close();
        }catch (Exception e){
            System.out.println("si");
        }
    }

    public void sobreEscribirPelis(String ruta){
        try{
            BufferedWriter escritor = new BufferedWriter(new FileWriter(ruta));
            for(Pelicula pelicula: baseDeDatos.get(0).getPeliculas()){
                escritor.write(pelicula.toString()+"\n");
            }
            escritor.close();
        }catch (Exception e){
            System.out.println("si");
        }
    }

    public void sobreEscribirAlbums(String ruta){
        try{
            BufferedWriter escritor = new BufferedWriter(new FileWriter(ruta));
            for(Musica musica: baseDeDatos.get(0).getMusicas()){
                escritor.write(musica.toString()+"\n");
            }
            escritor.close();
        }catch (Exception e){
            System.out.println("si");
        }
    }

    public void sobreEscribirComics(String ruta){
        try{
            BufferedWriter escritor = new BufferedWriter(new FileWriter(ruta));
            for(Comic comic: baseDeDatos.get(0).getComics()){
                escritor.write(comic.toString()+"\n");
            }
            escritor.close();
        }catch (Exception e){
            System.out.println("si");
        }
    }

    public ArrayList<Usuario> getBaseDeUsuarios(){
        return baseDeUsuarios;
    }

    public ArrayList<Admin> getAdmins(){
        return listaDeAdmins;
    }

    public ArrayList<Contenido> getBaseDeDatos(){
        return baseDeDatos;
    }




}
