package view;

import javax.swing.*;

import controller.Controlador;

import java.awt.*;

public class InfoContenido extends JFrame {

    private JTextField nombre;
    private JTextField precio;
    private JTextField id;
    private JTextField extra1;
    private JTextField extra2;
    private JTextField extra3;

    public void iniciar() {
        setTitle("Bienvenid@ a Haruna");
        setSize(800, 800);
        setResizable(false);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        imagenLogin imagenLogin = new imagenLogin("src/resources/infoContenido.png");
        setContentPane(imagenLogin);

        Image icon = new ImageIcon("src/resources/icon.jpg").getImage();
        setIconImage(icon);

        imagenLogin.setLayout(null);

        JButton botonModificar = new JButton();
        botonModificar.setVisible(true);
        botonModificar.setBounds(341, 508, 101, 10);
        botonModificar.setContentAreaFilled(false);
        botonModificar.setBorderPainted(false);
        botonModificar.setFocusPainted(false);
        botonModificar.setOpaque(false);
        botonModificar.setEnabled(true);
        imagenLogin.add(botonModificar);
        botonModificar.addActionListener(new Controlador.infoContenido.botonModificarListener(this));

        JButton botonSalir = new JButton();
        botonSalir.setVisible(true);
        botonSalir.setBounds(362, 685, 77, 15);
        botonSalir.setContentAreaFilled(false);
        botonSalir.setBorderPainted(false);
        botonSalir.setFocusPainted(false);
        botonSalir.setOpaque(false);
        botonSalir.setEnabled(true);
        imagenLogin.add(botonSalir);
        botonSalir.addActionListener(new Controlador.infoContenido.botonSalir(this));

        nombre = new JTextField();
        nombre.setBounds(181, 195, 150, 26);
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

        extra1 = new JTextField();
        extra1.setBounds(451, 195, 150, 26);
        configurarTextField(extra1);
        imagenLogin.add(extra1);

        extra2 = new JTextField();
        extra2.setBounds(451, 262, 150, 26);
        configurarTextField(extra2);
        imagenLogin.add(extra2);

        extra3 = new JTextField();
        extra3.setBounds(451, 330, 150, 26);
        configurarTextField(extra3);
        imagenLogin.add(extra3);

        setVisible(true);
    }

    private void configurarTextField(JTextField textField) {
        textField.setOpaque(false);
        textField.setHorizontalAlignment(JTextField.CENTER);
        textField.setBorder(BorderFactory.createLineBorder(Color.decode("#827977")));
        textField.setFont(new Font("Courier New", Font.BOLD, 14));
        textField.setVisible(true);
    }


    public JTextField obtenerNombre() {
        return nombre;
    }

    public JTextField obtenerPrecio() {
        return precio;
    }

    public JTextField obtenerId(){
        return id;
    }

    public JTextField obtenerExtra1(){
        return extra1;
    }

    public JTextField obtenerExtra2(){
        return extra2;
    }

    public JTextField obtenerExtra3(){
        return extra3;
    }

    public String obtenerNombreString(){
        return new String(nombre.getText());
    }

    public String obtenerPrecioString(){
        return new String(precio.getText());
    }

    public String obtenerIdString(){
        return new String(id.getText());
    }

    public String obtenerExtra1String(){
        return new String(extra1.getText());
    }

    public String obtenerExtra2String(){
        return new String(extra2.getText());
    }

    public String obtenerExtra3String(){
        return new String(extra3.getText());
    }

    public void setNombre(JTextField nombre, String dato){
        nombre.setText(dato);
    }

    public void setPrecio(JTextField nombre, String dato){
        nombre.setText(dato);
    }

    public void setID(JTextField nombre, String dato){
        nombre.setText(dato);
    }

    public void setExtra1(JTextField nombre, String dato){
        nombre.setText(dato);
    }

    public void setExtra2(JTextField nombre, String dato){
        nombre.setText(dato);
    }

    public void setExtra3(JTextField nombre, String dato){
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
