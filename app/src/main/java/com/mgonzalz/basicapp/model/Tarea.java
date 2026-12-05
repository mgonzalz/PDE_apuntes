package com.mgonzalz.basicapp.model;

public class Tarea {
    private long id;
    private String titulo;
    private String descripcion;

    public Tarea() {} // Permite crear un objeto sin parámetros.

    public Tarea(long id, String titulo, String descripcion) { // Constructor con parámetros
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
    } // Sirve para crear un objeto pasandole atributos

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
}
