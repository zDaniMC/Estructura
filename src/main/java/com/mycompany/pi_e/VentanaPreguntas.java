
package com.mycompany.pi_e;



import javax.swing.*;
import java.awt.*;
import java.util.*;
//En esta parte realizamos la ventana preguntas. KEVIN SANTANA MARULANDA 230232022
public class VentanaPreguntas extends JFrame {
    private ArrayList<Pregunta> listaPreguntas;
    private int indiceActual = 0;
    private Jugador jugador;
    private JLabel lblPregunta;
    private JButton[] botones;

    public VentanaPreguntas(Jugador jugador) {
        this.jugador = jugador;
        setTitle("Evaluación Interactiva - Estudiante: " + jugador.getNombre());
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        listaPreguntas = generarPreguntas();
        lblPregunta = new JLabel("", SwingConstants.CENTER);
        lblPregunta.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblPregunta, BorderLayout.NORTH);

        JPanel panelOpciones = new JPanel(new GridLayout(4, 1, 10, 10));
        panelOpciones.setBorder(BorderFactory.createEmptyBorder(20, 100, 20, 100));

        botones = new JButton[4];
        for (int i = 0; i < 4; i++) {
            botones[i] = new JButton();
            botones[i].setFont(new Font("Arial", Font.PLAIN, 14));
            botones[i].addActionListener(e -> verificarRespuesta(((JButton) e.getSource()).getText()));
            panelOpciones.add(botones[i]);
        }

        add(panelOpciones, BorderLayout.CENTER);

        // Mostrar la primera pregunta
        mostrarPregunta(listaPreguntas.get(indiceActual));
    }

    private void mostrarPregunta(Pregunta p) {
        lblPregunta.setText(p.getTexto());
        for (int i = 0; i < botones.length; i++) {
            if (i < p.getOpciones().length) {
                botones[i].setText(p.getOpciones()[i]);
                botones[i].setVisible(true);
            } else {
                botones[i].setVisible(false);
            }
        }
    }

    private void verificarRespuesta(String respuestaSeleccionada) {
        Pregunta actual = listaPreguntas.get(indiceActual);
        if (respuestaSeleccionada.equals(actual.getRespuestaCorrecta())) {
            jugador.aumentarPuntaje(10);
            JOptionPane.showMessageDialog(this, "¡Correcto!");
        } else {
            JOptionPane.showMessageDialog(this, "Incorrecto. La respuesta era: " + actual.getRespuestaCorrecta());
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

    private ArrayList<Pregunta> generarPreguntas() {
        ArrayList<Pregunta> preguntas = new ArrayList<>();
        preguntas.add(new Pregunta("¿Cuál es la capital de Colombia?",
                new String[]{"Bogotá", "Medellín", "Cali", "Barranquilla"}, "Bogotá"));
        preguntas.add(new Pregunta("¿Cuánto es 5 * 6?",
                new String[]{"11", "30", "26", "36"}, "30"));
        preguntas.add(new Pregunta("¿Cuál es el planeta más grande del sistema solar?",
                new String[]{"Tierra", "Júpiter", "Saturno", "Marte"}, "Júpiter"));
        preguntas.add(new Pregunta("¿Qué lenguaje usamos para crear esta app?",
                new String[]{"Python", "C++", "Java", "JavaScript"}, "Java"));
        preguntas.add(new Pregunta("¿Quién desarrolló la teoría de la relatividad?",
                new String[]{"Newton", "Einstein", "Tesla", "Galileo"}, "Einstein"));
        preguntas.add(new Pregunta("¿Cuál es el océano más grande?",
                new String[]{"Atlántico", "Índico", "Pacífico", "Ártico"}, "Pacífico"));
        preguntas.add(new Pregunta("¿Cuántos continentes hay en el mundo?",
                new String[]{"5", "6", "7", "8"}, "7"));
        return preguntas;
    }
}
