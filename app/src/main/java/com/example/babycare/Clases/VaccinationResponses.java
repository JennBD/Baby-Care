package com.example.babycare.Clases;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class VaccinationResponses {

    @SerializedName("success")
    private boolean success; // Cambia 'successful' a 'success'

    @SerializedName("token")
    private String token;

    @SerializedName("data")
    private List<VaccinationUpdate> data; // Cambia 'message' a 'data' y usa 'VaccinationUpdate'

    // Getters y setters
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public List<VaccinationUpdate> getData() {
        return data; // Cambiado a getData() que ahora devuelve una lista de VaccinationUpdate
    }

    public void setData(List<VaccinationUpdate> data) {
        this.data = data;
    }
}