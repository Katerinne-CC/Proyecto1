/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author kathe
 */
public class CapituloTeoria extends Pagina{

    public CapituloTeoria(String titulo, int numeroPagina, String contenido) {
        super(titulo, numeroPagina, contenido);
    }

    @Override
    public String mostrarContenido() {
        //muestra el titulo, una linea en blanco y el texto de la pagina
        return getTitulo() + "\n\n" + getContenido();
    }
    
}
