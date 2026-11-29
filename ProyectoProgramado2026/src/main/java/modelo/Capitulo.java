/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;

/**
 *
 * @author blood
 */
public class Capitulo {

    //Atributos 
    private int numero;
    private String titulo;
    private String dificultad;//se sustituye por narracion
    private Personaje enemigo; //enemigo asignado al capitulo

    
    //Creamos e inicializamos el Array que contendra las preguntas 
   //Para cada capitulo
     private ArrayList<Pregunta> preguntas = new ArrayList<>();
    //Contructor vacio 
    public Capitulo() {
        
    }

    //constructor para incializar los datos del capitulo
    public Capitulo(int numero, String titulo, String dificultad, Personaje enemigo) {
        this.numero = numero;
        this.titulo = titulo;
        this.dificultad = dificultad;
        this.enemigo = enemigo;

    }

    //getters y setters
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDificultad() {
        return dificultad;
    }

    public void setDificultad(String dificultad) {
        this.dificultad = dificultad;
    }

    //metodo mostrar narracion se 
    //remplaza por agregar pregunta
    //Para poder agregar una pregunta a la lista
    public void agregarPregunta(Pregunta pregunta) {
        preguntas.add(pregunta);
    }

    //inciar reto se cambia por obtener pregunta
    //Se obtiene la pregunta segun su posicion 
    public Pregunta obtenerPregunta(int indice) {
        return preguntas.get(indice);
    }

    // Obtener cantidad de preguntas
    //Se devuelven las 5 preguntas alamacenadas en el Array
    //para cada capitulo
    public int getCantidadPreguntas() {
        return preguntas.size();
    }

}//Fin class capitulo
