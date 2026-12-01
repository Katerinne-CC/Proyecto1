/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import vista.VistaCap;
import vista.VistaCreditos;
import vista.VistaMenu;
import vista.VistaResumen;

/**
 *
 * @author Lab2-450176
 */
public class ControladorMenu implements ActionListener{

    VistaMenu vistaMenu = new VistaMenu();

    public ControladorMenu() {
        vistaMenu.addMenuListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String op = e.getActionCommand();
        
        switch(op){
            case"CAPITULOS":
                    abrirCapitulos();
                    break;
            case"RESUMEN":
                abrirResumen();
                break;
            case"EJERCICIOS":
                    
                    break;
            case"CREDITOS":
                    abrirCreditos();
                    break;
            case"SALIR":
                    vistaMenu.dispose();
                    break;
        }
    }
    
    public void inicioMenu(){
        vistaMenu.setLocationRelativeTo(null);
        vistaMenu.setVisible(true);
    }
    
    public void abrirCapitulos(){
        VistaCap vistaCap = new VistaCap();
        ControladorCapitulos controladorCapitulos = new ControladorCapitulos(vistaMenu, vistaCap);
        
        vistaMenu.setVisible(false);
        
        vistaCap.setLocationRelativeTo(null);
        vistaCap.setVisible(true);
    }
    
    public void abrirResumen(){
         VistaResumen vistaResumen = new VistaResumen();

    ControladorResumen controladorResumen = new ControladorResumen(vistaMenu, vistaResumen);

    vistaMenu.setVisible(false);

    vistaResumen.setLocationRelativeTo(null);
    vistaResumen.setVisible(true);
    }
    
    public void abrirEjercicios(){
        
    }
    
    public void abrirCreditos(){
        VistaCreditos vistaCreditos = new VistaCreditos();
        ControladorCreditos controladorCreditos = new ControladorCreditos(vistaMenu, vistaCreditos);

        vistaMenu.setVisible(false);

        vistaCreditos.setLocationRelativeTo(null);
        vistaCreditos.setVisible(true);
    }
    
}
