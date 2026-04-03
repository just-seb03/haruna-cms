package view;

import javax.swing.*;
import java.awt.*;

import controller.Controlador;

public class InfoUsuario extends JFrame {

    private JTextField nombreUsuario;
    private JTextField contraseñaUsuario;
    private JTextField correoUsuario;
    private JTextField bioUsuario;


    public void iniciar() {
        setTitle("Bienvenid@ a Haruna");
        setSize(800, 800);
        setResizable(false);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        imagenLogin imagenLogin = new imagenLogin("src/resources/infoUsuario.png");
        setContentPane(imagenLogin);

        Image icon = new ImageIcon("src/resources/icon.jpg").getImage();
        setIconImage(icon);

        imagenLogin.setLayout(null);

        JButton botonLogin = new JButton();
        botonLogin.setVisible(true);
        botonLogin.setBounds(310, 560, 165, 15);
        botonLogin.setContentAreaFilled(false);
        botonLogin.setBorderPainted(false);
        botonLogin.setFocusPainted(false);
        botonLogin.setOpaque(false);
        botonLogin.setEnabled(true);
        imagenLogin.add(botonLogin);
        botonLogin.addActionListener(new Controlador.usuarioController.botonBanearListener(this));

        JButton botonSalir = new JButton();
        botonSalir.setVisible(true);
        botonSalir.setBounds(362, 685, 77, 15);
        botonSalir.setContentAreaFilled(false);
        botonSalir.setBorderPainted(false);
        botonSalir.setFocusPainted(false);
        botonSalir.setOpaque(false);
        botonSalir.setEnabled(true);
        imagenLogin.add(botonSalir);
        botonSalir.addActionListener(new Controlador.usuarioController.botonSalirListener(this));

        nombreUsuario = new JTextField();
        nombreUsuario.setBounds(316, 220, 152, 23);
        configurarTextField(nombreUsuario);
        imagenLogin.add(nombreUsuario);
        nombreUsuario.setEditable(false);

        contraseñaUsuario = new JTextField();
        contraseñaUsuario.setBounds(316, 287, 152, 23);
        configurarTextField(contraseñaUsuario);
        imagenLogin.add(contraseñaUsuario);
        contraseñaUsuario.setEditable(false);

        correoUsuario = new JTextField();
        correoUsuario.setBounds(318, 354, 151, 25);
        configurarTextField(correoUsuario);
        imagenLogin.add(correoUsuario);
        correoUsuario.setEditable(false);

        bioUsuario = new JTextField();
        bioUsuario.setBounds(80, 420, 625, 25);
        configurarTextField(bioUsuario);
        imagenLogin.add(bioUsuario);
        bioUsuario.setEditable(false);

        setVisible(true);
    }

    private void configurarTextField(JTextField textField) {
        textField.setOpaque(false);
        textField.setHorizontalAlignment(JTextField.CENTER);
        textField.setBorder(BorderFactory.createLineBorder(Color.decode("#827977")));
        textField.setFont(new Font("Courier New", Font.BOLD, 14));
        textField.setVisible(true);
    }


    public JTextField obtenerUsuario(){
        return nombreUsuario;
    }

    public String obtenerUsuarioString(){
        return new String(nombreUsuario.getText());
    }

    public JTextField obtenerContraseña(){
        return contraseñaUsuario;
    }

    public JTextField obtenerCorreo(){
        return correoUsuario;
    }

    public JTextField obtenerBio(){
        return bioUsuario;
    }

    public void setText(JTextField nombre, String dato){
        nombre.setText(dato);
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
