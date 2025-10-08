package com.example.babycare.Clases;

import java.util.List;

public class LactationResponse {
    private boolean success;
    private List<LactationData> data;

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public List<LactationData> getData() {
        return data;
    }

    public void setData(List<LactationData> data) {
        this.data = data;
    }
}
