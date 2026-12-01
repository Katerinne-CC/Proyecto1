/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelo;

/**
 * Responsabilidad: evaluar las respuestas del usuario y calcular sus resultados.
 *
 * @author kathe
 */
public interface Evaluable {

    //guarda la respuesta de una pregunta y devuelve si fue correcta
    boolean responderPregunta(int numero, int opcion);

    int contarAciertos();

    int contarErrores();

    double calcularPorcentaje();

}
