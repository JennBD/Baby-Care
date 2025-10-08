package com.example.babycare.Clases;

import com.google.gson.annotations.SerializedName;

public class GrowthUpdate {
    @SerializedName("_id_crecimiento")
    private String idCrecimiento;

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

    public GrowthUpdate(String idCrecimiento, String fecha, float altura, float diametroCefalico, float peso, String notas) {
        this.idCrecimiento = idCrecimiento;
        this.fecha = fecha;
        this.altura = altura;
        this.diametroCefalico = diametroCefalico;
        this.peso = peso;
        this.notas = notas;
    }

    public String getIdCrecimiento() {
        return idCrecimiento;
    }

    public void setIdCrecimiento(String idCrecimiento) {
        this.idCrecimiento = idCrecimiento;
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
