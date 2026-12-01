/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author kathe
 */
public class Preguntas {
    private String texto;
    private String[] opciones;
    private String explicacion;

    public Preguntas (String texto, String[] opciones, String explicacion) {
        this.texto = texto;
        this.opciones = opciones;
        this.explicacion = explicacion;
    }

    public String getTexto() {
        return texto;
    }

    public String[] getOpciones() {
        return opciones;
    }

    public String getExplicacion() {
        return explicacion;
    }
}
