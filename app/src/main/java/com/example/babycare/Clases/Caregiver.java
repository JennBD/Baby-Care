package com.example.babycare.Clases;

import com.google.gson.annotations.SerializedName;

import java.lang.annotation.Annotation;
import java.util.Date;

import retrofit2.http.Field;

public class Caregiver implements SerializedName{

    @SerializedName("_id")
    private String _id; // Cambiado a _id

    @SerializedName("correo_electronico")
    private String correo_electronico;

    @SerializedName("clave_bebe")
    private String contrasena;



    // Constructor
    public Caregiver(String correo_electronico, String contrasena) {

        this.correo_electronico = correo_electronico;
        this.contrasena = contrasena;

    }

    // Getters y setters

    public String getCorreo_electronico() { return correo_electronico; }
    public void setCorreo_electronico(String correo_electronico) { this.correo_electronico = correo_electronico; }

    public String getClave_bebe() { return contrasena; }
    public void setClave_bebe(String contrasena) { this.contrasena = contrasena; }


    public String get_id() { return _id; }
    public void set_id(String _id) { this._id = _id; }

    @Override
    public String value() {
        return null;
    }

    @Override
    public String[] alternate() {
        return new String[0];
    }

    @Override
    public Class<? extends Annotation> annotationType() {
        return null;
    }
}