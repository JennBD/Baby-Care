package com.example.babycare.Clases;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class VaccinationResponse {

    private boolean success; // Cambia 'successful' a 'success'
    private String token;
    private List<Vaccination> data; // Cambia 'message' a 'data'

    // Getters y setters
    public boolean isSuccess() {
        return success;
    }
    public void setSuccess(boolean success) { this.success = success; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public List<Vaccination> getData() { return data; } // Cambiado a getData()
    public void setData(List<Vaccination> data) { this.data = data; }
}