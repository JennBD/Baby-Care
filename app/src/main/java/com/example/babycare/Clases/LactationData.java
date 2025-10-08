package com.example.babycare.Clases;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class LactationData implements Serializable {
    @SerializedName("_id")
    private String _id;
    @SerializedName("nombre")
    private String nombre;
    @SerializedName("fecha")
    private String fecha;
    @SerializedName("hora_inicio")
    private String hora_inicio;
    @SerializedName("hora_fin")
    private String hora_fin;
    @SerializedName("seno")
    private int seno;
    @SerializedName("notas")
    private String notas;

    // Getters y setters

    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora_inicio() {
        return hora_inicio;
    }

    public void setHora_inicio(String hora_inicio) {
        this.hora_inicio = hora_inicio;
    }

    public String getHora_fin() {
        return hora_fin;
    }

    public void setHora_fin(String hora_fin) {
        this.hora_fin = hora_fin;
    }

    public int getSeno() {
        return seno;
    }

    public void setSeno(int seno) {
        this.seno = seno;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }
}
