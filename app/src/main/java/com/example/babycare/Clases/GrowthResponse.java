package com.example.babycare.Clases;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class GrowthResponse implements Serializable {
    @SerializedName("success")
    private boolean success;

    @SerializedName("data")
    private List<Growth> data;

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public List<Growth> getData() {
        return data;
    }

    public void setData(List<Growth> data) {
        this.data = data;
    }
}
