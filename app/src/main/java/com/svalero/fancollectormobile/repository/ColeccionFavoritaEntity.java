package com.svalero.fancollectormobile.repository;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "colecciones_favoritas")
public class ColeccionFavoritaEntity {

    @PrimaryKey(autoGenerate = true)
    private long id;

    private long coleccionId;
    private String nombre;
    private String descripcion;
    private String categoria;
    private boolean esPublica;

    private String notas;
    private long fechaGuardado;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getColeccionId() {
        return coleccionId;
    }

    public void setColeccionId(long coleccionId) {
        this.coleccionId = coleccionId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public boolean isEsPublica() {
        return esPublica;
    }

    public void setEsPublica(boolean esPublica) {
        this.esPublica = esPublica;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    public long getFechaGuardado() {
        return fechaGuardado;
    }

    public void setFechaGuardado(long fechaGuardado) {
        this.fechaGuardado = fechaGuardado;
    }
}
