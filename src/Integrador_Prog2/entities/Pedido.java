package Integrador_Prog2.entities;

public class Pedido extends Base implements Calculable{
    // relación de composición 1:N con DetallePedido).
    // Crear adentro del constructor
    // Implementa la interfaz Calculable (método calcularTotal()).
    // Métodos propios: addDetallePedido(int, Double, Producto),
    //findeDetallePedidoByProducto(Producto),
    //deleteDetallePedidoByProducto(Producto).
    // hereda de Base + fecha (LocalDate), estado, total, formaPago


}
