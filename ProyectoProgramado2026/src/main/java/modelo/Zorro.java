/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package modelo;

/**
 * Representa al zorro del capítulo de palabras agudas.
 */
public class Zorro extends Personajes {

    private String rasgoUnico;

    // Constructor por defecto
    public Zorro() {
        this("Zorro", 3, "Normal");
    } // Fin del constructor

    // Constructor con parámetros
    public Zorro(String nombre, int vidas, String dificultad) {
        super(nombre, vidas, dificultad);
        this.rasgoUnico = "Muestra estrategias";
    } // Fin del constructor

    // Método para obtener el rasgo único
    public String getRasgoUnico() {
        return rasgoUnico;
    } // Fin del método

    // Método para modificar el rasgo único
    public void setRasgoUnico(String rasgoUnico) {
        this.rasgoUnico = rasgoUnico;
    } // Fin del método

    // Habilidad especial del zorro
    @Override
    public String usarHabilidad() {
        return "El zorro muestra una estrategia para encontrar la respuesta.";
    } // Fin del método

} // Fin de la clase Zorro
