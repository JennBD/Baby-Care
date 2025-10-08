package com.example.babycare.Clases;

import java.util.List;

public class TemperatureData {
    private String _id;
    private List<TemperatureBaby> baby;
    private double nivel_temperatura;
    private String fecha;
    private int estado;
    private String userID;

    // Getters y setters


    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
    }

    public List<TemperatureBaby> getBaby() {
        return baby;
    }

    public void setBaby(List<TemperatureBaby> baby) {
        this.baby = baby;
    }

    public double getNivel_temperatura() {
        return nivel_temperatura;
    }

    public void setNivel_temperatura(double nivel_temperatura) {
        this.nivel_temperatura = nivel_temperatura;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }
}