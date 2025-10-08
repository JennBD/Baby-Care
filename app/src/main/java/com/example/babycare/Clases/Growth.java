package com.example.babycare.Clases;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class Growth implements Serializable {
    @SerializedName("_id")
    private String id;

    @SerializedName("fecha")
    private String fecha;

    @SerializedName("altura")
    private float altura;

    @SerializedName("diametro_cefalico")
    private float diametroCefalico;

    @SerializedName("peso")
    private float peso;

    @SerializedName("notas")
    private String notas;

    public Growth(String id, String fecha, float altura, float diametroCefalico, float peso, String notas) {
        this.id = id;
        this.fecha = fecha;
        this.altura = altura;
        this.diametroCefalico = diametroCefalico;
        this.peso = peso;
        this.notas = notas;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public float getDiametroCefalico() {
        return diametroCefalico;
    }

    public void setDiametroCefalico(float diametroCefalico) {
        this.diametroCefalico = diametroCefalico;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }
}
