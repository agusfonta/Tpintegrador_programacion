package Integrador_Prog2.entities;

import java.util.ArrayList;
import java.util.List;

public class Categoria extends Base{
    private String nombre;
    private String descripcion;
    private List<Producto> listaProductos = new ArrayList<>();
    // (ASOCIACION relación 1:N con Producto)

}
