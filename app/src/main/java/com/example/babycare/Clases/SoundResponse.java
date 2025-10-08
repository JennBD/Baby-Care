package com.example.babycare.Clases;

import java.util.List;

public class SoundResponse {
    private boolean successful;
    private List<SoundItem> message;

    public boolean isSuccessful() {
        return successful;
    }

    public List<SoundItem> getMessage() {
        return message;
    }
}