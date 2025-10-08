package com.example.babycare.Clases;

public class Vaccination {

    private String _id;
    private String edad_vacuna;
    private String fecha;
    private int lugar_inyeccion;
    private String lugar;
    private String notas;

    public Vaccination(String edad_vacuna, String fecha, int lugar_inyeccion, String lugar, String notas) {
        this.edad_vacuna = edad_vacuna;
        this.fecha = fecha;
        this.lugar_inyeccion = lugar_inyeccion;
        this.lugar = lugar;
        this.notas = notas;
    }

    // Getters y setters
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


    public String get_id() { return _id; }
    public void set_id(String _id) { this._id = _id; }
}
