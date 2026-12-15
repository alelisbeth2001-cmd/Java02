package com.estudio.tatuajes.dominio;

public class Tatuaje {
    private String id;
    private String nombre;
    private String insumos;
    private String precio;

    public Tatuaje() {
    }

    public Tatuaje(String id, String nombre, String insumos, String precio) {
        this.id = id;
        this.nombre = nombre;
        this.insumos = insumos;
        this.precio = precio;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getInsumos() {
        return insumos;
    }

    public void setInsumos(String insumos) {
        this.insumos = insumos;
    }

    public String getPrecio() {
        return precio;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Tatuaje {" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", insumos='" + insumos + '\'' +
                ", precio='" + precio + '\'' +
                '}';
    }
}