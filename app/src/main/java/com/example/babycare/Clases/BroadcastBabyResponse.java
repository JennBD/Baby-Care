package com.example.babycare.Clases;

import com.google.gson.annotations.SerializedName;

public class BroadcastBabyResponse {
    private String token;
    @SerializedName("successful")
    private boolean successful;

    @SerializedName("message")
    private Message message;

    public boolean isSuccessful() {
        return successful;
    }

    public void setSuccessful(boolean successful) {
        this.successful = successful;
    }

    public Message getMessage() {
        return message;
    }

    public void setMessage(Message message) {
        this.message = message;
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }


    public static class Message {
        @SerializedName("nombre_bebe")
        private String nombreBebe;

        @SerializedName("HLSurl")
        private String hlsUrl;

        public String getNombreBebe() {
            return nombreBebe;
        }

        public void setNombreBebe(String nombreBebe) {
            this.nombreBebe = nombreBebe;
        }

        public String getHlsUrl() {
            return hlsUrl;
        }

        public void setHlsUrl(String hlsUrl) {
            this.hlsUrl = hlsUrl;
        }
    }
}
