package com.example.lab1gtics.entity;

public class Dish {
    private String nombre;
    private Double precio;
    private Integer preparacion;
    private String tipo;    //entrada, plato principal, etc
    public Dish(String nombre, Double precio, Integer preparacion,  String tipo) {
        this.nombre = nombre;
        this.precio = precio;
        this.preparacion = preparacion;
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getPreparacion() {
        return preparacion;
    }

    public void setPreparacion(Integer preparacion) {
        this.preparacion = preparacion;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
