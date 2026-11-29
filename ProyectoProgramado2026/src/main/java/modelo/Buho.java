/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package modelo;

/**
 * Representa al búho del capítulo de palabras graves.
 */
public class Buho extends Personajes {

    private String rasgoUnico;

    // Constructor por defecto
    public Buho() {
        this("Búho", 3, "Normal");
    } // Fin del constructor

    // Constructor con parámetros
    public Buho(String nombre, int vidas, String dificultad) {
        super(nombre, vidas, dificultad);
        this.rasgoUnico = "Ofrece pistas";
    } // Fin del constructor

    // Método para obtener el rasgo único
    public String getRasgoUnico() {
        return rasgoUnico;
    } // Fin del método

    // Método para modificar el rasgo único
    public void setRasgoUnico(String rasgoUnico) {
        this.rasgoUnico = rasgoUnico;
    } // Fin del método

    // Habilidad especial del búho
    @Override
    public String usarHabilidad() {
        return "El búho ofrece una pista para resolver la actividad.";
    } // Fin del método

} // Fin de la clase Buho

