package com.mycompany.pi_e;
import javax.swing.*;
import java.awt.*;

public class VentanaInicio extends JFrame {
    private JTextField txtNombre;
    private JButton btnIniciar;

    public VentanaInicio() {
        setTitle("Ingreso al Sistema Educativo");
        setSize(350, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 1));

        JLabel lblTitulo = new JLabel("Bienvenido al Sistema Interactivo", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));

        txtNombre = new JTextField();
        txtNombre.setHorizontalAlignment(JTextField.CENTER);
        txtNombre.setToolTipText("Escribe tu nombre");

        btnIniciar = new JButton("Iniciar Evaluación");

        btnIniciar.addActionListener(e -> {
            String nombre = txtNombre.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor ingresa tu nombre.");
                return;
            }

            // Abre la ventana de preguntas
            ClienteEstudiante app = new ClienteEstudiante(nombre);
            app.setVisible(true);
            dispose();
        });

        add(lblTitulo);
        add(txtNombre);
        add(btnIniciar);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new VentanaInicio().setVisible(true);
        });
    }
}
