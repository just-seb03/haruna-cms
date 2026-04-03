package view;

import javax.swing.*;

import controller.Controlador;

import java.awt.*;



public class Info extends JFrame {

    JTextField nombre;
    JTextField precio;

    JTextField usuario;

    public void iniciar() {
        setTitle("Buscar por nombre");
        setSize(800, 800);
        setResizable(false);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        imagenLogin imagenLogin = new imagenLogin("src/resources/info.png");
        setContentPane(imagenLogin);

        Image icon = new ImageIcon("src/resources/icon.jpg").getImage();
        setIconImage(icon);

        imagenLogin.setLayout(null);

        nombre = new JTextField();
        nombre.setVisible(true);
        configurarTextField(nombre);
        imagenLogin.add(nombre);
        nombre.setBounds(316,220,150,24);
        nombre.setEditable(false);

        precio = new JTextField();
        precio.setVisible(true);
        configurarTextField(precio);
        imagenLogin.add(precio);
        precio.setBounds(316,286,150,24);
        precio.setEditable(false);


        JButton botonSalir = new JButton();
        botonSalir.setVisible(true);
        botonSalir.setBounds(363,680, 65, 15);
        imagenLogin.add(botonSalir);
        botonSalir.setContentAreaFilled(false);
        botonSalir.setBorderPainted(false);
        botonSalir.setFocusPainted(false);
        botonSalir.setOpaque(false);
        botonSalir.setEnabled(true);
        botonSalir.addActionListener(new Controlador.infoController.botonSalirListener(this));

        JButton botonVer = new JButton();
        botonVer.setVisible(true);
        botonVer.setBounds(374,476,40,15);
        imagenLogin.add(botonVer);
        botonVer.setContentAreaFilled(false);
        botonVer.setBorderPainted(false);
        botonVer.setFocusPainted(false);
        botonVer.setOpaque(false);
        botonVer.setEnabled(true);
        botonVer.addActionListener(new Controlador.infoController.botonVerListener(this));

        JButton botonComprar = new JButton();
        botonComprar.setVisible(true);
        botonComprar.setBounds(343,516,105,15);
        imagenLogin.add(botonComprar);
        botonComprar.setContentAreaFilled(false);
        botonComprar.setBorderPainted(false);
        botonComprar.setFocusPainted(false);
        botonComprar.setOpaque(false);
        botonComprar.setEnabled(true);
        botonComprar.addActionListener(new Controlador.infoController.botonComprarListener(this));

        JButton botonRegalar = new JButton();
        botonRegalar.setVisible(true);
        botonRegalar.setBounds(269,558,87,15);
        imagenLogin.add(botonRegalar);
        botonRegalar.setContentAreaFilled(false);
        botonRegalar.setBorderPainted(false);
        botonRegalar.setFocusPainted(false);
        botonRegalar.setOpaque(false);
        botonRegalar.setEnabled(true);
        botonRegalar.addActionListener(new Controlador.infoController.botonRegalarListener(this));

        JButton botonDeseo = new JButton();
        botonDeseo.setVisible(true);
        botonDeseo.setBounds(303,596,175,15);
        imagenLogin.add(botonDeseo);
        botonDeseo.setContentAreaFilled(false);
        botonDeseo.setBorderPainted(false);
        botonDeseo.setFocusPainted(false);
        botonDeseo.setOpaque(false);
        botonDeseo.setEnabled(true);
        botonDeseo.addActionListener(new Controlador.infoController.BotonDeseoListener(this));

        usuario = new JTextField();
        configurarTextField(usuario);
        imagenLogin.add(usuario);
        usuario.setVisible(true);
        usuario.setBounds(366,552,150,25);

        setVisible(true);
    }

    public void apagar(){
        setVisible(false);
    }

    public JTextField obtenerUsuario(){
        return usuario;
    }

    private void configurarTextField(JTextField textField) {
        textField.setOpaque(false);
        textField.setHorizontalAlignment(JTextField.CENTER);
        textField.setBorder(BorderFactory.createLineBorder(Color.decode("#827977")));
        textField.setFont(new Font("Courier New", Font.BOLD, 14));
        textField.setVisible(true);
    }

    public void setField(JTextField textField, String texto){
        textField.setText(texto);
    }

    public JTextField getNombreField(){
        return nombre;
    }

    public JTextField getPrecioField(){
        return precio;
    }

    public String getUsuarioField(){
        return new String(usuario.getText());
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
