package controller;

import view.*;
import model.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Controlador {

    private static Data data;
    private static String ruta1;
    private static String ruta2;
    private static String ruta3;
    private static String ruta4;
    private static String ruta5;
    private static String usuarioActual;
    private static String contenidoActual;

    public Controlador(String ruta1, String ruta2, String ruta3, String ruta4, String ruta5) {
        Controlador.ruta1 = ruta1;
        Controlador.ruta2 = ruta2;
        Controlador.ruta3 = ruta3;
        Controlador.ruta4 = ruta4;
        Controlador.ruta5 = ruta5;
        data = new Data();
    }

    public void inicioLector() {
        data.leerPelis(ruta1);
        data.leerMusica(ruta2);
        data.leerComics(ruta3);
        data.leerUsuarios(ruta4);
        data.leerAdmins(ruta5);
    }

    private static void click(String nombre) {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File(nombre).getAbsoluteFile());
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getUsuarioActual() {
        return usuarioActual;
    }

    public static void setUsuarioActual(String usuarioActual) {
        Controlador.usuarioActual = usuarioActual;
    }

    public static String getContenidoActual() {
        return contenidoActual;
    }

    public static void setContenidoActual(String contenidoActual) {
        Controlador.contenidoActual = contenidoActual;
    }


    public static class LoginController {
        public static class BotonLoginListener implements ActionListener {
            private final Login login;

            public BotonLoginListener(Login login) {
                this.login = login;
            }

            @Override
            public void actionPerformed(ActionEvent e) {
                click("src/resources/click.wav");;
                String nombreUsuario = login.obtenerNombreUsuario();
                String contraseñaUsuario = login.obtenerContraseñaUsuario();

                for(Admin admin: data.getAdmins()){
                    if (admin.getNombre().equals(nombreUsuario) && admin.getContraseña().equals(contraseñaUsuario)) {
                        InicioAdmin inicioAdmin = new InicioAdmin();
                        inicioAdmin.iniciar();
                        login.apagar();
                        return;
                    }
                }
                for (int i=0; i<data.getBaseDeUsuarios().size(); i++) {
                    if (data.getBaseDeUsuarios().get(i).getNombre().equals(nombreUsuario) && data.getBaseDeUsuarios().get(i).getContraseña().equals(contraseñaUsuario)) {

                        ArrayList<String> lista = new ArrayList<>();
                        ArrayList<String> lista2 = new ArrayList<>();
                        ArrayList<String> lista3 = new ArrayList<>();

                        Usuario usuario = data.getBaseDeUsuarios().get(i);
                        setUsuarioActual(nombreUsuario);

                        for (int z = 0; z < usuario.getPeliculas().size(); z++) {
                            if (!usuario.getPeliculas().get(z).getNombre().equals("nombre")) {
                                lista.add(usuario.getPeliculas().get(z).getNombre());
                            }
                        }

                        for (int x = 0; x < usuario.getMusica().size(); x++) {
                            if (!usuario.getMusica().get(x).getNombre().equals("nombre")) {
                                lista.add(usuario.getMusica().get(x).getNombre());
                            }
                        }

                        for (int y = 0; y < usuario.getComics().size(); y++) {
                            if (!usuario.getComics().get(y).getNombre().equals("nombre")) {
                                lista.add(usuario.getComics().get(y).getNombre());
                            }
                        }

                        for(int q=0; q<usuario.getDeseos().size(); q++){
                            if(!usuario.getDeseos().get(q).equals("nombre")){
                                lista2.add(usuario.getDeseos().get(q));
                            }
                        }

                        for(int a=0; a<usuario.getAmigos().size(); a++){
                            if(!usuario.getAmigos().get(a).getNombre().equals("nombre")){
                                lista3.add(usuario.getAmigos().get(a).getNombre());
                            }
                        }

                        String contenido = String.join("\n", lista);
                        String deseos = String.join("\n", lista2);
                        String amigos = String.join("\n", lista3);

                        InicioUsuario inicioUsuario = new InicioUsuario();
                        inicioUsuario.iniciar();
                        inicioUsuario.setArea(inicioUsuario.getArchivos(), contenido);
                        inicioUsuario.setArea(inicioUsuario.getDeseos(), deseos);
                        inicioUsuario.setArea(inicioUsuario.getAmigos(), amigos);
                        login.apagar();
                        return;
                    }
                }
            }

        }

        public static class BotonSignUpListener implements ActionListener {
            private final Login login;

            public BotonSignUpListener(Login login){
                this.login = login;
            }

            @Override
            public void actionPerformed(ActionEvent e) {
                click("src/resources/click.wav");
                SignUp signUp = new SignUp();
                signUp.iniciar();
                login.apagar();
            }
        }
    }

    public static class SignUpController {
        public static class BotonSignUpListener implements ActionListener {
            private final SignUp signUp;

            public BotonSignUpListener(SignUp signUp){
                this.signUp = signUp;
            }

            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = signUp.obtenerNombre();
                String contraseña = signUp.obtenerContraseña();
                String correo = signUp.obtenerCorreo();
                String bio = signUp.obtenerBio();
                data.crearUsuario(nombre,contraseña,correo,bio);
                data.sobreEscribirUsuarios(ruta4);
                click("src/resources/click.wav");
                InicioUsuario inicioUsuario = new InicioUsuario();
                inicioUsuario.iniciar();
                signUp.apagar();
            }
        }

        public static class BotonAtrasListener implements ActionListener {
            private final SignUp signUp;
            public BotonAtrasListener(SignUp signUp){
                this.signUp = signUp;
            }
            @Override
            public void actionPerformed(ActionEvent e) {
                click("src/resources/click.wav");
                Login login = new Login();
                login.iniciar();
                signUp.apagar();
            }
        }
    }

    public static class InicioUsuarioController {
        public static class BotonBuscarNombreListener implements ActionListener {
    private final InicioUsuario inicioUsuario;

    public BotonBuscarNombreListener(InicioUsuario inicioUsuario) {
        this.inicioUsuario = inicioUsuario;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String titulo = inicioUsuario.obtenerNombre();
        click("src/resources/click.wav");

        List<Pelicula> peliculas = data.getBaseDeDatos().get(0).getPeliculas();
        List<Musica> musicas = data.getBaseDeDatos().get(0).getMusicas();
        List<Comic> comics = data.getBaseDeDatos().get(0).getComics();

        for (Pelicula pelicula : peliculas) {
            if (titulo.equals(pelicula.getNombre())) {
                setContenidoActual(titulo);
                Info info = new Info();
                info.iniciar();
                info.setField(info.getNombreField(), pelicula.getNombre());
                info.setField(info.getPrecioField(), pelicula.getPrecio());
                inicioUsuario.apagar();
                return;
            }
        }

        for (Musica musica : musicas) {
            if (titulo.equals(musica.getNombre())) {
                setContenidoActual(titulo);
                Info info = new Info();
                info.iniciar();
                info.setField(info.getNombreField(), musica.getNombre());
                info.setField(info.getPrecioField(), musica.getPrecio());
                inicioUsuario.apagar();
                return;
            }
        }

        for (Comic comic : comics) {
            if (titulo.equals(comic.getNombre())) {
                setContenidoActual(titulo);
                Info info = new Info();
                info.iniciar();
                info.setField(info.getNombreField(), comic.getNombre());
                info.setField(info.getPrecioField(), comic.getPrecio());
                inicioUsuario.apagar();
                return;
            }
        }
    }

}


        public static class BotonBuscarAutorListener implements ActionListener {
            private final InicioUsuario inicioUsuario;

    public BotonBuscarAutorListener(InicioUsuario inicioUsuario) {
        this.inicioUsuario = inicioUsuario;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String titulo = inicioUsuario.obtenerAutor();
        click("src/resources/click.wav");

        List<Pelicula> peliculas = data.getBaseDeDatos().get(0).getPeliculas();
        List<Musica> musicas = data.getBaseDeDatos().get(0).getMusicas();
        List<Comic> comics = data.getBaseDeDatos().get(0).getComics();

        for (Pelicula pelicula : peliculas) {
            if (titulo.equals(pelicula.getActor())) {
                setContenidoActual(titulo);
                Info info = new Info();
                info.iniciar();
                info.setField(info.getNombreField(), pelicula.getNombre());
                info.setField(info.getPrecioField(), pelicula.getPrecio());
                inicioUsuario.apagar();
                return;
            }
        }

        for (Musica musica : musicas) {
            if (titulo.equals(musica.getInterprete())) {
                setContenidoActual(titulo);
                Info info = new Info();
                info.iniciar();
                info.setField(info.getNombreField(), musica.getNombre());
                info.setField(info.getPrecioField(), musica.getPrecio());
                inicioUsuario.apagar();
                return;
            }
        }

        for (Comic comic : comics) {
            if (titulo.equals(comic.getAutor())) {
                setContenidoActual(titulo);
                Info info = new Info();
                info.iniciar();
                info.setField(info.getNombreField(), comic.getNombre());
                info.setField(info.getPrecioField(), comic.getPrecio());
                inicioUsuario.apagar();
                return;
            }
        }
    }
        }
        public static class buscarUsuarioListener implements ActionListener {
            private final InicioUsuario inicioUsuario;
            public buscarUsuarioListener(InicioUsuario inicioUsuario){
                this.inicioUsuario = inicioUsuario;
            }
            @Override
            public void actionPerformed (ActionEvent e){
                click("src/resources/click.wav");
                String user = inicioUsuario.obtenerUsuario();
                for(int i=0; i<data.getBaseDeUsuarios().size(); i++){
                    Usuario userActual = data.getBaseDeUsuarios().get(i);
                    if (userActual.getNombre().equals(user)) {
                        InfoU infoU = new InfoU();
                        infoU.iniciar();
                        infoU.setText(infoU.obtenerUsuario(), userActual.getNombre());
                        infoU.setText(infoU.obtenerBio(), userActual.getBiografia());
                        inicioUsuario.apagar();
                    }
                }
            }

        }

        public static class CerrarSesionListener implements ActionListener {
            private final InicioUsuario inicioUsuario;
            public CerrarSesionListener(InicioUsuario inicioUsuario){
                this.inicioUsuario = inicioUsuario;
            }
            @Override
            public void actionPerformed(ActionEvent e) {
                click("src/resources/click.wav");
                Login login = new Login();
                login.iniciar();
                inicioUsuario.apagar();
            }
        }
    }

    public static class  InicioAdminController {
        public static class buscarUsuarioListener implements ActionListener {
            private final InicioAdmin inicioAdmin;
            public buscarUsuarioListener(InicioAdmin inicioAdmin){
                this.inicioAdmin = inicioAdmin;
            }
            @Override
            public void actionPerformed(ActionEvent e){
                click("src/resources/click.wav");
                for(int i=0; i<data.getBaseDeUsuarios().size(); i++){
                    if(data.getBaseDeUsuarios().get(i).getNombre().equals(inicioAdmin.obtenerUsuario())){
                        setUsuarioActual(inicioAdmin.obtenerUsuario());
                        Usuario usuario = data.getBaseDeUsuarios().get(i);
                        InfoUsuario infoUsuario = new InfoUsuario();
                        infoUsuario.iniciar();
                        infoUsuario.setText(infoUsuario.obtenerUsuario(),usuario.getNombre());
                        infoUsuario.setText(infoUsuario.obtenerContraseña(), usuario.getContraseña());
                        infoUsuario.setText(infoUsuario.obtenerCorreo(), usuario.getCorreo());
                        infoUsuario.setText(infoUsuario.obtenerBio(), usuario.getBiografia());
                        inicioAdmin.apagar();
                    }
                }

            }

        }
        public static class buscarContenidoListener implements ActionListener {
            private final InicioAdmin inicioAdmin;
            public buscarContenidoListener(InicioAdmin inicioAdmin){
                this.inicioAdmin = inicioAdmin;
            }
            @Override
            public void actionPerformed(ActionEvent e){
                click("src/resources/click.wav");
                String contenido = inicioAdmin.obtenerContenido();
                for(int i=0; i<data.getBaseDeDatos().get(0).getPeliculas().size(); i++){
                    Pelicula peli = data.getBaseDeDatos().get(0).getPeliculas().get(i);
                    if(peli.getNombre().equals(contenido)){
                                    setContenidoActual(contenido);
                                    InfoContenido infoContenido = new InfoContenido();
                                    infoContenido.iniciar();
                                    infoContenido.setNombre(infoContenido.obtenerNombre(), peli.getNombre());
                                    infoContenido.setPrecio(infoContenido.obtenerPrecio(), peli.getPrecio());
                                    infoContenido.setID(infoContenido.obtenerId(), peli.getId());
                                    infoContenido.setExtra1(infoContenido.obtenerExtra1(), peli.getActor());
                                    infoContenido.setExtra2(infoContenido.obtenerExtra2(), peli.getGenero());
                                    infoContenido.setExtra3(infoContenido.obtenerExtra3(), peli.getDuracion());
                                    inicioAdmin.apagar();
                                    return;
                    } else{
                        for(int x=0; x<data.getBaseDeDatos().get(0).getMusicas().size(); x++){
                            Musica music = data.getBaseDeDatos().get(0).getMusicas().get(x);
                            if(music.getNombre().equals(contenido)){
                                setContenidoActual(contenido);
                                InfoContenido infoContenido = new InfoContenido();
                                infoContenido.iniciar();
                                infoContenido.setNombre(infoContenido.obtenerNombre(), music.getNombre());
                                infoContenido.setPrecio(infoContenido.obtenerPrecio(), music.getId());
                                infoContenido.setID(infoContenido.obtenerId(), music.getId());
                                infoContenido.setExtra1(infoContenido.obtenerExtra1(), music.getInterprete());
                                infoContenido.setExtra2(infoContenido.obtenerExtra2(), music.getEdicion());
                                infoContenido.setExtra3(infoContenido.obtenerExtra3(), music.getCanciones());
                                inicioAdmin.apagar();
                                return;
                            }else{
                                for(int z=0; z<data.getBaseDeDatos().get(0).getComics().size(); z++){
                                    Comic comic = data.getBaseDeDatos().get(0).getComics().get(z);
                                    if(comic.getNombre().equals(contenido)){
                                        setContenidoActual(contenido);
                                        InfoContenido infoContenido = new InfoContenido();
                                        infoContenido.iniciar();
                                        infoContenido.setNombre(infoContenido.obtenerNombre(), comic.getNombre());
                                        infoContenido.setPrecio(infoContenido.obtenerPrecio(), comic.getId());
                                        infoContenido.setID(infoContenido.obtenerId(), comic.getId());
                                        infoContenido.setExtra1(infoContenido.obtenerExtra1(), comic.getAutor());
                                        infoContenido.setExtra2(infoContenido.obtenerExtra2(), comic.getPaginas());
                                        infoContenido.setExtra3(infoContenido.obtenerExtra3(), comic.getEditorial());
                                        inicioAdmin.apagar();
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }

            }

        }

        public static class botonSalirListener implements ActionListener{
            private final InicioAdmin inicioAdmin;
            public botonSalirListener(InicioAdmin inicioAdmin){
                this.inicioAdmin = inicioAdmin;
            }
            @Override
            public void actionPerformed (ActionEvent e){
                click("src/resources/click.wav");
                Login login = new Login();
                login.iniciar();
                inicioAdmin.apagar();
            }

        }

        public static class crearPeli implements ActionListener {
            private final InicioAdmin inicioAdmin;
            public crearPeli (InicioAdmin inicioAdmin){
                this.inicioAdmin = inicioAdmin;
            }
            @Override
            public void actionPerformed (ActionEvent e){
                click("src/resources/click.wav");
                CreadorPelicula creadorPelicula = new CreadorPelicula();
                creadorPelicula.iniciar();
                inicioAdmin.apagar();
            }
        }

        public static class crearAlbum implements ActionListener {
            private final InicioAdmin inicioAdmin;
            public crearAlbum (InicioAdmin inicioAdmin){
                this.inicioAdmin = inicioAdmin;
            }
            @Override
            public void actionPerformed (ActionEvent e){
                click("src/resources/click.wav");
                CreadorAlbum creadorAlbum = new CreadorAlbum();
                creadorAlbum.iniciar();
                inicioAdmin.apagar();
            }
        }

        public static class crearComic implements ActionListener {
            private final InicioAdmin inicioAdmin;
            public crearComic (InicioAdmin inicioAdmin){
                this.inicioAdmin = inicioAdmin;
            }
            @Override
            public void actionPerformed (ActionEvent e){
                click("src/resources/click.wav");
                CreadorComic creadorComic = new CreadorComic();
                creadorComic.iniciar();
                inicioAdmin.apagar();
            }
        }

    }

    public static class infoController{
        public static class botonSalirListener implements ActionListener {
            private final Info info;
            public botonSalirListener(Info info){
                this.info = info;
            }
            @Override
            public void actionPerformed(ActionEvent e){
               click("src/resources/click.wav");
                for (int i=0; i<data.getBaseDeUsuarios().size(); i++) {
                    if (data.getBaseDeUsuarios().get(i).getNombre().equals(usuarioActual)) {

                        ArrayList<String> lista = new ArrayList<>();
                        ArrayList<String> lista2 = new ArrayList<>();
                        ArrayList<String> lista3 = new ArrayList<>();

                        Usuario usuario = data.getBaseDeUsuarios().get(i);

                        for (int z = 0; z < usuario.getPeliculas().size(); z++) {
                            if (!usuario.getPeliculas().get(z).getNombre().equals("nombre")) {
                                lista.add(usuario.getPeliculas().get(z).getNombre());
                            }
                        }

                        for (int x = 0; x < usuario.getMusica().size(); x++) {
                            if (!usuario.getMusica().get(x).getNombre().equals("nombre")) {
                                lista.add(usuario.getMusica().get(x).getNombre());
                            }
                        }

                        for (int y = 0; y < usuario.getComics().size(); y++) {
                            if (!usuario.getComics().get(y).getNombre().equals("nombre")) {
                                lista.add(usuario.getComics().get(y).getNombre());
                            }
                        }

                        for(int q=0; q<usuario.getDeseos().size(); q++){
                            if(!usuario.getDeseos().get(q).equals("nombre")){
                                lista2.add(usuario.getDeseos().get(q));
                            }
                        }

                        for(int a=0; a<usuario.getAmigos().size(); a++){
                            if(!usuario.getAmigos().get(a).getNombre().equals("nombre")){
                                lista3.add(usuario.getAmigos().get(a).getNombre());
                            }
                        }

                        String contenido = String.join("\n", lista);
                        String deseos = String.join("\n", lista2);
                        String amigos = String.join("\n", lista3);

                        InicioUsuario inicioUsuario = new InicioUsuario();
                        inicioUsuario.iniciar();
                        inicioUsuario.setArea(inicioUsuario.getArchivos(), contenido);
                        inicioUsuario.setArea(inicioUsuario.getDeseos(), deseos);
                        inicioUsuario.setArea(inicioUsuario.getAmigos(), amigos);
                        info.apagar();
                        return;
                    }
                }
            }
        }

        public static class botonVerListener implements ActionListener {
            private final Info info;

            public botonVerListener(Info info) {
                this.info = info;
            }

            @Override
            public void actionPerformed(ActionEvent e) {
                click("src/resources/click.wav");

                String usuario = Controlador.usuarioActual;
                String contenido = getContenidoActual();

                if (usuario != null) {
                    for (Usuario u : data.getBaseDeUsuarios()) {
                        if (u.getNombre().contains(usuario)) {
                            for (Pelicula pelicula : u.getPeliculas()) {
                                if (pelicula.getNombre().contains(contenido) || pelicula.getActor().contains(contenido)) {
                                    System.out.println("Estas reproduciendo " + contenido);
                                    return;
                                }
                            }

                            for (Musica musica : u.getMusica()) {
                                if (musica.getNombre().contains(contenido) || musica.getInterprete().contains(contenido)) {
                                    System.out.println("Estas reproduciendo " + contenido);
                                    return;
                                }
                            }

                            for (Comic comic : u.getComics()) {
                                if (comic.getNombre().contains(contenido) || comic.getAutor().contains(contenido)) {
                                    System.out.println("Estas reproduciendo " + contenido);
                                    return;
                                }
                            }

                            System.out.println("No tienes este contenido, considera comprarlo por favor");
                            return;
                        }
                    }
                }
            }
        }
        public static class botonComprarListener implements ActionListener {
            private final Info info;
            public botonComprarListener(Info info){
                this.info = info;
            }
            @Override
            public void actionPerformed(ActionEvent e) {
                click("src/resources/click.wav");
                String usuario = Controlador.usuarioActual;
                String contenido = getContenidoActual();

                if (usuario != null) {
                    for (Usuario u : data.getBaseDeUsuarios()) {
                        if (u.getNombre().contains(usuario)) {
                            for (Pelicula pelicula : data.getBaseDeDatos().get(0).getPeliculas()) {
                                if (pelicula.getNombre().contains(contenido) || pelicula.getActor().contains(contenido)) {
                                    u.getPeliculas().add(pelicula);
                                    u.setIndicePelis(u.getIndicePelis()+data.getBaseDeDatos().get(0).getPeliculas().indexOf(pelicula));
                                    System.out.println("Has comprado " + contenido);
                                    data.sobreEscribirUsuarios(ruta4);
                                    return;
                                }
                            }

                            for (Musica musica : data.getBaseDeDatos().get(0).getMusicas()) {
                                if (musica.getNombre().contains(contenido)|| musica.getInterprete().contains(contenido)) {
                                    u.getMusica().add(musica);
                                    u.setIndiceAlbums(u.getIndiceAlbums()+data.getBaseDeDatos().get(0).getMusicas().indexOf(musica));
                                    System.out.println("Has comprado " + contenido);
                                    data.sobreEscribirUsuarios(ruta4);
                                    return;
                                }

                            }

                            for (Comic comic : data.getBaseDeDatos().get(0).getComics()) {
                                if (comic.getNombre().contains(contenido) || comic.getAutor().contains(contenido)) {
                                    u.getComics().add(comic);
                                    u.setIndiceComis(u.getIndiceComics()+data.getBaseDeDatos().get(0).getComics().indexOf(comic));
                                    System.out.println("Has comprado " + contenido);
                                    data.sobreEscribirUsuarios(ruta4);
                                    return;
                                }

                            }
                        }
                    }
                }
            }
        }
        public static class botonRegalarListener implements ActionListener {
            private final Info info;

            public botonRegalarListener(Info info) {
                this.info = info;
            }

            @Override
            public void actionPerformed(ActionEvent e) {
                click("src/resources/click.wav");
                String usuario = info.getUsuarioField();

                for (Usuario u : data.getBaseDeUsuarios()) {
                    if (u.getNombre().equals(usuario)) {
                        List<Pelicula> peliculasRegaladas = new ArrayList<>();
                        List<Musica> musicaRegalada = new ArrayList<>();
                        List<Comic> comicsRegalados = new ArrayList<>();

                        for (Pelicula pelicula : data.getBaseDeDatos().get(0).getPeliculas()) {
                            if (pelicula.getNombre().contains(contenidoActual) || pelicula.getActor().contains(contenidoActual)) {
                                peliculasRegaladas.add(pelicula);
                                u.setIndicePelis(u.getIndicePelis()+data.getBaseDeDatos().get(0).getPeliculas().indexOf(pelicula));
                                u.getPeliculas().addAll(peliculasRegaladas);
                                data.sobreEscribirUsuarios(ruta4);
                                return;
                            }
                        }

                        for (Musica musica : data.getBaseDeDatos().get(0).getMusicas()) {
                            if (musica.getNombre().contains(contenidoActual) || musica.getInterprete().contains(contenidoActual)) {
                                musicaRegalada.add(musica);
                                int indiceAlbums = data.getBaseDeDatos().get(0).getMusicas().indexOf(musica);
                                u.setIndiceAlbums(u.getIndiceAlbums()+String.valueOf(indiceAlbums));
                                u.getMusica().addAll(musicaRegalada);
                                data.sobreEscribirUsuarios(ruta4);

                                return;
                            }
                        }

                        for (Comic comic : data.getBaseDeDatos().get(0).getComics()) {
                            if (comic.getNombre().contains(contenidoActual) || comic.getAutor().contains(contenidoActual)) {
                                comicsRegalados.add(comic);
                                int indiceComics = data.getBaseDeDatos().get(0).getComics().indexOf(comic);
                                u.setIndiceComis(u.getIndiceComics()+String.valueOf(indiceComics));
                                u.getComics().addAll(comicsRegalados);
                                data.sobreEscribirUsuarios(ruta4);

                                return;
                            }
                        }
                    }
                }
            }
        }

        public static class BotonDeseoListener implements ActionListener {
                private final Info info;

                public BotonDeseoListener(Info info) {
                    this.info = info;
                }

                @Override
                public void actionPerformed(ActionEvent e) {
                    click("src/resources/click.wav");
                    String usuario = Controlador.usuarioActual;
                    String contenido = contenidoActual;

                    for (Usuario u : data.getBaseDeUsuarios()) {
                        if (u.getNombre().contains(usuario)) {
                            for (Pelicula pelicula : data.getBaseDeDatos().get(0).getPeliculas()) {
                                if (pelicula.getNombre().contains(contenido) || pelicula.getActor().contains(contenido)) {
                                    u.getDeseos().add(pelicula.getNombre());
                                    System.out.println("Has añadido " + contenido + " a la lista de deseos");
                                    return;
                                }
                            }

                            for (Musica musica : data.getBaseDeDatos().get(0).getMusicas()) {
                                if (musica.getNombre().contains(contenido) || musica.getInterprete().contains(contenido)) {
                                    u.getDeseos().add(musica.getNombre());
                                    System.out.println("Has añadido " + contenido + " a la lista de deseos");
                                    return;
                                }
                            }

                            for (Comic comic : data.getBaseDeDatos().get(0).getComics()) {
                                if (comic.getNombre().contains(contenido) || comic.getAutor().contains(contenido)) {
                                    u.getDeseos().add(comic.getNombre());
                                    System.out.println("Has añadido " + contenido + " a la lista de deseos");
                                    return;
                                }
                            }
                        }
                    }
                }
            }
    }

    public static class usuarioController{
        public static class botonBanearListener implements ActionListener {
            private final InfoUsuario infoUsuario;
            public botonBanearListener(InfoUsuario infoUsuario){
                this.infoUsuario = infoUsuario;
            }
            @Override
            public void actionPerformed(ActionEvent e) {
                click("src/resources/click.wav");
                String user = infoUsuario.obtenerUsuarioString();
                System.out.println(user);
                for(int i=0; i<data.getBaseDeUsuarios().size(); i++){
                    Usuario usuario = data.getBaseDeUsuarios().get(i);
                    if(usuario.getNombre().equals(user)){
                        data.getBaseDeUsuarios().remove(usuario);
                        data.sobreEscribirUsuarios(ruta4);
                        System.out.println("a");
                        return;
                    }
                }
            }
        }
        public static class botonSalirListener implements ActionListener {
                private final InfoUsuario infoUsuario;
                public botonSalirListener(InfoUsuario infoUsuario){
                    this.infoUsuario = infoUsuario;
                }
                @Override
                public void actionPerformed (ActionEvent e){
                    click("src/resources/click.wav");
                    InicioAdmin inicioAdmin = new InicioAdmin();
                    inicioAdmin.iniciar();
                    infoUsuario.apagar();
                }

            }


    }

    public static class infoUController {
        public static class botonAñadirListener implements ActionListener {
            private final InfoU infoU;
            public botonAñadirListener(InfoU infoU){
                this.infoU = infoU;
            }
            @Override
            public void actionPerformed (ActionEvent e){
                click("src/resources/click.wav");
                for(int x=0; x<data.getBaseDeUsuarios().size(); x++){
                    Usuario principal = data.getBaseDeUsuarios().get(x);
                    if (principal.getNombre().equals(usuarioActual)) {
                        String user = infoU.obtenerUsuarioString();
                        for(int i=0; i<data.getBaseDeUsuarios().size(); i++){
                            Usuario userActual = data.getBaseDeUsuarios().get(i);
                            if(userActual.getNombre().equals(user)){
                                principal.getAmigos().add(userActual);
                                data.sobreEscribirUsuarios(ruta4);
                            }
                    }
                }

                }
            }

        }

        public static class botonSalirListener implements ActionListener {
            private final InfoU infoU;
            public botonSalirListener(InfoU infoU){
                this.infoU = infoU;
            }
            @Override
            public void actionPerformed(ActionEvent e){
               click("src/resources/click.wav");
                for (int i=0; i<data.getBaseDeUsuarios().size(); i++) {
                    if (data.getBaseDeUsuarios().get(i).getNombre().equals(usuarioActual)) {

                        ArrayList<String> lista = new ArrayList<>();
                        ArrayList<String> lista2 = new ArrayList<>();
                        ArrayList<String> lista3 = new ArrayList<>();

                        Usuario usuario = data.getBaseDeUsuarios().get(i);

                        for (int z = 0; z < usuario.getPeliculas().size(); z++) {
                            if (!usuario.getPeliculas().get(z).getNombre().equals("nombre")) {
                                lista.add(usuario.getPeliculas().get(z).getNombre());
                            }
                        }

                        for (int x = 0; x < usuario.getMusica().size(); x++) {
                            if (!usuario.getMusica().get(x).getNombre().equals("nombre")) {
                                lista.add(usuario.getMusica().get(x).getNombre());
                            }
                        }

                        for (int y = 0; y < usuario.getComics().size(); y++) {
                            if (!usuario.getComics().get(y).getNombre().equals("nombre")) {
                                lista.add(usuario.getComics().get(y).getNombre());
                            }
                        }

                        for(int q=0; q<usuario.getDeseos().size(); q++){
                            if(!usuario.getDeseos().get(q).equals("nombre")){
                                lista2.add(usuario.getDeseos().get(q));
                            }
                        }

                        for(int a=0; a<usuario.getAmigos().size(); a++){
                            if(!usuario.getAmigos().get(a).getNombre().equals("nombre")){
                                lista3.add(usuario.getAmigos().get(a).getNombre());
                            }
                        }

                        String contenido = String.join("\n", lista);
                        String deseos = String.join("\n", lista2);
                        String amigos = String.join("\n", lista3);

                        InicioUsuario inicioUsuario = new InicioUsuario();
                        inicioUsuario.iniciar();
                        inicioUsuario.setArea(inicioUsuario.getArchivos(), contenido);
                        inicioUsuario.setArea(inicioUsuario.getDeseos(), deseos);
                        inicioUsuario.setArea(inicioUsuario.getAmigos(), amigos);
                        infoU.apagar();
                        return;
                    }
                }
            }

        }

    }

    public static class infoContenido {
        public static class botonModificarListener implements ActionListener {
            private final InfoContenido infoContenido;
            public botonModificarListener(InfoContenido infoContenido){
                this.infoContenido = infoContenido;
            }
            @Override
            public void actionPerformed (ActionEvent e){
                click("src/resources/click.wav");
                String nombreContenido = contenidoActual;
                for(int i=0; i<data.getBaseDeDatos().get(0).getPeliculas().size(); i++){
                    if (nombreContenido.equals(data.getBaseDeDatos().get(0).getPeliculas().get(i).getNombre())) {
                        Pelicula peli = data.getBaseDeDatos().get(0).getPeliculas().get(i);
                        peli.setNombre(infoContenido.obtenerNombreString());
                        peli.setPrecio(infoContenido.obtenerPrecioString());
                        peli.setId(infoContenido.obtenerIdString());
                        peli.setActor(infoContenido.obtenerExtra1String());
                        peli.setGenero(infoContenido.obtenerExtra2String());
                        peli.setDuracion(infoContenido.obtenerExtra3String());
                        data.sobreEscribirPelis(ruta1);
                    }else{
                        for(int x=0; x<data.getBaseDeDatos().get(0).getMusicas().size(); x++){
                            if(nombreContenido.equals(data.getBaseDeDatos().get(0).getMusicas().get(x).getNombre())){
                                Musica musica = data.getBaseDeDatos().get(0).getMusicas().get(x);
                                musica.setNombre(infoContenido.obtenerNombreString());
                                musica.setPrecio(infoContenido.obtenerPrecioString());
                                musica.setId(infoContenido.obtenerIdString());
                                musica.setInterprete(infoContenido.obtenerExtra1String());
                                musica.setEdicion(infoContenido.obtenerExtra2String());
                                musica.setCanciones(infoContenido.obtenerExtra3String());
                                data.sobreEscribirAlbums(ruta2);
                            }else{
                                for(int z=0; z<data.getBaseDeDatos().get(0).getComics().size(); z++){
                                    if (nombreContenido.equals(data.getBaseDeDatos().get(0).getComics().get(z).getNombre())) {
                                        Comic comic = data.getBaseDeDatos().get(0).getComics().get(z);
                                        comic.setNombre(infoContenido.obtenerNombreString());
                                        comic.setPrecio(infoContenido.obtenerPrecioString());
                                        comic.setId(infoContenido.obtenerIdString());
                                        comic.setAutor(infoContenido.obtenerExtra1String());
                                        comic.setEditorial(infoContenido.obtenerExtra2String());
                                        comic.setPaginas(infoContenido.obtenerExtra3String());
                                        data.sobreEscribirComics(ruta3);
                                    }
                                }
                            }
                        }
                    }
                }
            }

        }
        public static class botonSalir implements ActionListener{
            private final InfoContenido infoContenido;
            public botonSalir(InfoContenido infoContenido){
                this.infoContenido = infoContenido;
            }
            @Override
            public void actionPerformed (ActionEvent e){
                click("src/resources/click.wav");
                InicioAdmin inicioAdmin = new InicioAdmin();
                inicioAdmin.iniciar();
                infoContenido.apagar();
            }

        }
    }

    public static class crearAlbumController {
        public static class botonCrearListener implements ActionListener {
            private final CreadorAlbum creadorAlbum;
            public botonCrearListener(CreadorAlbum creadorAlbum){
                this.creadorAlbum = creadorAlbum;
            }
            @Override
            public void actionPerformed (ActionEvent e){
                click("src/resources/click.wav");
                String nombre = creadorAlbum.obtenerNombre();
                String precio = creadorAlbum.obtenerPrecio();
                String id = creadorAlbum.obtenerId();
                String interprete = creadorAlbum.obtenerInterprete();
                String edicion = creadorAlbum.obtenerEdicion();
                String canciones = creadorAlbum.obtenerCanciones();
                data.getBaseDeDatos().get(0).getMusicas().add(new Musica(nombre,precio,id,interprete,edicion,canciones));
                data.sobreEscribirAlbums(ruta2);
            }

        }
        public static class botonSalir implements ActionListener {
            private final CreadorAlbum creadorAlbum;
            public botonSalir(CreadorAlbum creadorAlbum){
                this.creadorAlbum = creadorAlbum;
            }
            @Override
            public void actionPerformed (ActionEvent e){
                click("src/resources/click.wav");
                InicioAdmin inicioAdmin = new InicioAdmin();
                inicioAdmin.iniciar();
                creadorAlbum.apagar();
            }
        }

    }

    public static class creadorPeliController{
        public static class botonCrearListener implements ActionListener {
            private final CreadorPelicula creadorPelicula;
            public botonCrearListener(CreadorPelicula creadorPelicula){
                this.creadorPelicula = creadorPelicula;
            }

            @Override
            public void actionPerformed (ActionEvent e){
                click("src/resources/click.wav");
                String nombre = creadorPelicula.obtenerNombre();
                String precio = creadorPelicula.obtenerPrecio();
                String id = creadorPelicula.obtenerId();
                String actor = creadorPelicula.obtenerActor();
                String genero = creadorPelicula.obtenerActor();
                String duracion = creadorPelicula.obtenerDuracion();
                data.getBaseDeDatos().get(0).getPeliculas().add(new Pelicula(nombre,precio,id,actor,genero,duracion));
                data.sobreEscribirPelis(ruta1);
        }
    }

        public static class botonSalir implements ActionListener {
                private final CreadorPelicula creadorPelicula;
                public botonSalir(CreadorPelicula creadorPelicula){
                    this.creadorPelicula = creadorPelicula;
                }
                @Override
                public void actionPerformed (ActionEvent e){
                    click("src/resources/click.wav");
                    InicioAdmin inicioAdmin = new InicioAdmin();
                    inicioAdmin.iniciar();
                    creadorPelicula.apagar();
                }
            }

    }

    public static class creadorComic {
        public static class botonCrear implements ActionListener {
            private final CreadorComic creadorComic;
            public botonCrear(CreadorComic creadorComic){
                this.creadorComic = creadorComic;
            }
            @Override
            public void actionPerformed (ActionEvent e){
                click("src/resources/click.wav");
                String nombre = creadorComic.obtenerNombre();
                String precio = creadorComic.obtenerPrecio();
                String id = creadorComic.obtenerId();
                String autor = creadorComic.obtenerAutor();
                String paginas = creadorComic.obtenerPaginas();
                String editorial = creadorComic.obtenerEditorial();
                data.getBaseDeDatos().get(0).getComics().add(new Comic(nombre,precio,id,autor,paginas,editorial));
                data.sobreEscribirComics(ruta3);
            }
        }

        public static class botonSalir implements ActionListener {
                private final CreadorComic creadorComic;
                public botonSalir(CreadorComic creadorComic){
                    this.creadorComic = creadorComic;
                }
                @Override
                public void actionPerformed (ActionEvent e){
                    click("src/resources/click.wav");
                    InicioAdmin inicioAdmin = new InicioAdmin();
                    inicioAdmin.iniciar();
                    creadorComic.apagar();
                }
            }


    }

    public void iniciar() {
        Login login = new Login();
        login.iniciar();
    }

    public void bgm(String rutaBgm) {
        Bgm bgm = new Bgm(rutaBgm);
        bgm.reproducir();
    }

    public void test() {
        Usuario usuarioPrueba = data.getBaseDeUsuarios().get(0);
        usuarioPrueba.getPeliculas().add(data.getBaseDeDatos().get(0).getPeliculas().get(0));

    }
}
