/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;

/**
 * Clase Capitulo.
 * Representa cada capítulo del libro interactivo.
 */
public class Capitulo {

    // Lista de preguntas del capítulo
    private ArrayList<Pregunta> preguntas;
     //Atributos 
    private int numero;
    private String titulo;
    private String objetivo;
    private String narracion;
    //este es el ersonaje del capitulo
    private Personajes personaje;


    //Constructor sin parámetros.
    public Capitulo() {
        this(0, "", "", "");
    } // Fin del constructor Capitulo

    ///Constructor con parámetros.
    public Capitulo(int numero, String titulo,
                    String objetivo, String narracion) {
        this.numero = numero;
        this.titulo = titulo;
        this.objetivo = objetivo;
        this.narracion = narracion;
        
        // Inicializamos la lista de preguntas
        this.preguntas = new ArrayList<>();
    } // Fin del constructor Capitulo


    ///Obtiene la lista de preguntas.
    public ArrayList<Pregunta> getPregunta() {
        return getPreguntas();
    } // Fin del método getPregunta


    ///Obtiene la lista de preguntas del capítulo.
    public ArrayList<Pregunta> getPreguntas() {
        return new ArrayList<>(preguntas);
    } // Fin del método getPreguntas


    ///Modifica la lista de preguntas.
    public void setPregunta(ArrayList<Pregunta> preguntas) {
        if (preguntas == null) {
            this.preguntas = new ArrayList<>();
        } else {
            this.preguntas = new ArrayList<>(preguntas);
        } // Fin del if-else
    } // Fin del método setPregunta


    ///Modifica la lista de preguntas.
    public void setPreguntas(ArrayList<Pregunta> preguntas) {
        setPregunta(preguntas);
    } // Fin del método setPreguntas

     //Obtiene el número del capítulo.
    public int getNumero() {
        return numero;
    } // Fin del método getNumero

    //Modifica el número del capítulo.
    public void setNumero(int numero) {
        this.numero = numero;
    } // Fin del método setNumero

    
    //Obtiene el título del capítulo.
    public String getTitulo() {
        return titulo;
    } // Fin del método getTitulo

  
     //Modifica el título del capítulo.
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    } // Fin del método setTitulo

    /// Obtiene el objetivo del capítulo.
    public String getObjetivo() {
        return objetivo;
    } // Fin del método getObjetivo


    /// Modifica el objetivo del capítulo.
    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    } // Fin del método setObjetivo


    ///Obtiene la narración del capítulo.
    public String getNarracion() {
        return narracion;
    } // Fin del método getNarracion


    ///Modifica la narración del capítulo.
    public void setNarracion(String narracion) {
        this.narracion = narracion;
    } // Fin del método setNarracion
    
    // Obtiene el personaje del capítulo
    public Personajes getPersonaje() {
        return personaje;
    } // Fin del método getPersonaje

    // Modifica el personaje del capítulo
    public void setPersonaje(Personajes personaje) {
        this.personaje = personaje;
    } // Fin del método setPersonaje


    //Agrega una pregunta al capítulo.
    public void agregarPregunta(Pregunta pregunta) {
        if (pregunta == null) {
            throw new IllegalArgumentException( "La pregunta no puede ser nula.");
        } // Fin del if
        preguntas.add(pregunta);
    } // Fin del método agregarPregunta


    ///Obtiene una pregunta mediante su índice.
    
    public Pregunta obtenerPregunta(int indice) {

        if (indice < 0 || indice >= preguntas.size()) {

            throw new IndexOutOfBoundsException("No existe esa pregunta.");

        } // Fin del if

        return preguntas.get(indice);
    } // Fin del método obtenerPregunta

    ///Muestra la narración del capítulo.
     
    public void mostrarNarracion() {

        System.out.println(narracion);

    } // Fin del método mostrarNarracion


    ///Prepara el capítulo para iniciar sus actividades.
    
    public void iniciarReto() {
        // El capítulo queda listo para iniciar sus actividades.

    } // Fin del método iniciarReto


    //Crea los tres capítulos de Español.
    //Cada capítulo contiene cinco preguntas.
    
    public static ArrayList<Capitulo> crearCapitulosEspanol() {

        ArrayList<Capitulo> lista = new ArrayList<>();


        // CAPÍTULO 1: PALABRAS AGUDAS

        Capitulo agudas = new Capitulo(
                1,
                "Palabras agudas",
                "Identificar palabras con fuerza de voz en la última sílaba.",
                "Las palabras agudas tienen la sílaba tónica "
                + "en la última sílaba. Llevan tilde cuando "
                + "terminan en vocal, n o s."  );
        
        // Asignamos el zorro al capítulo
        agudas.setPersonaje(new Zorro());

        agudas.agregarPregunta(new Pregunta(
                "¿Cómo se clasifica la palabra canción?",
                "aguda", 1,
                "Canción es aguda porque la fuerza de voz "
                + "está en la última sílaba."));

        agudas.agregarPregunta(new Pregunta(
                "¿Cómo se clasifica la palabra café?",
                "aguda", 1,
                "Café es aguda: la sílaba tónica es fé."));

        agudas.agregarPregunta(new Pregunta(
                "¿Cómo se clasifica la palabra reloj?",
                "aguda", 1,
                "Reloj es aguda porque la sílaba tónica es loj."));

        agudas.agregarPregunta(new Pregunta(
                "¿Cómo se clasifica la palabra papel?",
                "aguda", 1,
                "Papel es aguda porque la fuerza de voz "
                + "recae en pel."));

        agudas.agregarPregunta(new Pregunta(
                "¿Cómo se clasifica la palabra compás?",
                "aguda", 1,
                "Compás es aguda y lleva tilde porque termina en s."));


        // CAPÍTULO 2: PALABRAS GRAVES

        Capitulo graves = new Capitulo(
                2,
                "Palabras graves",
                "Reconocer palabras con fuerza de voz "
                + "en la penúltima sílaba.",
                "Las palabras graves tienen la sílaba tónica "
                + "en la penúltima sílaba. Llevan tilde cuando "
                + "no terminan en vocal, n o s." );
        
        //Asignamos al buho al capitulo
        graves.setPersonaje(new Buho());

        graves.agregarPregunta(new Pregunta(
                "¿Cómo se clasifica la palabra mesa?",
                "grave", 1,
                "Mesa es grave porque la fuerza de voz está en me."));

        graves.agregarPregunta(new Pregunta(
                "¿Cómo se clasifica la palabra árbol?",
                "grave", 1,
                "Árbol es grave: la sílaba tónica es ár."));

        graves.agregarPregunta(new Pregunta(
                "¿Cómo se clasifica la palabra lápiz?",
                "grave", 1,
                "Lápiz es grave y lleva tilde porque termina en z."));

        graves.agregarPregunta(new Pregunta(
                "¿Cómo se clasifica la palabra casa?",
                "grave", 1,
                "Casa es grave porque la fuerza de voz está en ca."));

        graves.agregarPregunta(new Pregunta(
                "¿Cómo se clasifica la palabra azúcar?",
                "grave", 1,
                "Azúcar es grave y lleva tilde porque termina en r."));


        // CAPÍTULO 3: PALABRAS ESDRÚJULAS

        Capitulo esdrujulas = new Capitulo(
                3,
                "Palabras Esdrújulas",
                "Identificar palabras con fuerza de voz "
                + "en la antepenúltima sílaba.",
                "Las palabras esdrújulas tienen la sílaba tónica "
                + "en la antepenúltima sílaba y siempre llevan tilde.");
        
        //asigmamos al oso al capitulo 
        esdrujulas.setPersonaje(new Oso());

        esdrujulas.agregarPregunta(new Pregunta(
                "¿Cómo se clasifica la palabra música?",
                "esdrujula", 1,
                "Música es esdrújula porque la fuerza de voz está en mú."));

        esdrujulas.agregarPregunta(new Pregunta(
                "¿Cómo se clasifica la palabra pájaro?",
                "esdrujula", 1,
                "Pájaro es esdrújula y siempre lleva tilde."));

        esdrujulas.agregarPregunta(new Pregunta(
                "¿Cómo se clasifica la palabra teléfono?",
                "esdrujula", 1,
                "Teléfono es esdrújula: la sílaba tónica es lé."));

        esdrujulas.agregarPregunta(new Pregunta(
                "¿Cómo se clasifica la palabra brújula?",
                "esdrujula", 1,
                "Brújula es esdrújula porque la fuerza de voz está en brú."));

        esdrujulas.agregarPregunta(new Pregunta(
                "¿Cómo se clasifica la palabra matemáticas?",
                "esdrujula", 1,
                "Matemáticas es esdrújula y lleva tilde."));


        // Agregamos los capítulos a la lista
        lista.add(agudas);
        lista.add(graves);
        lista.add(esdrujulas);

        return lista;

    } // Fin del método crearCapitulosEspanol

} // Fin de la clase Capitulo


