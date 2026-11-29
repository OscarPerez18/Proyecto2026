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
 * Clase Explorador.
 * Representa al personaje que acumula puntos al completar retos.
 */
public class Explorador extends Personajes {

    private int puntos;
    private String rasgoUnico;

    // Constructor sin parámetros
    public Explorador() {
        this(0, "Explorador", 3);
    } // Fin del constructor Explorador

    // Constructor con parámetros
    public Explorador(int puntos, String nombre, int vidas) {
        super(nombre, vidas, "Normal");
        this.puntos = Math.max(0, puntos);
    } // Fin del constructor Explorador

    // Obtener los puntos
    public int getPuntos() {
        return puntos;
    } // Fin del método getPuntos

    // Modificar los puntos
    public void setPuntos(int puntos) {
        this.puntos = Math.max(0, puntos);
    } // Fin del método setPuntos

    // Obtener el rasgo único
    public String getRasgoUnico() {
        return rasgoUnico;
    } // Fin del método getRasgoUnico

    // Modificar el rasgo único
    public void setRasgoUnico(String rasgoUnico) {
        this.rasgoUnico = rasgoUnico;
    } // Fin del método setRasgoUnico

    // Ganar un punto
    public void ganarPuntos() {
        puntos++;
    } // Fin del método ganarPuntos

    // Ganar una cantidad de puntos
    public void ganarPuntos(int cantidad) {
        if (cantidad > 0) {
            puntos += cantidad;
        } // Fin del if
    } // Fin del método ganarPuntos

    // Habilidad especial del explorador
    @Override
    public String usarHabilidad() {
        return "El explorador gana puntos al completar retos.";
    } // Fin del método usarHabilidad

} // Fin de la clase Explorador















