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
public class Capitulo implements Evaluable {
    private ArrayList<Pagina> pagina = new ArrayList<>();
    private int[] respuestasCorrectas = {0,1,2,0,2,2,0,1,0,2,0,0,1,2,0}; //posicion de la respuesta correcta de cada pregunta (0, 1 o 2)
    private int[][] historial = new int[3][15];
    private Preguntas[][] preguntas = new Preguntas[1][15];
    private int intentos = 0;
    private int[] respuestasActuales = new int[15]; //respuestas del intento en curso (-1 = sin responder)
    private int[] tiempos = new int[3]; //segundos que duro cada intento terminado
    private int segundosActuales = 0; //segundos que lleva el intento en curso

    public Capitulo() {
        pagina.add(new CapituloTeoria("Capítulo 1: La programación y sus lenguajes", 1,"La programación es el proceso de diseñar, escribir, probar y mantener instrucciones ordenadas para que una computadora u otro dispositivo ejecute tareas específicas y resuelva problemas.\n" +
        "\nUn lenguaje de programación es un conjunto de reglas, símbolos y sintaxis que permite escribir instrucciones para que una computadora ejecute tareas." + "\nSirve como un tipo de puente entre la lógica humana y el código máquina que entiende el hardware. Algunos lenguajes de programación más populares son: Java, Python, JavaScript y C++"));
        pagina.add(new CapituloTeoria("Capítulo 1: Algoritmos", 2,"Un algoritmo es una secuencia finita, ordenada y precisa de pasos lógicos diseñados para resolver un problema específico, para que un algoritmo sea efectivo y robusto.\n" + "Los fundamentos principales de estos son Finitud, Orden, Precisión, Efectividad, Verificabilidad."));
        pagina.add(new CapituloTeoria("Capítulo 1: Clases y Objetos", 3,"Las clases son datos definidos por el programador, son plantillas abstractas que describen atributos y métodos, también estas NO ocupan memoria.\n" + "Mientras tanto los objetos son una instancia creada a partir del molde. Poseen vida propia y datos específicos y estos SÍ ocupan espacio en la memoria."));
        pagina.add(new CapituloEjemplo("Capítulo 1: Ejemplo de Clases y Objetos", 4,
                "Perro es la clase (el molde) con un atributo y un método. miPerro es un objeto creado con new a partir de esa clase; al llamar ladrar() se imprime \"Toby dice guau\".",
                "public class Perro {\n"
                + "    private String nombre;\n\n"
                + "    public Perro(String nombre) {\n"
                + "        this.nombre = nombre;\n"
                + "    }\n\n"
                + "    public void ladrar() {\n"
                + "        System.out.println(nombre + \" dice guau\");\n"
                + "    }\n"
                + "}\n\n"
                + "Perro miPerro = new Perro(\"Toby\");\n"
                + "miPerro.ladrar();"));
        pagina.add(new CapituloTeoria("Capítulo 1: Pseudocódigo", 5,"El pseudocódigo es una forma de escribir algoritmos usando lenguaje natural, sin preocuparse por la sintaxis estricta de un lenguaje de programación. Es el puente perfecto entre la idea y el código final.\n"));
        pagina.add(new CapituloTeoria("Capítulo 1: Programación Orientada a Objetos [POO]", 6,"Es un paradigma de programación que organiza el software en objetos, los cuales combinan atributos y métodos en una misma unidad."));
        pagina.add(new CapituloTeoria("Capítulo 1: Datos importantes de la programación", 7,"Existen 5 tipos de datos dentro de la Programación: " + "\nString: Se utiliza para caracteres más largos"
        + "\nInt: Se utiliza para números enteros sin decimales" + "\nBoolean: Se utiliza para las situaciones de Verdadero o Falso" + "\nDouble: Se utiliza para números con decimales" + "\nChar: Es utilizado para un solo valor letra o símbolo"));
        pagina.add(new CapituloEjemplo("Capítulo 1: Ejemplo de Tipos de Datos", 8,
                "Cada variable usa el tipo de dato adecuado: texto en String, número entero en int, número con decimales en double, verdadero o falso en boolean y un solo carácter en char (entre comillas simples).",
                "String nombre = \"Ana\";\n"
                + "int edad = 15;\n"
                + "double estatura = 1.62;\n"
                + "boolean esEstudiante = true;\n"
                + "char inicial = 'A';"));
        pagina.add(new CapituloTeoria("Capítulo 2: Arreglos Unidimensionales", 9,"Un arreglo es una estructura que guarda muchos valores del mismo tipo en una sola variable." + "\nLos valores quedan en posiciones consecutivas de memoria y cada uno se identifica con un número llamado índice."));
        pagina.add(new CapituloEjemplo("Capítulo 2: Ejemplo de Arreglo Unidimensional", 10,
                "El arreglo guarda 3 notas. El for recorre cada índice desde 0 hasta notas.length - 1 e imprime el valor guardado en cada posición.",
                "int[] notas = {80, 95, 70};\n\n"
                + "for (int i = 0; i < notas.length; i++) {\n"
                + "    System.out.println(\"Nota \" + i + \": \" + notas[i]);\n"
                + "}"));
        pagina.add(new CapituloTeoria("Capítulo 2: Arreglo de Objetos", 11,"Un arreglo de objetos es una estructura de tamaño fijo que agrupa referencias del mismo tipo de clase." + "\nCada posición se identifica por un índice y puede apuntar a un objeto compatible o contener null."));
        pagina.add(new CapituloTeoria("Capítulo 2: ¿Cómo diferenciar a ambos tipos de arreglos?", 12,"Los arreglos de tipo primitivo contienen directamente el valor en sus casillas.\n" +"Mientras que los arreglos de tipo objeto contienen en sus casillas una referencia al objeto."));
        pagina.add(new CapituloTeoria("Capítulo 2: Arreglo Bidimensional", 13,"Es una estructura de datos organizada como una tabla con filas y columnas, donde cada elemento se identifica mediante dos índices."));
        pagina.add(new CapituloTeoria("Capítulo 2: ArrayList", 14,"Se trata de una estructura dinámica, flexible y muy práctica para almacenar y manipular datos."));
        pagina.add(new CapituloTeoria("Capítulo 2: Métodos del ArrayList", 15,"Algunos métodos del ArrayList son:\n" + "\nadd(): Añade un elemento al final de la lista.\n" + "\nget(): Devuelve el elemento en la posición indicada (empieza en 0).\n" + "\nremove(): Permite eliminar por índice o por valor.\n" + "\nsize(): Devuelve el número de elementos almacenados.\n" +"\nset(): Reemplaza el valor de una posición concreta."));
        pagina.add(new CapituloEjemplo("Capítulo 2: Ejemplo de ArrayList", 16,
                "Se agregan dos frutas con add(), se elimina la de la posición 0 con remove() y size() imprime 1, porque solo queda \"Pera\".",
                "ArrayList<String> frutas = new ArrayList<>();\n"
                + "frutas.add(\"Manzana\");\n"
                + "frutas.add(\"Pera\");\n"
                + "frutas.remove(0);\n"
                + "System.out.println(frutas.size());"));
        pagina.add(new CapituloTeoria("Capítulo 2: Clases de Herencia", 17,"Dentro de la programación orientada a objetos (POO), la expresión clases de herencia suele referirse tanto a los roles de las clases que participan como a los tipos de herencia."));
        pagina.add(new CapituloTeoria("Capítulo 2: Clases Padre e Hijas", 18,"Las clases de herencia se dividen en dos partes:\n" + "\nLa clase Padre es la clase general que aporta atributos y métodos comunes. Mientras que la clase hija es la clase específica que hereda de la clase padre y puede añadir o modificar comportamientos."));
        pagina.add(new CapituloTeoria("Capítulo 2: Clases Abstractas", 19,"Las clases abstractas pertenecen también a las clases de Herencia, estas sirven como una plantilla base y no pueden instanciarse directamente; suelen definir métodos que las subclases deben implementar."));
        pagina.add(new CapituloTeoria("Capítulo 2: Polimorfismo", 20,"El polimorfismo dentro de la programación permite que objetos de distintas subclases ejecuten respuestas distintas ante la llamada de un mismo método."));


        preguntas[0][0] = new Preguntas("¿Qué es el pseudocódigo?",new String[]{"Una forma de escribir algoritmos","Un lenguaje de Java","Un método"},
                "El pseudocódigo describe los pasos de un algoritmo con lenguaje natural, sin la sintaxis estricta de un lenguaje de programación.");
        preguntas[0][1] = new Preguntas("¿Cuál de las siguientes opciones es un lenguaje de programación?",new String[]{"Https","Java","Cisco"},
                "Java es un lenguaje de programación. Https es un protocolo de internet y Cisco es una empresa de redes.");
        preguntas[0][2] = new Preguntas("¿Cuál es una característica esencial de los algoritmos?",new String[]{"Extensos y Desordenados","Caóticos y Efectivos","Finitos y Ordenados"},
                "Un algoritmo debe ser finito (termina) y ordenado (sus pasos siguen una secuencia).");
        preguntas[0][3] = new Preguntas("¿Las clases son plantillas encargadas de describir qué?",new String[]{"Atributos y métodos","Otros lenguajes de programación","Paneles"},
                "Una clase es una plantilla que describe los atributos (datos) y los métodos (acciones) de sus objetos.");
        preguntas[0][4] = new Preguntas("¿Qué diferencia a un objeto de una clase?",new String[]{"Son definidos por el programador","Son plantillas abstractas","Ocupan espacio en la memoria"},
                "La clase es solo el molde y no ocupa memoria; el objeto es una instancia creada a partir de ella y sí ocupa espacio en memoria.");
        preguntas[0][5] = new Preguntas("¿Cuáles son dos datos de la programación?",new String[]{"Fleet y Soak","Thread y Numb","Boolean y Double"},
                "Boolean guarda verdadero o falso y Double guarda números con decimales.");
        preguntas[0][6] = new Preguntas("¿Qué significan las siglas POO?",new String[]{"Programación Orientada a Objetos","Paseo por la Ópera Otoñal","Piensa, Organiza y Observa"},
                "POO significa Programación Orientada a Objetos: organiza el software en objetos con atributos y métodos.");

        preguntas[0][7] = new Preguntas("¿Qué es un arreglo primitivo?",new String[]{"Un tipo de dato","Una estructura que guarda muchos valores","Una forma de organizar el código"},
                "Un arreglo es una estructura que guarda muchos valores del mismo tipo en una sola variable.");
        preguntas[0][8] = new Preguntas("¿Cómo se le llama a los valores dentro de un arreglo?",new String[]{"Índice","Menú","Lista"},
                "Cada posición de un arreglo se identifica con un número llamado índice, que empieza en 0.");
        preguntas[0][9] = new Preguntas("¿Qué diferencia un arreglo de objetos con uno primitivo?",new String[]{"Es unidimensional","Su índice queda en posiciones consecutivas","Agrupa referencias al tipo de clase"},
                "Un arreglo primitivo guarda el valor directamente; un arreglo de objetos guarda referencias a objetos de una clase.");
        preguntas[0][10] = new Preguntas("¿Cómo se organizan los arreglos bidimensionales?",new String[]{"Con filas y columnas","Como una lista de compras","No tienen organización"},
                "Un arreglo bidimensional se organiza como una tabla de filas y columnas, y cada elemento usa dos índices.");
        preguntas[0][11] = new Preguntas("¿Qué es el ArrayList?",new String[]{"Una estructura dinámica","Un método de inicio","Herencia del Scanner"},
                "El ArrayList es una estructura dinámica: su tamaño crece o disminuye cuando agregas o eliminas elementos.");
        preguntas[0][12] = new Preguntas("¿Cuál es un método de ArrayList?",new String[]{"Start","Remove","System.Exit"},
                "remove() es un método de ArrayList que elimina un elemento por su índice o por su valor.");
        preguntas[0][13] = new Preguntas("¿Para qué se utiliza la clase abstracta?",new String[]{"Para organizar los atributos","Para generar índices más fácilmente","Actúa como plantilla base"},
                "Una clase abstracta es una plantilla base: no se puede instanciar y define métodos que las subclases deben implementar.");
        preguntas[0][14] = new Preguntas("¿Qué es el polimorfismo en la programación?",new String[]{"Una forma de llamar varios objetos de distintas clases","Una forma de llamar a varios métodos","Una forma de vincular clases"},
                "El polimorfismo permite que objetos de distintas clases respondan de forma diferente al llamar al mismo método.");

        limpiarRespuestas();
    }

    //pone todas las respuestas del intento en -1 (sin responder)
    private void limpiarRespuestas() {
        for (int i = 0; i < respuestasActuales.length; i++) {
            respuestasActuales[i] = -1;
        }
    }

    public int cantidadPreguntas() {
        return preguntas[0].length;
    }

    public boolean estaRespondida(int numero) {
        return respuestasActuales[numero] != -1;
    }

    public int obtenerRespuestaActual(int numero) {
        return respuestasActuales[numero];
    }

    //guarda la respuesta de una pregunta y devuelve si fue correcta
    @Override
    public boolean responderPregunta(int numero, int opcion) {
        //selección ausente
        if (opcion < 0 || opcion > 2) {
            throw new IllegalArgumentException("Debes seleccionar una opción antes de responder.");
        }

        //evita que una pregunta se cuente dos veces
        if (estaRespondida(numero)) {
            throw new IllegalStateException("Esta pregunta ya fue respondida.");
        }

        respuestasActuales[numero] = opcion;
        return opcion == respuestasCorrectas[numero];
    }

    //texto de retroalimentación de una pregunta ya respondida
    public String obtenerRetroalimentacion(int numero) {
        Preguntas pregunta = preguntas[0][numero];

        if (respuestasActuales[numero] == respuestasCorrectas[numero]) {
            return "¡Correcto! " + pregunta.getExplicacion();
        } else {
            String correcta = pregunta.getOpciones()[respuestasCorrectas[numero]];
            return "Incorrecto. La respuesta correcta es: " + correcta + ". " + pregunta.getExplicacion();
        }
    }

    public boolean todasRespondidas() {
        return contarRespondidas() == respuestasActuales.length;
    }

    public int contarRespondidas() {
        int total = 0;
        for (int i = 0; i < respuestasActuales.length; i++) {
            if (respuestasActuales[i] != -1) {
                total++;
            }
        }
        return total;
    }

    @Override
    public int contarAciertos() {
        int aciertos = 0;
        for (int i = 0; i < respuestasActuales.length; i++) {
            if (respuestasActuales[i] == respuestasCorrectas[i]) {
                aciertos++;
            }
        }
        return aciertos;
    }

    @Override
    public int contarErrores() {
        return contarRespondidas() - contarAciertos();
    }

    @Override
    public double calcularPorcentaje() {
        return contarAciertos() * 100.0 / respuestasActuales.length;
    }

    //guarda el intento terminado en el historial
    public void terminarIntento() {
        registrarRespuesta(respuestasActuales);
        //registrarRespuesta ya sumo 1 a intentos, por eso se usa intentos - 1
        tiempos[intentos - 1] = segundosActuales;
    }

    //empieza un intento nuevo, si todavía quedan intentos
    public void nuevoIntento() {
        if (intentos >= 3) {
            throw new IllegalStateException("Ya se hicieron los tres intentos.");
        }
        limpiarRespuestas();
        segundosActuales = 0;
    }

    //lo llama el cronometro cada segundo
    public void sumarSegundo() {
        segundosActuales++;
    }

    public int getSegundosActuales() {
        return segundosActuales;
    }

    public int obtenerTiempoIntento(int intento) {
        return tiempos[intento];
    }

    //convierte segundos a formato mm:ss, por ejemplo 135 -> "02:15"
    public String formatearTiempo(int segundos) {
        int minutos = segundos / 60;
        int resto = segundos % 60;
        return String.format("%02d:%02d", minutos, resto);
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

    //cuenta los aciertos de un intento ya guardado en la matriz historial
    public int contarAciertosIntento(int intento) {
        int aciertos = 0;
        for (int j = 0; j < historial[intento].length; j++) {
            if (historial[intento][j] == respuestasCorrectas[j]) {
                aciertos++;
            }
        }
        return aciertos;
    }

    //texto con los resultados de todos los intentos terminados
    public String obtenerResumenResultados() {
        String texto = "Resultados\n\n";
        int total = respuestasCorrectas.length;

        if (intentos == 0) {
            texto += "Aún no has terminado ningún intento.\n"
                    + "Ve a Ejercicios y responde las 15 preguntas para ver tus resultados aquí.\n";
        } else {
            texto += "Intentos realizados: " + intentos + " de 3\n\n";

            int mejorIntento = 0;
            int mejoresAciertos = -1;

            //recorre cada fila (intento) de la matriz historial
            for (int i = 0; i < intentos; i++) {
                int aciertos = contarAciertosIntento(i);
                int errores = total - aciertos;
                double porcentaje = aciertos * 100.0 / total;

                texto += "Intento " + (i + 1) + ":\n"
                        + "  Aciertos: " + aciertos + "\n"
                        + "  Errores: " + errores + "\n"
                        + "  Porcentaje: " + String.format("%.2f", porcentaje) + "%\n"
                        + "  Tiempo: " + formatearTiempo(tiempos[i]) + "\n\n";

                if (aciertos > mejoresAciertos) {
                    mejoresAciertos = aciertos;
                    mejorIntento = i;
                }
            }

            texto += "Mejor intento: Intento " + (mejorIntento + 1)
                    + " (" + String.format("%.2f", mejoresAciertos * 100.0 / total) + "%)\n";
        }

        //intento a medias: tiene respuestas pero no esta completo
        int respondidas = contarRespondidas();
        if (respondidas > 0 && respondidas < total) {
            texto += "\nPreguntas respondidas en el intento actual: " + respondidas + " de " + total + "\n";
        }

        return texto;
    }

}
