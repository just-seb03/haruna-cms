package view;

import javax.swing.*;

import controller.Controlador;

import java.awt.*;

public class CreadorPelicula extends JFrame {

    private JTextField nombre;
    private JTextField precio;
    private JTextField id;
    private JTextField actor;
    private JTextField genero;
    private JTextField duracion;

    public void iniciar() {
        setTitle("Bienvenid@ a Haruna");
        setSize(800, 800);
        setResizable(false);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        imagenLogin imagenLogin = new imagenLogin("src/resources/creadorPelicula.png");
        setContentPane(imagenLogin);

        Image icon = new ImageIcon("src/resources/icon.jpg").getImage();
        setIconImage(icon);

        imagenLogin.setLayout(null);

        JButton botonCrear = new JButton();
        botonCrear.setVisible(true);
        botonCrear.setBounds(360, 480, 65, 15);
        botonCrear.setContentAreaFilled(false);
        botonCrear.setBorderPainted(false);
        botonCrear.setFocusPainted(false);
        botonCrear.setOpaque(false);
        botonCrear.setEnabled(true);
        imagenLogin.add(botonCrear);
        botonCrear.addActionListener(new Controlador.creadorPeliController.botonCrearListener(this));

        JButton botonSalir = new JButton();
        botonSalir.setVisible(true);
        botonSalir.setBounds(362, 685, 77, 15);
        botonSalir.setContentAreaFilled(false);
        botonSalir.setBorderPainted(false);
        botonSalir.setFocusPainted(false);
        botonSalir.setOpaque(false);
        botonSalir.setEnabled(true);
        imagenLogin.add(botonSalir);
        botonSalir.addActionListener(new Controlador.creadorPeliController.botonSalir(this));

        nombre = new JTextField();
        nombre.setBounds(181, 194, 150, 26);
        configurarTextField(nombre);
        imagenLogin.add(nombre);

        precio = new JTextField();
        precio.setBounds(181, 262, 150, 26);
        configurarTextField(precio);
        imagenLogin.add(precio);

        id = new JTextField();
        id.setBounds(181, 330, 150, 26);
        configurarTextField(id);
        imagenLogin.add(id);

        actor = new JTextField();
        actor.setBounds(451, 194, 150, 26);
        configurarTextField(actor);
        imagenLogin.add(actor);

        genero = new JTextField();
        genero.setBounds(451, 262, 150, 26);
        configurarTextField(genero);
        imagenLogin.add(genero);

        duracion = new JTextField();
        duracion.setBounds(451, 330, 150, 26);
        configurarTextField(duracion);
        imagenLogin.add(duracion);

        setVisible(true);
    }

    private void configurarTextField(JTextField textField) {
        textField.setOpaque(false);
        textField.setHorizontalAlignment(JTextField.CENTER);
        textField.setBorder(BorderFactory.createLineBorder(Color.decode("#827977")));
        textField.setFont(new Font("Courier New", Font.BOLD, 14));
        textField.setVisible(true);
    }

    public String obtenerNombre() {
        return new String(nombre.getText());
    }

    public String obtenerPrecio() {
        return new String(precio.getText());
    }

    public String obtenerId(){
        return new String(id.getText());
    }

    public String obtenerActor(){
        return new String(actor.getText());
    }

    public String obtenerGenero(){
        return new String(genero.getText());
    }

    public String obtenerDuracion(){
        return new String(duracion.getText());
    }


    public void apagar() {
        setVisible(false);
    }
}

class imagenLogin extends JPanel {
    private Image login;

    public imagenLogin(String login) {
        this.login = new ImageIcon(login).getImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(login, 0, 0, getWidth(), getHeight(), this);
    }
}
