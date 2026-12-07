package com.example.seminarul_9;

import com.google.gson.annotations.SerializedName;

public class Motocicleta {

    @SerializedName("model")
    private String model;

    @SerializedName("an")
    private int an;

    @SerializedName("asigurata")
    private boolean asigurata;

    public Motocicleta() {
    }

    public Motocicleta(String model, int an, boolean asigurata) {
        this.model = model;
        this.an = an;
        this.asigurata = asigurata;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getAn() {
        return an;
    }

    public void setAn(int an) {
        this.an = an;
    }

    public boolean isAsigurata() {
        return asigurata;
    }

    public void setAsigurata(boolean asigurata) {
        this.asigurata = asigurata;
    }

    @Override
    public String toString() {
        return "Model: " + model + " | An: " + an + " | Asigurata: " + asigurata;
    }
}
