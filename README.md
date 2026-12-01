# El arte de Aprender: la magia de las palabras

Aplicación educativa interactiva desarrollada en Java con Swing y Maven. Está dirigida a niños de 6 a 10 años y permite practicar la clasificación de palabras según su acentuación: agudas, graves y esdrújulas.

## Público meta

Niños de 6 a 10 años que están aprendiendo a reconocer la sílaba tónica y la clasificación de palabras.

## Equipo de trabajo

- Óscar Leonardo Pérez Muñoz
- Estefany Alvarado Carranza
- Juan Felix Morales

## Tecnologías

- **Java 24:** versión de compilación configurada en `pom.xml` (`maven.compiler.release=24`).
- **Java Swing:** construcción de las ventanas y controles gráficos.
- **Apache Maven:** gestión de compilación y dependencia.
- **Apache NetBeans:** entorno de desarrollo sugerido, con formularios `.form`.

Dependencia declarada: `org.netbeans.external:AbsoluteLayout:RELEASE260`.

## Funcionalidades incluidas

- Menú principal con accesos a Jugar, Instrucciones, Personajes y Salir.
- Pantallas para consultar información de los personajes.
- Contenido educativo sobre palabras agudas, graves y esdrújulas.
- Modelo de tres capítulos con cinco preguntas cada uno (15 preguntas en total).
- Evaluación de respuestas y retroalimentación con explicación.
- Conteo de aciertos y errores, puntuación y cálculo porcentual en las clases del modelo/controlador.
- Pantallas de resultados.

> **Nota sobre la implementación:** el ZIP revisado contiene un flujo de preguntas en `GUI_Juego` con arreglos y contadores propios, y también un modelo de capítulos/preguntas administrado por `Controlador`. La integración entre ambos flujos y la conexión del resumen calculado con la ventana de resultados no está completa en el código entregado. La descripción anterior distingue las capacidades que aparecen en las clases del proyecto de su integración en la interfaz.

## Estructura del proyecto

```text
ProyectoProgramado2026/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/
    │   │   ├── controlador/
    │   │   │   ├── Controlador.java
    │   │   │   └── ControladorResultados.java
    │   │   ├── main/
    │   │   │   └── Principal.java
    │   │   ├── modelo/
    │   │   │   ├── Asignatura.java
    │   │   │   ├── Capitulo.java
    │   │   │   ├── Evaluable.java
    │   │   │   ├── Espanol.java
    │   │   │   ├── Pregunta.java
    │   │   │   ├── Personajes.java
    │   │   │   ├── Explorador.java
    │   │   │   ├── Zorro.java
    │   │   │   ├── Buho.java
    │   │   │   ├── Oso.java
    │   │   │   ├── RegistroRespuestas.java
    │   │   │   └── Resultados.java
    │   │   ├── vista/
    │   │   │   ├── GUI_Menuprincipal.java
    │   │   │   ├── GUI_Instrucciones.java
    │   │   │   ├── GUI_Personajes.java
    │   │   │   ├── GUI_TipoPalabra.java
    │   │   │   ├── GUI_Juego.java
    │   │   │   ├── GUI_ventanaResultados.java
    │   │   │   └── GUI_SubVentana.java
    │   │   └── resources/
    │   └── resources/
    │       └── images/
    └── test/
        └── java/
```

## Requisitos

- JDK 24 o una instalación compatible con la opción `maven.compiler.release=24`.
- Apache Maven.
- NetBeans u otro IDE compatible con Maven.
- Entorno de escritorio compatible con Java Swing.

## Instalación y ejecución

1. Clonar el repositorio o descargar el proyecto.
2. Abrir una terminal en la carpeta que contiene `pom.xml`.
3. Compilar el proyecto:

   ```bash
   mvn clean package
   ```

4. Ejecutar desde NetBeans la clase `main.Principal`.

El `pom.xml` configura `main.Principal` como clase principal para el plugin exec. Si el entorno tiene disponible el plugin Maven Exec, también puede iniciarse con:

```bash
mvn exec:java
```

## Organización del código

- **`modelo`**: clases que representan capítulos, preguntas, asignaturas, personajes y datos de resultados.
- **`vista`**: ventanas Swing y formularios gráficos.
- **`controlador`**: coordinación de navegación, evaluación y resultados.
- **`main`**: punto de entrada de la aplicación.

El proyecto utiliza `ArrayList<Pregunta>` y `ArrayList<Capitulo>`, un arreglo `boolean[]` para marcar preguntas respondidas y una matriz `int[][]` para almacenar aciertos y errores por capítulo en `Controlador`.

## Documentación

- Manual de usuario: agregar aquí el archivo PDF final del equipo.
- Documentación técnica: `Documentacion_Tecnica.pdf`.
- Diagrama UML: agregar aquí el archivo final cuando esté disponible.
- Casos de prueba: agregar aquí la matriz de pruebas documentadas.

## Estado y consideraciones

La documentación se elaboró contrastando el manual de usuario con el código contenido en el ZIP recibido. En esa versión, `GUI_Juego` mantiene datos y contadores propios, separados del flujo de preguntas administrado por `Controlador`. Además, el cálculo de `ControladorResultados` no se conecta directamente con los datos que presenta `GUI_ventanaResultados`. Se recomienda revisar estas integraciones y completar pruebas funcionales antes de declarar el flujo completamente integrado.

## Licencia

Proyecto académico desarrollado para el curso TM2100 – Fundamentos de Programación, Universidad de Costa Rica. No se especifica una licencia de distribución en el código entregado.
