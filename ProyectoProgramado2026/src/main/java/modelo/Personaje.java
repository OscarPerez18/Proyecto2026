/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author blood
 */
public class Personaje {
    
    private String nombre;
    private int vidas; // cantidad de vidas disponibles
  
    public Personaje() {
    }

    public Personaje(String nombre, int vidas) {
        this.nombre = nombre;
        this.vidas = vidas;
    }

   

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVidas() {
        return vidas;
    }

    public void setVidas(int vidas) {
        this.vidas = vidas;
    }

  

    public void perderVida() {
         vidas --;
    }
    
    //Comprueba si las vidas son iguales a cero
    public boolean estaDerrotado() {
        return vidas == 0;
    }
    
}
