/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author PC
 */


/**
 * Clase abstracta Asignatura.
 *
 * Representa una asignatura del libro interactivo.
 * Guarda el título y la pregunta que se está evaluando.
 *
 */


public abstract class Asignatura implements Evaluable {

    // Pregunta actual de la asignatura
    private Pregunta pregunta;

    // Título de la asignatura
    private String titulo;


    /**
     * Constructor vacío.
     */
    public Asignatura() {

    } // Fin del constructor vacío


    /**
     * Constructor que recibe el título.
     *
     * @param titulo nombre de la asignatura
     */
    public Asignatura(String titulo) {

        this.titulo = titulo;

    } // Fin del constructor con título


    /**
     * Obtiene la pregunta actual.
     */
    public Pregunta getPregunta() {

        return pregunta;

    } // Fin del método getPregunta


    /**
     * Guarda la pregunta actual.
     *
     * @param pregunta pregunta que se desea guardar
     */
    public void setPregunta(Pregunta pregunta) {

        this.pregunta = pregunta;

    } // Fin del método setPregunta


    /**
     * Obtiene el título de la asignatura.
     */
    public String getTitulo() {

        return titulo;

    } // Fin del método getTitulo


    /**
     * Cambia el título de la asignatura.
     *
     * @param titulo nuevo título
     */
    public void setTitulo(String titulo) {

        this.titulo = titulo;

    } // Fin del método setTitulo


    /**
     * Evalúa la respuesta del estudiante.
     *
     * Las clases hijas implementan este método.
     */
    public abstract boolean evaluarRespuesta(String respuesta);

} // Fin de la clase Asignatura

