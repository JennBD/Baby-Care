package com.example.babycare.Clases;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class LactationUpdate implements Serializable {
    @SerializedName("_id_lactancia")
    private String _id_lactancia;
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

    public LactationUpdate( String _id_lactancia, String nombre, String fecha, String hora_inicio, String hora_fin, int seno, String notas) {
        this._id_lactancia = _id_lactancia;;
        this.nombre = nombre;
        this.fecha = fecha;
        this.hora_inicio = hora_inicio;
        this.hora_fin = hora_fin;
        this.seno = seno;
        this.notas = notas;
    }
    // Getters y setters

    public String get_id_lactancia() {
        return _id_lactancia;
    }

    public void set_id(String _id_lactancia) {
        this._id_lactancia = _id_lactancia;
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
