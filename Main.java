import controller.Controlador;


public class Main {
    public static void main(String[] args) {

        try{
            String r1 = ("src/data/Peliculas.csv");
            String r2 = ("src/data/Musica.csv");
            String r3 = ("src/data/Comics.csv");
            String r4 = ("src/data/Usuarios.csv");
            String r5 = ("src/data/Admins.csv");
            String rutaBgm = ("src/resources/bgm.wav");

            Controlador controlador = new Controlador(r1, r2, r3, r4, r5);
            controlador.inicioLector();
            controlador.iniciar();
            controlador.bgm(rutaBgm);
        } catch (Exception e){
            e.printStackTrace();
        }


        }
    }