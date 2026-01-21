package com.svalero.fancollectormobile.model;

public class Item {

    private long id;
    private String nombre;
    private String descripcion;
    private long idColeccion;

    private String imagenUrl;
    private String tipo;
    private String rareza;
    private int anioLanzamiento;

    public Item() {
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public long getIdColeccion() { return idColeccion; }
    public void setIdColeccion(long idColeccion) { this.idColeccion = idColeccion; }

    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getRareza() { return rareza; }
    public void setRareza(String rareza) { this.rareza = rareza; }

    public int getAnioLanzamiento() { return anioLanzamiento; }
    public void setAnioLanzamiento(int anioLanzamiento) { this.anioLanzamiento = anioLanzamiento; }
}
