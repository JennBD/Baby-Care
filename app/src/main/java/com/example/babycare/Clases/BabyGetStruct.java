package com.example.babycare;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class BabyGetStruct {
    @SerializedName("successful")
    private boolean successful;

    @SerializedName("message")
    private List<Message> message;

    public boolean isSuccessful() {
        return successful;
    }

    public void setSuccessful(boolean successful) {
        this.successful = successful;
    }

    public List<Message> getMessage() {
        return message;
    }

    public void setMessage(List<Message> message) {
        this.message = message;
    }

    public static class Message {
        @SerializedName("bebes")
        private List<com.example.babycare.Clases.BabyResponse> bebes;

        public List<com.example.babycare.Clases.BabyResponse> getBebes() {
            return bebes;
        }

        public void setBebes(List<com.example.babycare.Clases.BabyResponse> bebes) {
            this.bebes = bebes;
        }
    }
}

