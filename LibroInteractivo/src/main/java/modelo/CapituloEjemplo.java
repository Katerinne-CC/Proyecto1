/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author kathe
 */
public class CapituloEjemplo extends Pagina{

    private String codigo;

    //el contenido de la pagina es la explicacion del ejemplo
    public CapituloEjemplo(String titulo, int numeroPagina, String contenido, String codigo) {
        super(titulo, numeroPagina, contenido);
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    @Override
    public String mostrarContenido() {
        //muestra el titulo, el codigo de ejemplo y su explicacion
        return "EJEMPLO - " + getTitulo() + "\n\n"
                + "Código:\n" + codigo + "\n\n"
                + "Explicación:\n" + getContenido();
    }

}
