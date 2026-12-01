/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Capitulo;
import modelo.Pagina;
import vista.VistaCap;
import vista.VistaMenu;

/**
 *
 * @author kathe
 */
public class ControladorCapitulos implements ActionListener{
    
    private Capitulo capitulo;
    private VistaMenu vistaMenu;
    private VistaCap vistaCap;
    private int paginaActual = 0;

    public ControladorCapitulos(VistaMenu vistaMenu, VistaCap vistaCap) {
        this.vistaMenu = vistaMenu;
        this.vistaCap = vistaCap;
        this.capitulo = new Capitulo();

        vistaCap.addButtonListener(this);

        //muestra la primera pagina al abrir la ventana
        mostrarPagina();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        String op = e.getActionCommand();
        
        switch (op){
            case"IZQUIERDA":
                irAIzquierda();
                break;
                
            case"VOLVERMENU":
                volverMenu();
                break;
                
            case"DERECHA":
                irADerecha();
                break;
        }
    }
    
    public void mostrarPagina(){
        //polimorfismo: la referencia es de tipo Pagina, pero cada objeto (CapituloTeoria o CapituloEjemplo)
        //muestra su contenido de forma distinta
        Pagina pagina = capitulo.obtenerPagina(paginaActual);
        vistaCap.mostrarTexto(pagina.mostrarContenido());
        vistaCap.habilitarBotones(paginaActual > 0, paginaActual < capitulo.cantidadPaginas()-1);
        
    }
    
    public void irAIzquierda(){
        if(paginaActual > 0){
            paginaActual--;
            mostrarPagina();
        }
    }
    
    public void irADerecha(){
        if(paginaActual < capitulo.cantidadPaginas() - 1){
            paginaActual++;
            mostrarPagina();
        }
    }
    
    public void volverMenu(){
        vistaCap.dispose();
        vistaMenu.setVisible(true);
    }
    
}
