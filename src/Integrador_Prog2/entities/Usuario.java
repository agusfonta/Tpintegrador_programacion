package Integrador_Prog2.entities;

import java.util.ArrayList;
import java.util.List;

public class Usuario extends Base{
    private String nombre;
    private String apellido;
    private String mail;
    private int celular;
    private String contraseña;
    private String rol;
    private List<Pedido> listaPedidos = new ArrayList<>();
    // relación 1:N con Pedido).



}
