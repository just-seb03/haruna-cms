package view;

import javax.swing.*;

import controller.Controlador;

import java.awt.*;

public class InicioAdmin extends JFrame {

    private JTextField buscarContenido;
    private JTextField buscarUsuario;

    public void iniciar() {
        setTitle("Bienvenid@ a Haruna");
        setSize(800, 800);
        setResizable(false);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        imagenLogin imagenLogin = new imagenLogin("src/resources/inicioAdmin.png");
        setContentPane(imagenLogin);

        Image icon = new ImageIcon("src/resources/icon.jpg").getImage();
        setIconImage(icon);

        imagenLogin.setLayout(null);

        JButton botonContenido  = new JButton();
        botonContenido.setVisible(true);
        botonContenido.setBounds(356, 266, 72, 15);
        botonContenido.setContentAreaFilled(false);
        botonContenido.setBorderPainted(false);
        botonContenido.setFocusPainted(false);
        botonContenido.setOpaque(false);
        botonContenido.setEnabled(true);
        botonContenido.addActionListener(new Controlador.InicioAdminController.buscarContenidoListener(this));
        imagenLogin.add(botonContenido);

        JButton botonUsuario = new JButton();
        botonUsuario.setVisible(true);
        botonUsuario.setBounds(356, 398, 77, 15);
        botonUsuario.setContentAreaFilled(false);
        botonUsuario.setBorderPainted(false);
        botonUsuario.setFocusPainted(false);
        botonUsuario.setOpaque(false);
        botonUsuario.setEnabled(true);
        botonUsuario.addActionListener(new Controlador.InicioAdminController.buscarUsuarioListener(this));
        imagenLogin.add(botonUsuario);

        JButton botonCrearPelicula = new JButton();
        botonCrearPelicula.setVisible(true);
        botonCrearPelicula.setBounds(317, 506, 150, 10);
        botonCrearPelicula.setContentAreaFilled(false);
        botonCrearPelicula.setBorderPainted(false);
        botonCrearPelicula.setFocusPainted(false);
        botonCrearPelicula.setOpaque(false);
        botonCrearPelicula.setEnabled(true);
        imagenLogin.add(botonCrearPelicula);
        botonCrearPelicula.addActionListener(new Controlador.InicioAdminController.crearPeli(this));

        JButton botonCrearAlbum = new JButton();
        botonCrearAlbum.setVisible(true);
        botonCrearAlbum.setBounds(317, 540, 150, 11);
        botonCrearAlbum.setContentAreaFilled(false);
        botonCrearAlbum.setBorderPainted(false);
        botonCrearAlbum.setFocusPainted(false);
        botonCrearAlbum.setOpaque(false);
        botonCrearAlbum.setEnabled(true);
        imagenLogin.add(botonCrearAlbum);
        botonCrearAlbum.addActionListener(new Controlador.InicioAdminController.crearAlbum(this));

        JButton botonCrearComic = new JButton();
        botonCrearComic.setVisible(true);
        botonCrearComic.setBounds(330, 577, 123, 11);
        botonCrearComic.setContentAreaFilled(false);
        botonCrearComic.setBorderPainted(false);
        botonCrearComic.setFocusPainted(false);
        botonCrearComic.setOpaque(false);
        botonCrearComic.setEnabled(true);
        imagenLogin.add(botonCrearComic);
        botonCrearComic.addActionListener(new Controlador.InicioAdminController.crearComic(this));

        JButton botonCerrar = new JButton();
        botonCerrar.setVisible(true);
        botonCerrar.setBounds(334, 708, 110, 10);
        botonCerrar.setContentAreaFilled(false);
        botonCerrar.setBorderPainted(false);
        botonCerrar.setFocusPainted(false);
        botonCerrar.setOpaque(false);
        botonCerrar.setEnabled(true);
        imagenLogin.add(botonCerrar);
        botonCerrar.addActionListener(new Controlador.InicioAdminController.botonSalirListener(this));

        buscarContenido = new JTextField();
        buscarContenido.setBounds(290, 223, 202, 26);
        configurarTextField(buscarContenido);
        imagenLogin.add(buscarContenido);

        buscarUsuario = new JTextField();
        buscarUsuario.setBounds(290, 353, 202, 26);
        configurarTextField(buscarUsuario);
        imagenLogin.add(buscarUsuario);

        setVisible(true);
    }

    private void configurarTextField(JTextField textField) {
        textField.setOpaque(false);
        textField.setHorizontalAlignment(JTextField.CENTER);
        textField.setBorder(BorderFactory.createLineBorder(Color.decode("#827977")));
        textField.setFont(new Font("Courier New", Font.BOLD, 14));
        textField.setVisible(true);
    }


    public String obtenerContenido() {
        return buscarContenido.getText();
    }

    public String obtenerUsuario() {
        return new String(buscarUsuario.getText());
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
