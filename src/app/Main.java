package app;

import model.PedidoComida;
import model.PedidoEncomienda;
import model.PedidoExpress;

public class Main {
    public static void main(String[] args) {
        System.out.println("Pedido Comida");
        System.out.println("-------------");
        PedidoComida pedidoComida = new PedidoComida(1, "Alameda 2304", "comida");
        pedidoComida.agregarRepartidor("Juan");
        pedidoComida.agregarRepartidor();

        System.out.println("\n");
        System.out.println("Pedido Encomienda");
        System.out.println("-------------");
        PedidoEncomienda pedidoEncomienda = new PedidoEncomienda(2, "Alameda 2304", "encomienda");
        pedidoEncomienda.agregarRepartidor("Nina");
        pedidoEncomienda.agregarRepartidor();

        System.out.println("\n");
        System.out.println("Pedido Express");
        System.out.println("-------------");
        PedidoExpress pedidoExpress = new PedidoExpress(3, "Alameda 2304", "express");
        pedidoExpress.agregarRepartidor("Marcos");
        pedidoExpress.agregarRepartidor();
    }

}
