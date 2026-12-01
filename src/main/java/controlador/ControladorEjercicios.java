/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Capitulo;
import modelo.Evaluable;
import modelo.Preguntas;
import vista.VistaEjercicios;
import vista.VistaMenu;

/**
 *
 * @author kathe
 */
public class ControladorEjercicios implements ActionListener{

    private Capitulo capitulo;
    private Evaluable evaluable; //el mismo capitulo, usado solo para evaluar y calcular resultados
    private VistaMenu vistaMenu;
    private VistaEjercicios vistaEjercicios;
    private int preguntaActual = 0;

    public ControladorEjercicios(Capitulo capitulo, VistaMenu vistaMenu, VistaEjercicios vistaEjercicios) {
        this.capitulo = capitulo;
        this.evaluable = capitulo;
        this.vistaMenu = vistaMenu;
        this.vistaEjercicios = vistaEjercicios;

        vistaEjercicios.addButtonListener(this);

        //si el intento ya estaba terminado se muestran los resultados, si no la primera pregunta
        if (capitulo.todasRespondidas()) {
            mostrarResultados();
        } else {
            mostrarPregunta();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String op = e.getActionCommand();

        switch (op) {
            case "IZQUIERDA":
                irAIzquierda();
                break;

            case "DERECHA":
                irADerecha();
                break;

            case "RESPONDER":
                responder();
                break;

            case "NUEVOINTENTO":
                nuevoIntento();
                break;

            case "VOLVERMENU":
                volverMenu();
                break;
        }
    }

    public void mostrarPregunta() {
        Preguntas pregunta = capitulo.obtenerPregunta(preguntaActual);
        String texto = "Pregunta " + (preguntaActual + 1) + " de " + capitulo.cantidadPreguntas() + "\n\n" + pregunta.getTexto();
        vistaEjercicios.mostrarPregunta(texto, pregunta.getOpciones());

        boolean respondida = capitulo.estaRespondida(preguntaActual);

        if (respondida) {
            //una pregunta ya respondida se muestra bloqueada con su retroalimentacion
            vistaEjercicios.marcarOpcion(capitulo.obtenerRespuestaActual(preguntaActual));
            vistaEjercicios.habilitarOpciones(false);
            vistaEjercicios.mostrarRetroalimentacion(capitulo.obtenerRetroalimentacion(preguntaActual));
        } else {
            vistaEjercicios.limpiarSeleccion();
            vistaEjercicios.habilitarOpciones(true);
            vistaEjercicios.mostrarRetroalimentacion("");
        }

        //solo se puede avanzar si la pregunta actual ya fue respondida
        vistaEjercicios.habilitarBotones(preguntaActual > 0, respondida && preguntaActual < capitulo.cantidadPreguntas() - 1);
    }

    public void responder() {
        int opcion = vistaEjercicios.obtenerOpcionSeleccionada();

        try {
            evaluable.responderPregunta(preguntaActual, opcion);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            vistaEjercicios.mostrarRetroalimentacion(ex.getMessage());
            return;
        }

        if (capitulo.todasRespondidas()) {
            //se respondio la ultima pregunta: se guarda el intento y se muestran los resultados
            capitulo.terminarIntento();
            vistaEjercicios.mostrarRetroalimentacion(capitulo.obtenerRetroalimentacion(preguntaActual));
            mostrarResultados();
        } else {
            mostrarPregunta();
        }
    }

    public void mostrarResultados() {
        String texto = "Resultados del intento " + capitulo.getIntentos() + " de 3\n\n"
                + "Total respondido: " + capitulo.contarRespondidas() + "\n"
                + "Aciertos: " + evaluable.contarAciertos() + "\n"
                + "Errores: " + evaluable.contarErrores() + "\n"
                + "Porcentaje: " + String.format("%.2f", evaluable.calcularPorcentaje()) + "%\n\n"
                + capitulo.mostrarHistorial();

        vistaEjercicios.mostrarResultados(texto);
        vistaEjercicios.habilitarBotones(false, false);
    }

    public void nuevoIntento() {
        try {
            capitulo.nuevoIntento();
        } catch (IllegalStateException ex) {
            vistaEjercicios.mostrarRetroalimentacion(ex.getMessage());
            return;
        }

        preguntaActual = 0;
        vistaEjercicios.modoPreguntas();
        mostrarPregunta();
    }

    public void irAIzquierda() {
        if (preguntaActual > 0) {
            preguntaActual--;
            mostrarPregunta();
        }
    }

    public void irADerecha() {
        if (preguntaActual < capitulo.cantidadPreguntas() - 1) {
            preguntaActual++;
            mostrarPregunta();
        }
    }

    public void volverMenu() {
        vistaEjercicios.dispose();
        vistaMenu.setVisible(true);
    }

}
