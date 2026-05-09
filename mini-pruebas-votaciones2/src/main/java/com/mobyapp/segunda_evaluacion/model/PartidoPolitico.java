package com.mobyapp.segunda_evaluacion.model;

public class PartidoPolitico {

    private Long id;
    private String nombre;
    private String sigla;

    // Constructor vacío
    public PartidoPolitico() {
    }

    // Constructor con parámetros
    public PartidoPolitico(Long id, String nombre, String sigla) {
        this.id = id;
        this.nombre = nombre;
        this.sigla = sigla;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }
}