package com.example.babycare.Clases;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Baby {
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
        private List<BabyResponse> bebes;

        public List<BabyResponse> getBebes() {
            return bebes;
        }

        public void setBebes(List<BabyResponse> bebes) {
            this.bebes = bebes;
        }
    }

}
