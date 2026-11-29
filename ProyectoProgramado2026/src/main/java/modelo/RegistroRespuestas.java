/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Felixx
 */
public class RegistroRespuestas {
    //Atributos
    private String respuestaUsuario;
    private boolean correcta; // Para indicar si acerto o fallo
    private int numeroCapitulo; //capitulo al que pertenece la pregunta
    private int numeroPregunta; //Numerod de la pregunta respondida

    //Constructor vacio
    public RegistroRespuestas() {
    }
    
    //Contructor que recibe los datos 
    public RegistroRespuestas(String respuestaUsuario, boolean correcta, int numeroCapitulo, int numeroPregunta) {
        this.respuestaUsuario = respuestaUsuario;
        this.correcta = correcta;
        this.numeroCapitulo = numeroCapitulo;
        this.numeroPregunta = numeroPregunta;
    }

    public String getRespuestaUsuario() {
        return respuestaUsuario;
    }

    public boolean isCorrecta() {
        return correcta;
    }

    public int getNumeroCapitulo() {
        return numeroCapitulo;
    }

    public int getNumeroPregunta() {
        return numeroPregunta;
    }

    public void setRespuestaUsuario(String respuestaUsuario) {
        this.respuestaUsuario = respuestaUsuario;
    }

    public void setCorrecta(boolean correcta) {
        this.correcta = correcta;
    }

    public void setNumeroCapitulo(int numeroCapitulo) {
        this.numeroCapitulo = numeroCapitulo;
    }

    public void setNumeroPregunta(int numeroPregunta) {
        this.numeroPregunta = numeroPregunta;
    }
    
    
    
}
