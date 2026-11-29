/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 *
 */
//Esta calae guarda los enunciados de las preguntas,respuestas correctas
// evaluaciones y talez la retroalimentacion
// En caso que esta no se muestre en ventana aparte en vista
    
   public class Pregunta implements Evaluable {

    private String enunciado;
    private String respuestaCorrecta;
    private int puntuacion;
    private String explicacion;
    public Pregunta() {
        this("", "", 1, "");
    }

    public Pregunta(String enunciado, String respuestaCorrecta,
                    int puntuacion, String explicacion) {
        this.enunciado = enunciado;
        this.respuestaCorrecta = respuestaCorrecta;
        this.puntuacion = puntuacion;
        this.explicacion = explicacion;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public void setEnunciado(String enunciado) {
        this.enunciado = enunciado;
    }

    public String getRespuestaCorrecta() {
        return respuestaCorrecta;
    }

    public void setRespuestaCorrecta(String respuestaCorrecta) {
        this.respuestaCorrecta = respuestaCorrecta;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(int puntuacion) {
        this.puntuacion = puntuacion;
    }

    public String getExplicacion() {
        return explicacion;
    }

    public void setExplicacion(String explicacion) {
        this.explicacion = explicacion;
    }

    @Override
    public boolean evaluarRespuesta(String respuesta) {
        return respuesta != null
                && respuesta.trim().equalsIgnoreCase(
                        respuestaCorrecta.trim());
    }

    public void preguntasEspanol() {
        // Las preguntas se cargan desde la clase Capitulo.
    }

    public void preguntasMatematicas() {
        // Reservado para futuras actividades.
    }
}
 
    
    
