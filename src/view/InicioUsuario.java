package view;

import javax.swing.*;


import controller.Controlador;

import java.awt.*;

public class InicioUsuario extends JFrame {

    private JTextField buscarTitulo;
    private JTextField buscarAutor;
    private JTextField buscarUsuario;

    private JTextArea tusArchivos;
    private JTextArea tusDeseos;
    private JTextArea tusAmigos;

    public void iniciar() {
        setTitle("Haruna");
        setSize(800, 800);
        setResizable(false);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        imagenLogin imagenLogin = new imagenLogin("src/resources/inicioUsuario.png");
        setContentPane(imagenLogin);

        Image icon = new ImageIcon("src/resources/icon.jpg").getImage();
        setIconImage(icon);

        imagenLogin.setLayout(null);

        JButton botonBuscarNombre = new JButton();
        botonBuscarNombre.setVisible(true);
        botonBuscarNombre.setBounds(275,230, 76, 15);
        imagenLogin.add(botonBuscarNombre);
        botonBuscarNombre.setContentAreaFilled(false);
        botonBuscarNombre.setBorderPainted(false);
        botonBuscarNombre.setFocusPainted(false);
        botonBuscarNombre.setOpaque(false);
        botonBuscarNombre.setEnabled(true);
        botonBuscarNombre.addActionListener(new Controlador.InicioUsuarioController.BotonBuscarNombreListener(this));

        JButton botonBuscarAutor = new JButton();
        botonBuscarAutor.setVisible(true);
        botonBuscarAutor.setBounds(270,304, 80, 15);
        imagenLogin.add(botonBuscarAutor);
        botonBuscarAutor.setContentAreaFilled(false);
        botonBuscarAutor.setBorderPainted(false);
        botonBuscarAutor.setFocusPainted(false);
        botonBuscarAutor.setOpaque(false);
        botonBuscarAutor.setEnabled(true);
        botonBuscarAutor.addActionListener(new Controlador.InicioUsuarioController.BotonBuscarAutorListener(this));
        imagenLogin.add(botonBuscarAutor);

        JButton botonBuscarUsuario = new JButton();
        botonBuscarUsuario .setVisible(true);
        botonBuscarUsuario .setBounds(270,372, 80, 15);
        imagenLogin.add(botonBuscarUsuario );
        botonBuscarUsuario .setContentAreaFilled(false);
        botonBuscarUsuario .setBorderPainted(false);
        botonBuscarUsuario .setFocusPainted(false);
        botonBuscarUsuario .setOpaque(false);
        botonBuscarUsuario .setEnabled(true);
        botonBuscarUsuario .addActionListener(new Controlador.InicioUsuarioController.buscarUsuarioListener(this));
        imagenLogin.add(botonBuscarUsuario );

        JButton cerrarSesion = new JButton();
        cerrarSesion.setVisible(true);
        cerrarSesion.setBounds(265,725, 108, 15);
        imagenLogin.add(cerrarSesion);
        cerrarSesion.setContentAreaFilled(false);
        cerrarSesion.setBorderPainted(false);
        cerrarSesion.setFocusPainted(false);
        cerrarSesion.setOpaque(false);
        cerrarSesion.setEnabled(true);
        cerrarSesion.addActionListener(new Controlador.InicioUsuarioController.CerrarSesionListener(this));

        buscarTitulo = new JTextField();
        buscarTitulo.setBounds(51, 225, 202, 30);
        buscarTitulo.setOpaque(false);
        buscarTitulo.setHorizontalAlignment(JTextField.CENTER);
        buscarTitulo.setBorder(BorderFactory.createLineBorder(Color.decode("#827977")));
        buscarTitulo.setFont(new Font("Courier New", Font.BOLD, 14));
        buscarTitulo.setVisible(true);
        imagenLogin.add(buscarTitulo);

        buscarAutor = new JTextField();
        buscarAutor.setBounds(51, 298 , 202, 28);
        buscarAutor.setOpaque(false);
        buscarAutor.setHorizontalAlignment(JPasswordField.CENTER);
        buscarAutor.setBorder(BorderFactory.createLineBorder(Color.decode("#827977")));
        buscarAutor.setFont(new Font("Courier New", Font.BOLD, 14));
        buscarAutor.setVisible(true);
        imagenLogin.add(buscarAutor);

        buscarUsuario = new JTextField();
        buscarUsuario.setBounds(51, 370 , 202, 28);
        buscarUsuario.setOpaque(false);
        buscarUsuario.setHorizontalAlignment(JPasswordField.CENTER);
        buscarUsuario.setBorder(BorderFactory.createLineBorder(Color.decode("#827977")));
        buscarUsuario.setFont(new Font("Courier New", Font.BOLD, 14));
        buscarUsuario.setVisible(true);
        imagenLogin.add(buscarUsuario);

        tusArchivos = new JTextArea();
        tusArchivos.setText("Tu texto aquí");
        tusArchivos.setEditable(false);
        tusArchivos.setOpaque(false);
        tusArchivos.setFont(new Font("Courier New", Font.PLAIN, 14));
        tusArchivos.setForeground(Color.WHITE);
        imagenLogin.add(tusArchivos);
        tusArchivos.setBounds(392, 43, 390, 200);

        setVisible(true);

        tusDeseos = new JTextArea();
        tusDeseos.setText("Deseos");
        tusDeseos.setEditable(false);
        tusDeseos.setBounds(392, 284, 390, 200);
        tusDeseos.setOpaque(false);
        tusDeseos.setFont(new Font("Courier New", Font.PLAIN, 14));
        tusDeseos.setForeground(Color.WHITE);
        imagenLogin.add(tusDeseos);

        tusAmigos = new JTextArea();
        tusAmigos.setText("Amigos");
        tusAmigos.setEditable(false);
        tusAmigos.setBounds(392, 527, 390, 200);
        tusAmigos.setOpaque(false);
        tusAmigos.setFont(new Font("Courier New", Font.PLAIN, 14));
        tusAmigos.setForeground(Color.WHITE);
        imagenLogin.add(tusAmigos);
    }

    public String obtenerNombre(){
        return new String(buscarTitulo.getText());
    }

    public String obtenerAutor(){
        return new String(buscarAutor.getText());
    }

    public String obtenerUsuario(){
        return new String(buscarUsuario.getText());
    }

    public JTextArea getArchivos(){
        return tusArchivos;
    }

    public JTextArea getDeseos(){
        return tusDeseos;
    }

    public JTextArea getAmigos(){
        return tusAmigos;
    }

    public void setArea(JTextArea area, String contenido) {
        area.setText(contenido);
    }

    public void apagar(){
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
