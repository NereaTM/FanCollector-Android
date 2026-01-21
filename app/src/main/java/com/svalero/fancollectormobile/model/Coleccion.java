package com.svalero.fancollectormobile.model;

public class Coleccion {

    private long id;
    private long idCreador;
    private String nombre;
    private String descripcion;
    private String categoria;
    private boolean esPublica;
    private boolean usableComoPlantilla;

    public Coleccion() {
    }

    public Coleccion(long id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public long getId() { return id; }
    public long getIdCreador() { return idCreador; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getCategoria() { return categoria; }
    public boolean isEsPublica() { return esPublica; }
    public boolean isUsableComoPlantilla() { return usableComoPlantilla; }

    public void setId(long id) { this.id = id; }
    public void setIdCreador(long idCreador) { this.idCreador = idCreador; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public void setEsPublica(boolean esPublica) { this.esPublica = esPublica; }
    public void setUsableComoPlantilla(boolean usableComoPlantilla) {
        this.usableComoPlantilla = usableComoPlantilla;
    }
}
