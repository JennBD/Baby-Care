package com.example.babycare.Clases;

import com.google.gson.annotations.SerializedName;

public class VaccinationUpdate {


    @SerializedName("_id_vacunas")
    private String _id;


    @SerializedName("edad_vacuna")
    private String edad_vacuna;

    @SerializedName("fecha")
    private String fecha;


    @SerializedName("lugar")
    private String lugar;

    @SerializedName("notas")
    private String notas;


    @SerializedName("lugar_inyeccion")
    private int lugar_inyeccion;


    public VaccinationUpdate (String _id, String edad_vacuna, String fecha, String lugar, String notas, int lugar_inyeccion) {
        this._id = _id;
        this.edad_vacuna = edad_vacuna;
        this.fecha = fecha;
        this.lugar_inyeccion = lugar_inyeccion;
        this.lugar = lugar;
        this.notas = notas;
    }




    // Getters y setters

    public String get_id_vacunas() {
        return _id;
    }

    public void set_id_vacunas(String _id_vacunas) {
        this._id = _id_vacunas;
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