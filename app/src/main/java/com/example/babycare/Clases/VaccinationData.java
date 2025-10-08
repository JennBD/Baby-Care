package com.example.babycare.Clases;

import com.google.gson.annotations.SerializedName;

public class VaccinationData{

    @SerializedName("_id")
    private String id;

    @SerializedName("edad_vacuna")
    private String edad_vacuna;

    @SerializedName("fecha")
    private String fecha;

    @SerializedName("lugar_inyeccion")
    private int lugar_inyeccion;

    @SerializedName("lugar")
    private String lugar;

    @SerializedName("notas")
    private String notas;



    public VaccinationData(String id, String edad_vacuna, String fecha, int lugar_inyeccion, String lugar, String notas) {
        this.id = id;
        this.edad_vacuna = edad_vacuna;
        this.fecha = fecha;
        this.lugar_inyeccion = lugar_inyeccion;
        this.lugar = lugar;
        this.notas = notas;
    }

    // Getters y setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }


    public String getEdad_vacuna() {
        return edad_vacuna;
    }

    public void setEdad_vacuna(String edad_vacuna) {
        this.edad_vacuna = edad_vacuna;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getLugar_inyeccion() {
        return lugar_inyeccion;
    }

    public void setLugar_inyeccion(int lugar_inyeccion) {
        this.lugar_inyeccion = lugar_inyeccion;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }
}