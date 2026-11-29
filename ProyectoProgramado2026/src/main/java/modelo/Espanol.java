/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author PC
 */
public class Espanol extends Asignatura  {
    public Espanol() {
        super("Español");
    }

    @Override
    public boolean evaluarRespuesta(String respuesta) {
        return getPregunta() != null
                && getPregunta().evaluarRespuesta(respuesta);
    }//fin de evaluarRespuesta
}//fin de la clase espanol 


