# No me hagas pensar en programación

Libro interactivo educativo sobre los fundamentos de la programación en Java, desarrollado con **Java**, **Maven**, **Swing** y arquitectura **MVC**.

Proyecto programado — Etapa 2
Curso **TM-2100 Fundamentos de Programación**, II Semestre 2026
Universidad de Costa Rica, Sede Regional del Pacífico — Bach. y Lic. en Informática y Tecnología Multimedia

---

## Descripción

El libro presenta dos capítulos de teoría con ejemplos de código y una sección de ejercicios con 15 preguntas de selección única. Después de cada respuesta indica si fue correcta o incorrecta y da una explicación. Al terminar, muestra los resultados del intento (aciertos, errores, porcentaje y tiempo) y permite hacer hasta 3 intentos.

## Público meta

Estudiantes de colegio que se inician en la programación.

## Integrantes

- Katerinne Campos Campos
- Mariela Sánchez Soto
- Yuliana Villarroel Mora

## Requisitos

- **JDK 25** (versión indicada en `maven.compiler.release` de `LibroInteractivo/pom.xml`)
- **Apache Maven** (incluido en NetBeans)
- **Apache NetBeans** (recomendado)
- Conexión a internet la primera vez, para que Maven descargue la dependencia `AbsoluteLayout` de NetBeans

## Instalación y ejecución

### Con NetBeans
1. Clonar o descargar el repositorio.
2. En NetBeans: **File → Open Project** y seleccionar la carpeta `LibroInteractivo` (dentro del repositorio).
3. Clic derecho sobre el proyecto → **Clean and Build**.
4. Clic en **Run** (▶). La clase principal es `main.Principal`.

### Desde la terminal
```bash
cd LibroInteractivo
mvn clean compile exec:java
```
La clase principal está configurada en la propiedad `exec.mainClass` de `LibroInteractivo/pom.xml`.

## Funciones disponibles

| Pantalla | Qué hace |
|---|---|
| **Menú principal** | Muestra el nombre y el propósito del libro, y da acceso a Capítulos, Resumen, Ejercicios, Créditos y Salir. |
| **Capítulos** | 20 páginas navegables con flechas: teoría de los capítulos 1 y 2 y páginas de ejemplo con código Java. |
| **Ejercicios** | 15 preguntas de selección única con retroalimentación y explicación, cronómetro, resultados al terminar y hasta 3 intentos. |
| **Resumen** | Resultados de cada intento terminado: aciertos, errores, porcentaje, tiempo y mejor intento. |
| **Créditos** | Integrantes del equipo y fuentes del arte y los botones. |

### Contenido
- **Capítulo 1:** La programación y sus lenguajes, algoritmos, clases y objetos, pseudocódigo, POO y tipos de datos.
- **Capítulo 2:** Arreglos unidimensionales, arreglos de objetos, arreglos bidimensionales, ArrayList y sus métodos, herencia, clases abstractas y polimorfismo.

## Estructura general

```
Proyecto1/                                  Raíz del repositorio
├── README.md
├── .gitignore                              Excluye la carpeta target/ (archivos compilados)
├── docs/                                   Documentación de la entrega
└── LibroInteractivo/                       Proyecto Maven
    ├── pom.xml
    └── src/main/
        ├── java/
        │   ├── main/
        │   │   └── Principal.java              Clase principal (inicia el menú)
        │   ├── modelo/
        │   │   ├── Pagina.java                 Clase abstracta: título, número y contenido
        │   │   ├── CapituloTeoria.java         Página de teoría (hereda de Pagina)
        │   │   ├── CapituloEjemplo.java        Página de ejemplo con código (hereda de Pagina)
        │   │   ├── Preguntas.java              Pregunta, opciones y explicación
        │   │   ├── Evaluable.java              Interfaz para evaluar respuestas y calcular resultados
        │   │   └── Capitulo.java               Páginas, preguntas, respuestas, intentos y tiempos
        │   ├── vista/
        │   │   ├── VistaMenu.java
        │   │   ├── VistaCap.java
        │   │   ├── VistaEjercicios.java
        │   │   ├── VistaResumen.java
        │   │   └── VistaCreditos.java
        │   └── controlador/
        │       ├── ControladorMenu.java
        │       ├── ControladorCapitulos.java
        │       ├── ControladorEjercicios.java
        │       ├── ControladorResumen.java
        │       └── ControladorCreditos.java
        └── resources/                  Imágenes (fondos, botones, logo y paneles)
```

### Conceptos aplicados
- **MVC:** el modelo guarda los datos y las reglas, la vista muestra los componentes Swing y el controlador atiende los eventos.
- **Arreglo unidimensional:** `respuestasCorrectas`, `respuestasActuales` y `tiempos` en `Capitulo`.
- **Arreglo bidimensional:** `historial[3][15]` (intentos × preguntas) en `Capitulo`.
- **ArrayList:** `ArrayList<Pagina>` con las páginas de los capítulos.
- **Herencia y clase abstracta:** `Pagina` → `CapituloTeoria` y `CapituloEjemplo`.
- **Polimorfismo:** `mostrarContenido()` se llama desde una referencia `Pagina` y cada tipo de página se muestra distinto.
- **Interfaz propia:** `Evaluable`, implementada por `Capitulo` y usada en `ControladorEjercicios`.
- **Excepciones:** responder sin seleccionar una opción, responder dos veces la misma pregunta y superar los 3 intentos.
- **Concurrencia:** cronómetro con `javax.swing.Timer` en Ejercicios.

## Documentación

| Documento | Enlace |
|---|---|
| Documentación técnica | [docs/Documentacion_Tecnica.pdf](docs/Documentacion_Tecnica.pdf) — *PENDIENTE* |
| Manual de usuario | [docs/Manual_de_Usuario.pdf](docs/Manual_de_Usuario.pdf) — *PENDIENTE* |
| Diagrama UML final | [docs/UML_Final.png](docs/UML_Final.png) — *PENDIENTE* |
| Casos de prueba | [docs/Casos_de_Prueba.pdf](docs/Casos_de_Prueba.pdf) — *PENDIENTE* |

## Repositorio

[PENDIENTE: enlace al repositorio de GitHub y rama o versión evaluable]

## Créditos de recursos

- **Arte del fondo:** pikisuperstar
- **Diseño de botones:** ChatGPT y Gemini
