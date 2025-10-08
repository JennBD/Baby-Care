package com.example.babycare.Clases;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.List;

public class BabyResponse implements Serializable{
    @SerializedName("id_bebe")
    private String id_bebe;
    @SerializedName("nombre")
    private String nombre;

    @SerializedName("apellido")
    private String apellido;
    @SerializedName("fecha_nacimiento")
    private String fecha_nacimiento;
    @SerializedName("genero")
    private int genero;
    @SerializedName("grupo_sanguineo")
    private String grupo_sanguineo;
    @SerializedName("alergias")
    private String alergias;
    @SerializedName("condiciones_medicas")
    private String condiciones_medicas;
    @SerializedName("clave_bebe")
    private String clave_bebe;

    public BabyResponse(String nombre, String apellido, String fecha_nacimiento, int genero, String grupo_sanguineo, String alergias, String condiciones_medicas, String clave_bebe) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.fecha_nacimiento = fecha_nacimiento;
        this.genero = genero;
        this.grupo_sanguineo = grupo_sanguineo;
        this.alergias = alergias;
        this.condiciones_medicas = condiciones_medicas;
        this.clave_bebe = clave_bebe;
    }

    public String getId_bebes() {
        return id_bebe;
    }

    public void setId_bebes(String id_bebes) {
        this.id_bebe = id_bebes;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(String fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }

    public int getGenero() {
        return genero;
    }

    public void setGenero(int genero) {
        this.genero = genero;
    }

    public String getGrupo_sanguineo() {
        return grupo_sanguineo;
    }

    public void setGrupo_sanguineo(String grupo_sanguineo) {
        this.grupo_sanguineo = grupo_sanguineo;
    }

    public String getAlergias() {
        return alergias;
    }

    public void setAlergias(String alergias) {
        this.alergias = alergias;
    }

    public String getCondiciones_medicas() {
        return condiciones_medicas;
    }

    public void setCondiciones_medicas(String condiciones_medicas)
    {
        this.condiciones_medicas = condiciones_medicas;
    }

    public String getClave_bebe() {
        return clave_bebe;
    }

    public void setClave_bebe(String clave_bebe) {
        this.clave_bebe = clave_bebe;
    }

}
