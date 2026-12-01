/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import modelo.Asignatura;
import modelo.Capitulo;
import modelo.Espanol;
import modelo.Explorador;
import modelo.Personajes;
import modelo.Pregunta;
import vista.GUI_Menuprincipal;
import vista.GUI_ventanaResultados;

/**
 * Clase Controlador. Administra el funcionamiento del libro interactivo.
 */
public class Controlador {

    // Lista de capítulos del libro
    private ArrayList<Capitulo> capitulos;

    // Índice del capítulo actual
    private int indiceCapitulo;

    // Índice de la pregunta actual
    private int indicePregunta;

    // Cantidad de respuestas correctas
    private int aciertos;

    // Cantidad de respuestas incorrectas
    private int errores;

    // Guarda cuáles preguntas ya fueron respondidas
    private boolean[] respuestasRegistradas;

    // Guarda los resultados de cada capítulo
    // Posición 0 = aciertos
    // Posición 1 = errores
    private int[][] resultadosPorCapitulo;

    // Asignatura utilizada para evaluar las respuestas
    private Asignatura asignaturaActual;

    // Personaje que acompaña al jugador
    private Personajes personaje;

    // Vista del menú principal
    private GUI_Menuprincipal menu;

    /**
     * Constructor del controlador. Inicializa los capítulos y las variables.
     */
    public Controlador() {

        // Creamos los capítulos del libro de español
        capitulos = Capitulo.crearCapitulosEspanol();

        // Inicializamos los resultados de los capítulos
        resultadosPorCapitulo
                = new int[capitulos.size()][2];

        // Calculamos el total de preguntas
        respuestasRegistradas
                = new boolean[getTotalPreguntas()];

        // Iniciamos en el primer capítulo
        indiceCapitulo = 0;

        // Iniciamos en la primera pregunta
        indicePregunta = 0;

        // Reiniciamos los contadores
        aciertos = 0;
        errores = 0;

        // Seleccionamos la asignatura Español
        asignaturaActual = new Espanol();

        // Personaje inicial del libro
        personaje = new Explorador();

    } // Fin del constructor Controlador

    /**
     * Obtiene la lista de capítulos. Devuelve una copia de la lista.
     */
    public ArrayList<Capitulo> getCapitulos() {

        return new ArrayList<>(capitulos);

    } // Fin del método getCapitulos

    ///Obtiene el capítulo actual.
    public Capitulo getCapitulo() {

        if (capitulos.isEmpty()) {
            return null;
        } // Fin del if

        return capitulos.get(indiceCapitulo);

    } // Fin del método getCapitulo

    /// Selecciona un capítulo utilizando el objeto.
    public void setCapitulo(Capitulo capitulo) {
        int indice = capitulos.indexOf(capitulo);
        if (indice >= 0) {
            seleccionarCapitulo(indice);
        } // Fin del if

    } // Fin del método setCapitulo

    /// Obtiene el personaje actual.
    
    public Personajes getPersonaje() {
        return personaje;
    } // Fin del método getPersonaje

    ///Cambia el personaje del jugador.
    public void setPersonaje(Personajes personaje) {
        if (personaje != null) {
            this.personaje = personaje;
        } // Fin del if

    } // Fin del método setPersonaje

    ///Obtiene la vista del menú principal.
    public GUI_Menuprincipal getMenu() {
        return menu;
    } // Fin del método getMenu

    /// Guarda la vista del menú principal.
    public void setMenu(GUI_Menuprincipal menu) {
        this.menu = menu;
    } // Fin del método setMenu

    ///Abre el menú principal.
    public void iniciarMenuPrincipal() {
        if (menu == null || !menu.isDisplayable()) {
            // Enviamos el controlador a la vista
            menu = new GUI_Menuprincipal(this);
        } // Fin del if
        // Centramos la ventana
        menu.setLocationRelativeTo(null);

        // Mostramos el menú
        menu.setVisible(true);
    } // Fin del método iniciarMenuPrincipal

    ///Inicia un nuevo intento del juego.
     
    public void iniciarJuego() {
        reiniciarIntento();
    } // Fin del método iniciarJuego

    ///Cierra completamente el programa.
    public void salirSistema() {
        System.exit(0);
    } // Fin del método salirSistema

    ///Regresa al menú principal.
    public void volverMenuPrincipal() {
        iniciarMenuPrincipal();
    } // Fin del método volverMenuPrincipal

    ///Selecciona un capítulo mediante su índice.
    public void seleccionarCapitulo(int indice) {
        // Comprobamos que el capítulo exista
        if (indice < 0 || indice >= capitulos.size()) {
            throw new IndexOutOfBoundsException(
                    "El capítulo seleccionado no existe.");
        } // Fin del if

        // Guardamos el capítulo seleccionado
        indiceCapitulo = indice;

        // Comenzamos desde la primera pregunta
        indicePregunta = 0;

        // Reiniciamos la asignatura
        asignaturaActual = new Espanol();

    } // Fin del método seleccionarCapitulo

    ///Avanza al siguiente capítulo. Retorna true si pudo avanzar.
    public boolean siguienteCapitulo() {

        if (indiceCapitulo + 1 >= capitulos.size()) {
            return false;
        } // Fin del if

        seleccionarCapitulo(indiceCapitulo + 1);

        return true;
    } // Fin del método siguienteCapitulo

    ///Regresa al capítulo anterior.
    public boolean anteriorCapitulo() {
        if (indiceCapitulo == 0) {
            return false;
        } // Fin del if

        seleccionarCapitulo(indiceCapitulo - 1);

        return true;

    } // Fin del método anteriorCapitulo

    ///Obtiene la pregunta actual. Si no hay pregunta, devuelve null.
 
    public Pregunta obtenerPreguntaActual() {

        Capitulo actual = getCapitulo();

        // Comprobamos que exista un capítulo
        if (actual == null) {
            return null;
        } // Fin del if

        // Obtenemos la lista de preguntas
        ArrayList<Pregunta> preguntas
                = actual.getPreguntas();

        // Comprobamos que el índice sea válido
        if (indicePregunta < 0 || indicePregunta >= preguntas.size()) {
            return null;
        } // Fin del if

        return actual.obtenerPregunta(indicePregunta);

    } // Fin del método obtenerPreguntaActual

    ///Evalúa la respuesta del estudiante. Registra aciertos, errores y puntos.
     
    public String responderPregunta(String respuesta) {

        // Comprobamos que exista una respuesta
        if (respuesta == null || respuesta.trim().isEmpty()) {

            return "Seleccioná una respuesta antes de continuar.";

        } // Fin del if

        // Obtenemos la pregunta actual
        Pregunta pregunta = obtenerPreguntaActual();

        if (pregunta == null) {

            return "Este capítulo ya no tiene preguntas pendientes.";

        } // Fin del if

        // Obtenemos la posición global de la pregunta
        int indiceGlobal = obtenerIndiceGlobal();

        // Comprobamos que el índice sea válido
        if (indiceGlobal < 0 || indiceGlobal >= respuestasRegistradas.length) {
            return "No se pudo registrar la respuesta.";
        } // Fin del if

        // Evitamos responder dos veces la misma pregunta
        if (respuestasRegistradas[indiceGlobal]) {

            return "Esta pregunta ya fue respondida.";

        } // Fin del if

        // Guardamos la pregunta en la asignatura
        asignaturaActual.setPregunta(pregunta);

        // Evaluamos la respuesta
        boolean correcta = asignaturaActual.evaluarRespuesta(respuesta);

        // Registramos que la pregunta fue respondida
        respuestasRegistradas[indiceGlobal] = true;

        // Si la respuesta es correcta
        if (correcta) {
            // Aumentamos los aciertos
            aciertos++;
            // Guardamos el acierto del capítulo
            resultadosPorCapitulo[indiceCapitulo][0]++;
            // Sumamos puntos al personaje
            if (personaje instanceof Explorador) {
                ((Explorador) personaje).ganarPuntos(pregunta.getPuntuacion());
            } // Fin del if

            return "¡Correcto! " + pregunta.getExplicacion();

        } else {

            // Aumentamos los errores
            errores++;

            // Guardamos el error del capítulo
            resultadosPorCapitulo[indiceCapitulo][1]++;

            return "No es correcto. La respuesta era: "
                    + pregunta.getRespuestaCorrecta()
                    + ". "
                    + pregunta.getExplicacion();

        } // Fin del if-else

    } // Fin del método responderPregunta

    /// Calcula el índice global de una pregunta.
    
    private int obtenerIndiceGlobal() {
        int indice = 0;
        // Sumamos las preguntas de capítulos anteriores
        for (int i = 0; i < indiceCapitulo; i++) {
            indice += capitulos.get(i).getPreguntas().size();
        } // Fin del for
        // Agregamos la pregunta actual
        return indice + indicePregunta;
    } // Fin del método obtenerIndiceGlobal

    //Avanza a la siguiente pregunta. Solo permite avanzar si ya fuerespondida.
    public boolean siguientePregunta() {
        // Comprobamos que exista una pregunta
        if (obtenerPreguntaActual() == null) {
            return false;
        } // Fin del if

        // Obtenemos el índice global
        int indiceGlobal = obtenerIndiceGlobal();

        // Comprobamos que el índice sea válido
        if (indiceGlobal < 0 || indiceGlobal >= respuestasRegistradas.length) {
            return false;
        } // Fin del if

        // Comprobamos que ya fue respondida
        if (!respuestasRegistradas[indiceGlobal]) {
            return false;
        } // Fin del if

        // Comprobamos si hay otra pregunta
        if (indicePregunta + 1
                < getCapitulo().getPreguntas().size()) {

            indicePregunta++;

            return true;

        } // Fin del if

        return false;

    } // Fin del método siguientePregunta

    ///Comprueba si la pregunta actual ya fue respondida.
    public boolean preguntaRespondida() {
        if (obtenerPreguntaActual() == null) {
            return false;
        } // Fin del if

        int indiceGlobal = obtenerIndiceGlobal();

        if (indiceGlobal < 0 || indiceGlobal >= respuestasRegistradas.length) {

            return false;

        } // Fin del if

        return respuestasRegistradas[indiceGlobal];

    } // Fin del método preguntaRespondida

    ///Comprueba si todavía existen preguntas.
    
    public boolean hayMasPreguntas() {

        return obtenerPreguntaActual() != null;

    } // Fin del método hayMasPreguntas

    /// Comprueba si todas las preguntas del capítulo actual fueron respondidas.
    public boolean terminoCapitulo() {
        int inicio = 0;

        // Calculamos dónde comienzan las preguntas
        // del capítulo actual
        for (int i = 0; i < indiceCapitulo; i++) {
            inicio += capitulos.get(i).getPreguntas().size();
        } // Fin del for

        // Revisamos todas las preguntas del capítulo
        int cantidadPreguntas = getCapitulo().getPreguntas().size();

        for (int i = 0; i < cantidadPreguntas; i++) {
            int indice = inicio + i;
            //condicional if 
            if (indice >= respuestasRegistradas.length || !respuestasRegistradas[indice]) {
                return false;

            } // Fin del if

        } // Fin del for

        return true;

    } // Fin del método terminoCapitulo

    ///Obtiene la cantidad de aciertos.
     
    public int getAciertos() {
        return aciertos;

    } // Fin del método getAciertos

    ///Obtiene la cantidad de errores.
     
    public int getErrores() {
        return errores;
    } // Fin del método getErrores

    /// Obtiene el total de preguntas respondidas.
    public int getTotalRespondidas() {
        return aciertos + errores;
    } // Fin del método getTotalRespondidas

    ///Obtiene el total de preguntas de todos los capítulos.
    public int getTotalPreguntas() {
        int total = 0;
        // Sumamos las preguntas de cada capítulo
        for (Capitulo capitulo : capitulos) {
            total += capitulo.getPreguntas().size();
        } // Fin del for

        return total;
    } // Fin del método getTotalPreguntas

    //Calcula el porcentaje de respuestas correctas.
    public double getPorcentaje() {
        // Evitamos dividir entre cero
        if (getTotalRespondidas() == 0) {
            return 0.0;
        } // Fin del if
        return aciertos * 100.0 / getTotalRespondidas();

    } // Fin del método getPorcentaje

    //Obtiene una copia de los resultados de cada capítulo.
    public int[][] getResultadosPorCapitulo() {
        //arreglo para los resultados 
        int[][] copia = new int[resultadosPorCapitulo.length][2];

        // Copiamos los resultados
        for (int i = 0; i < copia.length; i++) {

            System.arraycopy(resultadosPorCapitulo[i], 0, copia[i], 0, 2);
        } // Fin del for

        return copia;

    } // Fin del método getResultadosPorCapitulo

    /// Obtiene el índice del capítulo actual.
    
    public int getIndiceCapitulo() {
        return indiceCapitulo;
    } // Fin del método getIndiceCapitulo

    //obtener el índice de la pregunta actual.
    public int getIndicePregunta() {
        return indicePregunta;
    } // Fin del método getIndicePregunta

    //Reinicia el intento del estudiante. Limpia los resultados y vuelve al inicio
    public void reiniciarIntento() {
        // Regresamos al primer capítulo
        indiceCapitulo = 0;
        // Regresamos a la primera pregunta
        indicePregunta = 0;
        // Reiniciamos los aciertos y errores
        aciertos = 0;
        errores = 0;
        // Reiniciamos las respuestas registradas
        respuestasRegistradas = new boolean[getTotalPreguntas()];

        // Reiniciamos los resultados por capítulo
        resultadosPorCapitulo = new int[capitulos.size()][2];

        // Reiniciamos la asignatura
        asignaturaActual = new Espanol();

        // Reiniciamos los puntos del personaje
        if (personaje instanceof Explorador) {

            ((Explorador) personaje).setPuntos(0);

        } // Fin del if

    } // Fin del método reiniciarIntento
    
    

    public void mostrarResultados() {
        ControladorResultados resultados = new ControladorResultados(this);

        GUI_ventanaResultados ventana = new GUI_ventanaResultados();
        
        System.out.println("Controlador creado: " + resultados);

        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
} // Fin de la clase Controlador
