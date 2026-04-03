package view;

import javax.swing.*;

import controller.Controlador;

import java.awt.*;

public class SignUp extends JFrame {

    private JTextField nombreUsuario;
    private JPasswordField contraseñaUsuario;
    private JTextField correoUsuario;
    private JTextField bioUsuario;


    public void iniciar() {
        setTitle("Inscribirse");
        setSize(800, 800);
        setResizable(false);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        imagenLogin imagenLogin = new imagenLogin("src/resources/signup.png");
        setContentPane(imagenLogin);

        Image icon = new ImageIcon("src/resources/icon.jpg").getImage();
        setIconImage(icon);

        imagenLogin.setLayout(null);

        JButton botonSignUp = new JButton();
        botonSignUp.setVisible(true);
        botonSignUp.setBounds(78,657, 77, 15);
        imagenLogin.add(botonSignUp);
        botonSignUp.setContentAreaFilled(false);
        botonSignUp.setBorderPainted(false);
        botonSignUp.setFocusPainted(false);
        botonSignUp.setOpaque(false);
        botonSignUp.setEnabled(true);
        botonSignUp.addActionListener(new Controlador.SignUpController.BotonSignUpListener(this));

        JButton botonAtras = new JButton();
        botonAtras.setVisible(true);
        botonAtras.setBounds(290,657, 77, 15);
        imagenLogin.add(botonAtras);
        botonAtras.setContentAreaFilled(false);
        botonAtras.setBorderPainted(false);
        botonAtras.setFocusPainted(false);
        botonAtras.setOpaque(false);
        botonAtras.setEnabled(true);
        botonAtras.addActionListener(new Controlador.SignUpController.BotonAtrasListener(this));

        nombreUsuario = new JTextField();
        nombreUsuario.setBounds(77, 367, 293, 26);
        nombreUsuario.setOpaque(false);
        nombreUsuario.setHorizontalAlignment(JTextField.CENTER);
        nombreUsuario.setBorder(BorderFactory.createLineBorder(Color.decode("#827977")));
        nombreUsuario.setFont(new Font("Courier New", Font.BOLD, 14));
        nombreUsuario.setVisible(true);
        imagenLogin.add(nombreUsuario);

        contraseñaUsuario = new JPasswordField();
        contraseñaUsuario.setBounds(77, 434, 293, 26);
        contraseñaUsuario.setOpaque(false);
        contraseñaUsuario.setHorizontalAlignment(JPasswordField.CENTER);
        contraseñaUsuario.setBorder(BorderFactory.createLineBorder(Color.decode("#827977")));
        contraseñaUsuario.setFont(new Font("Courier New", Font.BOLD, 14));
        contraseñaUsuario.setVisible(true);
        imagenLogin.add(contraseñaUsuario);

        correoUsuario = new JTextField();
        correoUsuario.setBounds(77, 500, 293, 26);
        correoUsuario.setOpaque(false);
        correoUsuario.setHorizontalAlignment(JPasswordField.CENTER);
        correoUsuario.setBorder(BorderFactory.createLineBorder(Color.decode("#827977")));
        correoUsuario.setFont(new Font("Courier New", Font.BOLD, 14));
        correoUsuario.setVisible(true);
        imagenLogin.add(correoUsuario);

        bioUsuario = new JTextField();
        bioUsuario.setBounds(77, 566, 293, 26);
        bioUsuario.setOpaque(false);
        bioUsuario.setHorizontalAlignment(JPasswordField.CENTER);
        bioUsuario.setBorder(BorderFactory.createLineBorder(Color.decode("#827977")));
        bioUsuario.setFont(new Font("Courier New", Font.BOLD, 14));
        bioUsuario.setVisible(true);
        imagenLogin.add(bioUsuario);


        setVisible(true);
    }

    public String obtenerNombre(){
            return new String(nombreUsuario.getText());
        }

    public String obtenerContraseña(){
        return new String(contraseñaUsuario.getPassword());
    }

    public String obtenerCorreo(){
        return new String(correoUsuario.getText());
    }

    public String obtenerBio(){
        return new String(bioUsuario.getText());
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
