package model;

public class PedidoEncomienda extends Pedido {
    public PedidoEncomienda(int idPedido, String direccionEntrega, String tipoPedido) {
        super(idPedido, direccionEntrega, tipoPedido);
    }

    @Override
    public void agregarRepartidor() {
        System.out.println("Repartidor de Encomienda Agregado!");
    }
    @Override
    public void agregarRepartidor(String nombreRepartidor) {
        System.out.println("Agregando repartidor...");
        System.out.println("Peso encomienda verificado!");
        System.out.println("Repartidor " + nombreRepartidor + " asignado!");
    }
}
