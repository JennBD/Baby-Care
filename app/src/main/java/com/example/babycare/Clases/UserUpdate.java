package com.example.babycare.Clases;

import com.google.gson.annotations.SerializedName;

import java.lang.annotation.Annotation;
import java.util.Date;

import retrofit2.http.Field;

public class UserUpdate implements SerializedName{

    @SerializedName("_id_user")
    private String idUser; //

    @SerializedName("nombre")
    private String nombre;

    @SerializedName("apellido")
    private String apellido;

    @SerializedName("fecha_nacimiento")
    private String fecha_nacimiento;

    @SerializedName("numero_telefono")
    private String numero_telefono;

    @SerializedName("correo_electronico")
    private String correo_electronico;

    @SerializedName("contrasena")
    private String contrasena;


    @SerializedName("tipo_usuario")
    private int tipo_usuario;







    // Constructor
    public UserUpdate(String idUser, String nombre, String apellido, String fecha_nacimiento, String numero_telefono,
                String correo_electronico, String contrasena, int tipo_usuario) {
        this.idUser = idUser;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fecha_nacimiento = fecha_nacimiento;
        this.numero_telefono = numero_telefono;
        this.correo_electronico = correo_electronico;
        this.contrasena = contrasena;
        this.tipo_usuario = tipo_usuario;
    }

    // Getters y setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getFecha_nacimiento() { return fecha_nacimiento; }
    public void setFecha_nacimiento(String fecha_nacimiento) { this.fecha_nacimiento = fecha_nacimiento; }

    public String getNumero_telefono() { return numero_telefono; }
    public void setNumero_telefono(String numero_telefono) { this.numero_telefono = numero_telefono; }

    public String getCorreo_electronico() { return correo_electronico; }
    public void setCorreo_electronico(String correo_electronico) { this.correo_electronico = correo_electronico; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public int getTipo_usuario() { return tipo_usuario; }
    public void setTipo_usuario(int tipo_usuario) { this.tipo_usuario = tipo_usuario; }



    public String get_idUser() { return idUser; }
    public void set_idUser(String _id) { this.idUser = _id; }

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