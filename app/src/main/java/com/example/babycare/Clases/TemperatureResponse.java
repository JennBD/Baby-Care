package com.example.babycare.Clases;

import java.util.List;

public class TemperatureResponse {
    private boolean successful;
    private List<TemperatureData> message;

    public boolean isSuccessful() {
        return successful;
    }

    public void setSuccessful(boolean successful) {
        this.successful = successful;
    }

    public List<TemperatureData> getMessage() {
        return message;
    }

    public void setMessage(List<TemperatureData> message) {
        this.message = message;
    }
}
