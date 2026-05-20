package com.tienda.tiendawebexpress.model;

public class Producto {

    private Long id;
    private String nombre;
    private double precio;
    private String categoria;
    private String descripcion;
    private String imagen;

    public Producto(Long id, String nombre, double precio,
                    String categoria, String descripcion, String imagen) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.imagen = imagen;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getImagen() {
        return imagen;
    }
}