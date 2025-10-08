package com.example.babycare.Clases;


import java.util.List;

public class CaregiverResponse {
    private boolean successful;
    private Message message;

    // Getters y Setters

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

    // Clase interna Message
    public static class Message {
        private String id_bebe;

        public String getId_bebe() {
            return id_bebe;
        }

        public void setId_bebe(String id_bebe) {
            this.id_bebe = id_bebe;
        }
    }
}
