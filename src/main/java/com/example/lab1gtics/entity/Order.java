package com.example.lab1gtics.entity;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private Integer id;
    private String estado;
    private String tipo;        // llevar o no
    private String cliente;
    private List<Dish> pedido = new ArrayList<>();

    public Order(Integer id, String estado, String tipo, String cliente, List<Dish> pedido) {
        this.id = id;
        this.estado = estado;
        this.tipo = tipo;
        this.cliente = cliente;
        this.pedido = pedido;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public List<Dish> getPedido() {
        return pedido;
    }

    public void setPedido(List<Dish> pedido) {
        this.pedido = pedido;
    }
}
