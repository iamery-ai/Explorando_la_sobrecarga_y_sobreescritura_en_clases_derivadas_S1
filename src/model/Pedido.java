package model;

public class Pedido {
    int idPedido;
    String direccionEntrega;
    String tipoPedido;

    public Pedido(int idPedido, String direccionEntrega, String tipoPedido) {
        this.idPedido = idPedido;
        this.direccionEntrega = direccionEntrega;
        this.tipoPedido = tipoPedido;
    }

    public void agregarRepartidor() {
        System.out.println("Repartidor Agregado!");
    }

    public void agregarRepartidor(String nombreRepartidor) {
        System.out.println("Repartidor" + nombreRepartidor + " Agregado!");
    }
}
