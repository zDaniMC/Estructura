package com.mycompany.pi_e;

import javax.swing.*;
import java.awt.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;
//clase estudiante
public class ClienteEstudiante extends JFrame {
    private JLabel lblPregunta;
    private JRadioButton[] opcionesBtn;
    private ButtonGroup grupoOpciones;
    private JButton btnResponder;
    private JLabel lblResultado;
    private Stack<Pregunta> historial;
    private Jugador jugador;
    private List<Pregunta> listaPreguntas;
    private int indiceActual = 0;

    public ClienteEstudiante(String nombre) {
        jugador = new Jugador(nombre);
        historial = new Stack<>();

        setTitle("Evaluación - Estudiante: " + nombre);
        setSize(450, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        lblPregunta = new JLabel("Esperando pregunta...", SwingConstants.CENTER);
        lblPregunta.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblPregunta, BorderLayout.NORTH);

        JPanel opcionesPanel = new JPanel(new GridLayout(4, 1));
        grupoOpciones = new ButtonGroup();
        opcionesBtn = new JRadioButton[4];

        for (int i = 0; i < 4; i++) {
            opcionesBtn[i] = new JRadioButton("Opción " + (i + 1));
            grupoOpciones.add(opcionesBtn[i]);
            opcionesPanel.add(opcionesBtn[i]);
        }

        add(opcionesPanel, BorderLayout.CENTER);

        btnResponder = new JButton("Responder");
        lblResultado = new JLabel(" ", SwingConstants.CENTER);

        JPanel bottomPanel = new JPanel(new GridLayout(2, 1));
        bottomPanel.add(btnResponder);
        bottomPanel.add(lblResultado);
        add(bottomPanel, BorderLayout.SOUTH);

        btnResponder.addActionListener(e -> verificarRespuesta());

        cargarPreguntas();
        mostrarPregunta(listaPreguntas.get(0));
    }
// En este apartado se cargan las preguntas 
    private void cargarPreguntas() {
        listaPreguntas = new ArrayList<>();

        listaPreguntas.add(new Pregunta(
            "¿Cuál es la capital de Francia?",
            new String[]{"Londres", "París", "Roma", "Madrid"},
            "París"
        ));
        listaPreguntas.add(new Pregunta(
            "¿Cuánto es 5 x 6?",
            new String[]{"11", "30", "25", "28"},
            "30"
        ));
        listaPreguntas.add(new Pregunta(
            "¿Cuál es el planeta más grande del Sistema Solar?",
            new String[]{"Marte", "Tierra", "Júpiter", "Saturno"},
            "Júpiter"
        ));
        listaPreguntas.add(new Pregunta(
            "¿Quién escribió 'Don Quijote de la Mancha'?",
            new String[]{"Cervantes", "Shakespeare", "Neruda", "Borges"},
            "Cervantes"
        ));
        listaPreguntas.add(new Pregunta(
            "¿Qué gas respiran los seres humanos?",
            new String[]{"Oxígeno", "Dióxido de carbono", "Nitrógeno", "Helio"},
            "Oxígeno"
        ));
    }

    public void mostrarPregunta(Pregunta p) {
        historial.push(p);
        lblPregunta.setText(p.getEnunciado());
        String[] ops = p.getOpciones();

        for (int i = 0; i < opcionesBtn.length; i++) {
            if (i < ops.length) {
                opcionesBtn[i].setText(ops[i]);
                opcionesBtn[i].setVisible(true);
            } else {
                opcionesBtn[i].setVisible(false);
            }
        }

        grupoOpciones.clearSelection();
        lblResultado.setText(" ");
    }

    private void verificarRespuesta() {
        if (historial.isEmpty()) return;
        Pregunta actual = historial.peek();
        String respuestaSeleccionada = null;

        for (JRadioButton btn : opcionesBtn) {
            if (btn.isSelected()) {
                respuestaSeleccionada = btn.getText();
                break;
            }
        }

        if (respuestaSeleccionada == null) {
            JOptionPane.showMessageDialog(this, "Selecciona una respuesta.");
            return;
        }

        if (actual.verificarRespuesta(respuestaSeleccionada)) {
            jugador.agregarPuntaje(10);
            lblResultado.setText("✅ Correcto! Puntaje: " + jugador.getPuntaje());
        } else {
            lblResultado.setText("❌ Incorrecto. Puntaje: " + jugador.getPuntaje());
        }

        siguientePregunta();
    }

    private void siguientePregunta() {
        indiceActual++;
        if (indiceActual < listaPreguntas.size()) {
            mostrarPregunta(listaPreguntas.get(indiceActual));
        } else {
            JOptionPane.showMessageDialog(this,
                "¡Evaluación finalizada!\nPuntaje total: " + jugador.getPuntaje(),
                "Fin del juego", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        }
    }
}
