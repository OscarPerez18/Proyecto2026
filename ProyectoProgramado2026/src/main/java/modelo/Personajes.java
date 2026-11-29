/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author PC
 */
public abstract class Personajes {

    private String nombre;
    private int vidas;
    private String dificultad;

    public Personajes() {
        this("Personaje", 3, "Normal");
    }

    public Personajes(String nombre, int vidas, String dificultad) {
        this.nombre = nombre;
        setVidas(vidas);
        this.dificultad = dificultad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVidas() {
        return vidas;
    }

    public void setVidas(int vidas) {
        this.vidas = Math.max(0, vidas);
    }

    public String getDificultad() {
        return dificultad;
    }

    public void setDificultad(String dificultad) {
        this.dificultad = dificultad;
    }

    public void perderVida() {
        if (vidas > 0) {
            vidas--;
        }
    }

    public boolean estaDerrotado() {
        return vidas <= 0;
    }

    public boolean estaVivo() {
        return !estaDerrotado();
    }

    public abstract String usarHabilidad();
}//fin de la clase personajes 

    
