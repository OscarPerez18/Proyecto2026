/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author blood
 */
//Esta calae guarda los enunciados de las preguntas,respuestas correctas
// evaluaciones y talez la retroalimentacion
// En caso que esta no se muestre en ventana aparte en vists
public class Pregunta {

    private String enunciado;
    private String respuestaCorrecta;

    //se evalua su uso
    //private String explicaion;
    // se quita puntuacion ya que nos basamos en vidas
//Constructor vacio
    public Pregunta() {
    }

    public Pregunta(String enunciado, String respuestaCorrecta) {
        this.enunciado = enunciado;
        this.respuestaCorrecta = respuestaCorrecta;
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

    //falta agregar get y set de explicaon
    //Esta evaluacion devuelve true si acierta y false si falla 
    //Por lo que el controlador se va a encargaer de actualizar 
    //las vidas en base a este metodo
    public boolean evaluarRespuesta(String respuesta) {
        return respuesta.equalsIgnoreCase(respuestaCorrecta);
    }

}
