/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package modelo;

/**
 * Representa al oso del capítulo de palabras esdrújulas.
 */
public class Oso extends Personajes {

    private String rasgoUnico;

    // Constructor por defecto
    public Oso() {
        this("Oso", 3, "Normal");
    } // Fin del constructor

    // Constructor con parámetros
    public Oso(String nombre, int vidas, String dificultad) {
        super(nombre, vidas, dificultad);
        this.rasgoUnico = "Permite repetir actividades";
    } // Fin del constructor

    // Método para obtener el rasgo único
    public String getRasgoUnico() {
        return rasgoUnico;
    } // Fin del método

    // Método para modificar el rasgo único
    public void setRasgoUnico(String rasgoUnico) {
        this.rasgoUnico = rasgoUnico;
    } // Fin del método

    // Habilidad especial del oso
    @Override
    public String usarHabilidad() {
        return "El oso permite repetir una actividad.";
    } // Fin del método

} // Fin de la clase Oso
