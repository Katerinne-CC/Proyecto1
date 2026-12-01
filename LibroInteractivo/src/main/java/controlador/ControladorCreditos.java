/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import vista.VistaCreditos;
import vista.VistaMenu;

/**
 *
 * @author kathe
 */
public class ControladorCreditos implements ActionListener{

    private VistaMenu vistaMenu;
    private VistaCreditos vistaCreditos;

    public ControladorCreditos(VistaMenu vistaMenu, VistaCreditos vistaCreditos) {
        this.vistaMenu = vistaMenu;
        this.vistaCreditos = vistaCreditos;

        vistaCreditos.addButtonListener(this);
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
        vistaCreditos.dispose();
        vistaMenu.setVisible(true);
    }

}
