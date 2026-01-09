package model;

public class PedidoExpress extends Pedido{
    public PedidoExpress(int idPedido, String direccionEntrega, String tipoPedido) {
        super(idPedido, direccionEntrega, tipoPedido);
    }

    @Override
    public void agregarRepartidor() {
        System.out.println("Repartidor Express Agregado!");
    }

    @Override
    public void agregarRepartidor(String nombreRepartidor) {
        System.out.println("Agregando repartidor...");
        System.out.println("Repartidor es el mas cercano!");
        System.out.println("Repartidor " + nombreRepartidor + " asignado!");
    }
}
