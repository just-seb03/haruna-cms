package view;

import javax.swing.*;
import controller.Controlador;
import java.awt.*;

public class Login extends JFrame {

    private JTextField nombreUsuario;
    private JPasswordField contraseñaUsuario;

    public void iniciar() {
        setTitle("Bienvenid@ a Haruna");
        setSize(800, 800);
        setResizable(false);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        imagenLogin imagenLogin = new imagenLogin("src/resources/login.png");
        setContentPane(imagenLogin);

        Image icon = new ImageIcon("src/resources/icon.jpg").getImage();
        setIconImage(icon);

        imagenLogin.setLayout(null);

        JButton botonLogin = new JButton();
        botonLogin.setVisible(true);
        botonLogin.setBounds(243, 500, 65, 15);
        botonLogin.setContentAreaFilled(false);
        botonLogin.setBorderPainted(false);
        botonLogin.setFocusPainted(false);
        botonLogin.setOpaque(false);
        botonLogin.setEnabled(true);
        botonLogin.addActionListener(new Controlador.LoginController.BotonLoginListener(this));
        imagenLogin.add(botonLogin);

        JButton botonSignUp = new JButton();
        botonSignUp.setVisible(true);
        botonSignUp.setBounds(462, 500, 77, 15);
        botonSignUp.setContentAreaFilled(false);
        botonSignUp.setBorderPainted(false);
        botonSignUp.setFocusPainted(false);
        botonSignUp.setOpaque(false);
        botonSignUp.setEnabled(true);
        botonSignUp.addActionListener(new Controlador.LoginController.BotonSignUpListener(this));
        imagenLogin.add(botonSignUp);

        nombreUsuario = new JTextField();
        nombreUsuario.setBounds(245, 367, 293, 26);
        configurarTextField(nombreUsuario);
        imagenLogin.add(nombreUsuario);

        contraseñaUsuario = new JPasswordField();
        contraseñaUsuario.setBounds(245, 434, 293, 26);
        configurarTextField(contraseñaUsuario);
        imagenLogin.add(contraseñaUsuario);

        setVisible(true);
    }

    private void configurarTextField(JTextField textField) {
        textField.setOpaque(false);
        textField.setHorizontalAlignment(JTextField.CENTER);
        textField.setBorder(BorderFactory.createLineBorder(Color.decode("#827977")));
        textField.setFont(new Font("Courier New", Font.BOLD, 14));
        textField.setVisible(true);
    }


    public String obtenerNombreUsuario() {
        return new String(nombreUsuario.getText());
    }

    public String obtenerContraseñaUsuario() {
        return new String(contraseñaUsuario.getPassword());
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
