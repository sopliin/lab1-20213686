package com.example.lab1gtics.entity;

public class OrderStatus {
    private Order pedido;
    private String estado;

    public OrderStatus(Order pedido, String estado) {}

    public Order getPedido() {
        return pedido;
    }
    public void setPedido(Order pedido) {
        this.pedido = pedido;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
}
