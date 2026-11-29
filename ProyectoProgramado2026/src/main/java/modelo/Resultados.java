/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Felixx
 */
//Esta clase me corresponde aca se hacen los calculos
//y almacena el resumen de la partida
public class Resultados {

    //Atributos de la clase 
    private int totalRespuestas; //cantidad de preguntas respondidas
    private int aciertos;//cantidad de respuestas correctas
    private int fallos;// cantidad de respuesats correctas 
    private double porcentaje; //porcentaje de respuestas correctas/ opcional

    public Resultados() {
    }

    public Resultados(int totalRespuestas, int aciertos, int fallos, double porcentaje) {
        this.totalRespuestas = totalRespuestas;
        this.aciertos = aciertos;
        this.fallos = fallos;
        this.porcentaje = porcentaje;
    }

    public int getTotalRespuestas() {
        return totalRespuestas;
    }

    public int getAciertos() {
        return aciertos;
    }

    public int getFallos() {
        return fallos;
    }

    public double getPorcentaje() {
        return porcentaje;
    }

    public void setTotalRespuestas(int totalRespuestas) {
        this.totalRespuestas = totalRespuestas;
    }

    public void setAciertos(int aciertos) {
        this.aciertos = aciertos;
    }

    public void setFallos(int fallos) {
        this.fallos = fallos;
    }

    public void setPorcentaje(double porcentaje) {
        this.porcentaje = porcentaje;
    }

        
    public void calcularPorcetaje (){ 
    porcentaje = (double) aciertos / totalRespuestas * 100;
    //double para obtener decimales
    }// Fin metodo
}   
