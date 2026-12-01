/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;

/**
 *
 * @author kathe
 */
public class Capitulo {
    private ArrayList<Pagina> pagina = new ArrayList<>();
    private int[] respuestasCorrectas = {0,1,2,0,2,2,0,1,0,2,0,0,1,2,0}; //posicion de la respuesta correcta de cada pregunta (0, 1 o 2)
    private int[][] historial = new int[3][15];
    private Preguntas[][] preguntas = new Preguntas[1][15];
    private int intentos = 0;

    public Capitulo() {
        pagina.add(new CapituloTeoria("Capítulo 1: La programación y sus lenguajes", 1,"La programación es el proceso de diseñar, escribir, probar y mantener instrucciones ordenadas para que una computadora u otro dispositivo ejecute tareas específicas y resuelva problemas.\n" +
        "\nUn lenguaje de programación es un conjunto de reglas, símbolos y sintaxis que permite escribir instrucciones para que una computadora ejecute tareas." + "\nSirve como un tipo de puente entre la lógica humana y el código máquina que entiende el hardware. Algunos lenguajes de programación más populares son: Java, Python, JavaScript y C++"));
        pagina.add(new CapituloTeoria("Capítulo 1: Algoritmos", 2,"Un algoritmo es una secuencia finita, ordenada y precisa de pasos lógicos diseñados para resolver un problema específico, para que un algoritmo sea efectivo y robusto.\n" + "Los fundamentos principales de estos son Finitud, Orden, Precisión, Efectividad, Verificabilidad."));
        pagina.add(new CapituloTeoria("Capítulo 1: Clases y Objetos", 3,"Las clases son datos definidos por el programador, son plantillas abstractas que describen atributos y métodos, también estas NO ocupan memoria.\n" + "Mientras tanto los objetos son una instancia creada a partir del molde. Poseen vida propia y datos específicos y estos SÍ ocupan espacio en la memoria."));
        pagina.add(new CapituloTeoria("Capítulo 1: Pseudocódigo", 4,"El pseudocódigo es una forma de escribir algoritmos usando lenguaje natural, sin preocuparse por la sintaxis estricta de un lenguaje de programación. Es el puente perfecto entre la idea y el código final.\n"));
        pagina.add(new CapituloTeoria("Capítulo 1: Programación Orientada a Objetos [POO]", 5,"Es un paradigma de programación que organiza el software en objetos, los cuales combinan atributos y métodos en una misma unidad."));
        pagina.add(new CapituloTeoria("Capítulo 1: Datos importantes de la programación", 6,"Existen 5 tipos de datos dentro de la Programación: " + "\nString: Se utiliza para caracteres más largos"
        + "\nInt: Se utiliza para números enteros sin decimales" + "\nBoolean: Se utiliza para las situaciones de Verdadero o Falso" + "\nDouble: Se utiliza para números con decimales" + "\nChar: Es utilizado para un solo valor letra o símbolo"));
        pagina.add(new CapituloTeoria("Capítulo 2: Arreglos Unidimensionales", 7,"Un arreglo es una estructura que guarda muchos valores del mismo tipo en una sola variable." + "\nLos valores quedan en posiciones consecutivas de memoria y cada uno se identifica con un número llamado índice."));
        pagina.add(new CapituloTeoria("Capítulo 2: Arreglo de Objetos", 8,"Un arreglo de objetos es una estructura de tamaño fijo que agrupa referencias del mismo tipo de clase." + "\nCada posición se identifica por un índice y puede apuntar a un objeto compatible o contener null."));
        pagina.add(new CapituloTeoria("Capítulo 2: ¿Cómo diferenciar a ambos tipos de arreglos?", 9,"Los arreglos de tipo primitivo contienen directamente el valor en sus casillas.\n" +"Mientras que los arreglos de tipo objeto contienen en sus casillas una referencia al objeto."));
        pagina.add(new CapituloTeoria("Capítulo 2: Arreglo Bidimensional", 10,"Es una estructura de datos organizada como una tabla con filas y columnas, donde cada elemento se identifica mediante dos índices."));
        pagina.add(new CapituloTeoria("Capítulo 2: ArrayList", 11,"Se trata de una estructura dinámica, flexible y muy práctica para almacenar y manipular datos."));
        pagina.add(new CapituloTeoria("Capítulo 2: Métodos del ArrayList", 12,"Algunos métodos del ArrayList son:\n" + "\nadd(): Añade un elemento al final de la lista.\n" + "\nget(): Devuelve el elemento en la posición indicada (empieza en 0).\n" + "\nremove(): Permite eliminar por índice o por valor.\n" + "\nsize(): Devuelve el número de elementos almacenados.\n" +"\nset(): Reemplaza el valor de una posición concreta."));
        pagina.add(new CapituloTeoria("Capítulo 2: Clases de Herencia", 13,"Dentro de la programación orientada a objetos (POO), la expresión clases de herencia suele referirse tanto a los roles de las clases que participan como a los tipos de herencia."));
        pagina.add(new CapituloTeoria("Capítulo 2: Clases Padre e Hijas", 14,"Las clases de herencia se dividen en dos partes:\n" + "\nLa clase Padre es la clase general que aporta atributos y métodos comunes. Mientras que la clase hija es la clase específica que hereda de la clase padre y puede añadir o modificar comportamientos."));
        pagina.add(new CapituloTeoria("Capítulo 2: Clases Abstractas", 15,"Las clases abstractas pertenecen también a las clases de Herencia, estas sirven como una plantilla base y no pueden instanciarse directamente; suelen definir métodos que las subclases deben implementar."));
        pagina.add(new CapituloTeoria("Capítulo 2: Polimorfismo", 16,"El polimorfismo dentro de la programación permite que objetos de distintas subclases ejecuten respuestas distintas ante la llamada de un mismo método."));


        preguntas[0][0] = new Preguntas("¿Qué es el pseudocódigo?",new String[]{"Una forma de escribir algoritmos","Un lenguaje de Java","Un método"});
        preguntas[0][1] = new Preguntas("¿Cuál de las siguientes opciones es un lenguaje de programación?",new String[]{"Https","Java","Cisco"});
        preguntas[0][2] = new Preguntas("¿Cuál es una característica esencial de los algoritmos?",new String[]{"Extensos y Desordenados","Caóticos y Efectivos","Finitos y Ordenados"});
        preguntas[0][3] = new Preguntas("¿Las clases son plantillas encargadas de describir qué?",new String[]{"Atributos y métodos","Otros lenguajes de programación","Paneles"});
        preguntas[0][4] = new Preguntas("¿Qué diferencia a un objeto de una clase?",new String[]{"Son definidos por el programador","Son plantillas abstractas","Ocupan espacio en la memoria"});
        preguntas[0][5] = new Preguntas("¿Cuáles son dos datos de la programación?",new String[]{"Fleet y Soak","Thread y Numb","Boolean y Double"});
        preguntas[0][6] = new Preguntas("¿Qué significan las siglas POO?",new String[]{"Programación Orientada a Objetos","Paseo por la Ópera Otoñal","Piensa, Organiza y Observa"});

        preguntas[0][7] = new Preguntas("¿Qué es un arreglo primitivo?",new String[]{"Un tipo de dato","Una estructura que guarda muchos valores","Una forma de organizar el código"});
        preguntas[0][8] = new Preguntas("¿Cómo se le llama a los valores dentro de un arreglo?",new String[]{"Índice","Menú","Lista"});
        preguntas[0][9] = new Preguntas("¿Qué diferencia un arreglo de objetos con uno primitivo?",new String[]{"Es unidimensional","Su índice queda en posiciones consecutivas","Agrupa referencias al tipo de clase"});
        preguntas[0][10] = new Preguntas("¿Cómo se organizan los arreglos bidimensionales?",new String[]{"Con filas y columnas","Como una lista de compras","No tienen organización"});
        preguntas[0][11] = new Preguntas("¿Qué es el ArrayList?",new String[]{"Una estructura dinámica","Un método de inicio","Herencia del Scanner"});
        preguntas[0][12] = new Preguntas("¿Cuál es un método de ArrayList?",new String[]{"Start","Remove","System.Exit"});
        preguntas[0][13] = new Preguntas("¿Para qué se utiliza la clase abstracta?",new String[]{"Para organizar los atributos","Para generar índices más fácilmente","Actúa como plantilla base"});
        preguntas[0][14] = new Preguntas("¿Qué es el polimorfismo en la programación?",new String[]{"Una forma de llamar varios objetos de distintas clases","Una forma de llamar a varios métodos","Una forma de vincular clases"});

    }

    public int cantidadPaginas(){
        return pagina.size();
    }

    public Pagina obtenerPagina(int numero){
        return pagina.get(numero);
    }

    public Preguntas obtenerPregunta(int numero){
        return preguntas[0][numero];
    }

    public int getIntentos(){
        return intentos;
    }

    public int registrarRespuesta(int[] respuesta){
        //comprueba que no se superen los tres intentos
        if (intentos >= 3) {
            throw new IllegalStateException("Ya se hicieron los tres intentos.");
        }

        //comprobar que se respondan las 15 preguntas
        if (respuesta == null ||respuesta.length != 15) {
            throw new IllegalArgumentException("Se debe responder todas las preguntas.");
        }

        int puntos = 0;
        for (int i = 0; i < respuesta.length; i++) {
            historial[intentos][i] = respuesta[i];
            if (respuesta[i] == respuestasCorrectas[i]) {
                puntos++;
            }
        }
        intentos++;
        return puntos;
    }

    public String mostrarHistorial() {
        String texto = "Historial de intentos:\n";
        for (int i = 0; i < intentos; i++) {
            texto += "Intento " + (i + 1) + ": ";
            for (int j = 0; j < 15; j++) {
                texto += (historial[i][j] + 1) + " ";
            }
            texto += "\n";
        }
        return texto;
    }

}
