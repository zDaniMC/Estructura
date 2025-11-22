
package com.mycompany.pi_e;
// Archivo: Pregunta.java
import java.util.Arrays;

public class Pregunta {
    private String enunciado;
    private String[] opciones;
    private String respuestaCorrecta;

    public Pregunta(String enunciado, String[] opciones, String respuestaCorrecta) {
        this.enunciado = enunciado;
        this.opciones = opciones;
        this.respuestaCorrecta = respuestaCorrecta;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public String[] getOpciones() {
        return opciones;
    }

    public boolean verificarRespuesta(String respuesta) {
        return respuestaCorrecta.equalsIgnoreCase(respuesta);
    }

    @Override
    public String toString() {
        return enunciado + " " + Arrays.toString(opciones);
    }

    String getTexto() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    Object getRespuestaCorrecta() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
