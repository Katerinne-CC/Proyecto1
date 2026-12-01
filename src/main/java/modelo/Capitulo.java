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
    private int[] respuestasCorrectas = {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1}; //se cambia luego por la posicion del las respuestas correctas por ejemplo= 0,1 o 2
    private int[][] historial = new int[3][15]; 
    private Preguntas[][] preguntas = new Preguntas[1][15]; 
    private int intentos = 0;

    public Capitulo() {
        pagina.add(new CapituloTeoria("Capitulo 1:", 1,""));
        pagina.add(new CapituloTeoria("Capitulo 1:", 2,""));
        pagina.add(new CapituloTeoria("Capitulo 2:", 3,""));
        pagina.add(new CapituloTeoria("Capitulo 2:", 4,""));
        
        preguntas[0][0] = new Preguntas("",new String[]{"","",""});
        preguntas[0][1] = new Preguntas("",new String[]{"","",""});
        preguntas[0][2] = new Preguntas("",new String[]{"","",""});
        preguntas[0][3] = new Preguntas("",new String[]{"","",""});
        preguntas[0][4] = new Preguntas("",new String[]{"","",""});
        preguntas[0][5] = new Preguntas("",new String[]{"","",""});
        preguntas[0][6] = new Preguntas("",new String[]{"","",""});
        preguntas[0][7] = new Preguntas("",new String[]{"","",""});
        preguntas[0][8] = new Preguntas("",new String[]{"","",""});
        preguntas[0][9] = new Preguntas("",new String[]{"","",""});
        preguntas[0][10] = new Preguntas("",new String[]{"","",""});
        preguntas[0][11] = new Preguntas("",new String[]{"","",""});
        preguntas[0][12] = new Preguntas("",new String[]{"","",""});
        preguntas[0][13] = new Preguntas("",new String[]{"","",""});
        preguntas[0][14] = new Preguntas("",new String[]{"","",""});
        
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
        if (respuesta == null ||respuesta.length != 3) {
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
            for (int j = 0; j < 3; j++) {
                texto += (historial[i][j] + 1) + " ";
            }
            texto += "\n";
        }
        return texto;
    }
    
}
