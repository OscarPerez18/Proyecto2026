/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author Felixx
 */
//Cree una aparte para controlar la ventana de rssultados ya que 
//no se puede solamente imprimir resultados al final 
//y encargar todo a controladorMenu dejaria esa clase
//con mas de cien lineas de codigo
public class ControladorResultados {

    private Controlador controlador;

    public ControladorResultados(Controlador controlador) {
        this.controlador = controlador;
    }

    //Obtiene del controlador principal la cantidad
    ///total de preguntas respondidas
    public int obtenerTotalRespondidas() {
        return controlador.getTotalRespondidas();
    }

    ///Obtiene el porcentaje general de los tres cap
    public double obtenerPorcentajeGeneral() {
        return controlador.getPorcentaje();
    }

    //Obtiene los aciertos por capitulo
    public int obtenerAciertosCapitulo(int capitulo) {
        return controlador.getResultadosPorCapitulo()[capitulo][0];
    }

    ///Obtiene los fallos por capitulo
    public int obtenerFallosCapitulo(int capitulo) {
        return controlador.getResultadosPorCapitulo()[capitulo][1];
    }

    //calculamos el porcentaje de respuestas correctas de un cap en especifico
    public double obtenerPorcentajeCapitulo(int capitulo) {
        int aciertos = obtenerAciertosCapitulo(capitulo);
        int fallos = obtenerFallosCapitulo(capitulo);

        int total = aciertos + fallos;

        if (total == 0) {
            return 0;
        }

        return (double) aciertos / total * 100;
    }

    ///Obtienen aciertos y fallos acumulados de los tres capitulos
    public int obtenerAciertosGenerales() {
        return controlador.getAciertos();
    }

    public int obtenerFallosGenerales() {
        return controlador.getErrores();
    }

    public String resultadosPartida() {

        String texto = "RESULTADOS GENERALES\n\n"
                + "Aciertos: " + obtenerAciertosGenerales() + "\n"
                + "Fallos: " + obtenerFallosGenerales() + "\n"
                + "Total respondidas: " + obtenerTotalRespondidas() + "\n"
                + "Porcentaje: " + obtenerPorcentajeGeneral() + "%\n\n";

        for (int i = 0; i < 3; i++) {
            texto += "CAPÍTULO " + (i + 1) + "\n"
                    + "Aciertos: " + obtenerAciertosCapitulo(i) + "\n"
                    + "Fallos: " + obtenerFallosCapitulo(i) + "\n"
                    + "Porcentaje: " + obtenerPorcentajeCapitulo(i) + "%\n\n";
        }

        return texto;
    }
}//fin metodo controlador resultados
