/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Capitulo;
import vista.VistaMenu;
import vista.VistaResumen;

/**
 *
 * @author kathe
 */
public class ControladorResumen implements ActionListener{

    private Capitulo capitulo;
    private VistaMenu vistaMenu;
    private VistaResumen vistaResumen;

    public ControladorResumen(Capitulo capitulo, VistaMenu vistaMenu, VistaResumen vistaResumen) {
        this.capitulo = capitulo;
        this.vistaMenu = vistaMenu;
        this.vistaResumen = vistaResumen;

        vistaResumen.addButtonListener(this);

        //muestra los resultados de los ejercicios
        vistaResumen.mostrarTexto(this.capitulo.obtenerResumenResultados());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String op = e.getActionCommand();

        switch (op) {

            case "VOLVERMENU":
                volverMenu();
            break;
        }
    }

    public void volverMenu() {

        vistaResumen.dispose();
        vistaMenu.setVisible(true);
    }

}
