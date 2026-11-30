/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import vista.VistaCap;
import vista.VistaMenu;

/**
 *
 * @author kathe
 */
public class ControladorCapitulos implements ActionListener{
    
    private VistaMenu vistaMenu;
    private VistaCap vistaCap;
    private int paginaActual = 0;

    public ControladorCapitulos(VistaMenu vistaMenu, VistaCap vistaCap) {
        this.vistaMenu = vistaMenu;
        this.vistaCap = vistaCap;
        
        vistaCap.addButtonListener(this);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        String op = e.getActionCommand();
        
        switch (op){
            case"IZQUIERDA":
                
                break;
                
            case"VOLVERMENU":
                volverMenu();
                break;
                
            case"DERECHA":
                
                break;
        }
    }
    
    public void mostrarPagina(){
        //vistaCap.mostrarTexto()
    }
    
    public void irAIzquierda(){
        if(paginaActual > 0){
            
        }
    }
    
    public void irADerecha(){
        
    }
    
    public void volverMenu(){
        vistaCap.dispose();
        vistaMenu.setVisible(true);
    }
    
}
