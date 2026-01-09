package model;

public class PedidoComida extends Pedido {

    public PedidoComida(int idPedido, String direccionEntrega, String tipoPedido) {
        super(idPedido, direccionEntrega, tipoPedido);
    }

    @Override
    public void agregarRepartidor() {
        System.out.println("Repartidor de Comida Agregado!");
    }

    @Override
    public void agregarRepartidor(String nombreRepartidor) {
        System.out.println("Agregando repartidor...");
        System.out.println("Mochila termica verificada!");
        System.out.println("Repartidor " + nombreRepartidor + " asignado!");
    }
}
