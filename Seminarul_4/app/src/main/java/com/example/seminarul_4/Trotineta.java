package com.example.seminarul_4;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.Arrays;

public class Trotineta implements Parcelable {

    public enum CategorieTrotineta {
        ORAS, OFFROAD, SPORT
    }

    private String model;
    private int autonomieKm;
    private boolean estePliabila;
    private String tipFrana;
    private CategorieTrotineta categorie;
    private float rating;
    private String[] dotari;

    public Trotineta(String model, int autonomieKm, boolean estePliabila,
                     String tipFrana, CategorieTrotineta categorie,
                     float rating, String[] dotari) {
        this.model = model;
        this.autonomieKm = autonomieKm;
        this.estePliabila = estePliabila;
        this.tipFrana = tipFrana;
        this.categorie = categorie;
        this.rating = rating;
        this.dotari = dotari;
    }

    protected Trotineta(Parcel in) {
        model = in.readString();
        autonomieKm = in.readInt();
        estePliabila = in.readByte() != 0;
        tipFrana = in.readString();
        String categorieStr = in.readString();
        categorie = categorieStr != null ? CategorieTrotineta.valueOf(categorieStr) : CategorieTrotineta.ORAS;
        rating = in.readFloat();
        dotari = in.createStringArray();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(model);
        dest.writeInt(autonomieKm);
        dest.writeByte((byte) (estePliabila ? 1 : 0));
        dest.writeString(tipFrana);
        dest.writeString(categorie != null ? categorie.name() : CategorieTrotineta.ORAS.name());
        dest.writeFloat(rating);
        dest.writeStringArray(dotari);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Trotineta> CREATOR = new Creator<Trotineta>() {
        @Override
        public Trotineta createFromParcel(Parcel in) {
            return new Trotineta(in);
        }

        @Override
        public Trotineta[] newArray(int size) {
            return new Trotineta[size];
        }
    };

    public String getModel() {
        return model;
    }

    public int getAutonomieKm() {
        return autonomieKm;
    }

    public boolean isEstePliabila() {
        return estePliabila;
    }

    public String getTipFrana() {
        return tipFrana;
    }

    public CategorieTrotineta getCategorie() {
        return categorie;
    }

    public float getRating() {
        return rating;
    }

    public String[] getDotari() {
        return dotari;
    }

    @Override
    public String toString() {
        return "Model: " + model +
                "\nAutonomie: " + autonomieKm + " km" +
                "\nPliabila: " + estePliabila +
                "\nFrana: " + tipFrana +
                "\nCategorie: " + categorie +
                "\nRating: " + rating +
                "\nDotari: " + Arrays.toString(dotari);
    }
}
