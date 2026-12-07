package com.example.seminarul_5;

import android.os.Parcel;
import android.os.Parcelable;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Produs implements Parcelable {

    public enum CategorieProdus {
        ALIMENTAR, COSMETIC, FARMACEUTIC, ELECTRONIC
    }

    private String denumire;
    private int cantitate;
    private boolean disponibil;
    private CategorieProdus categorie;
    private Date dataExpirare;

    public Produs(String denumire, int cantitate, boolean disponibil, CategorieProdus categorie, Date dataExpirare) {
        this.denumire = denumire;
        this.cantitate = cantitate;
        this.disponibil = disponibil;
        this.categorie = categorie;
        this.dataExpirare = dataExpirare;
    }

    protected Produs(Parcel in) {
        denumire = in.readString();
        cantitate = in.readInt();
        disponibil = in.readByte() != 0;
        String cat = in.readString();
        categorie = cat != null ? CategorieProdus.valueOf(cat) : CategorieProdus.ALIMENTAR;
        long time = in.readLong();
        dataExpirare = time != -1 ? new Date(time) : new Date();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(denumire);
        dest.writeInt(cantitate);
        dest.writeByte((byte) (disponibil ? 1 : 0));
        dest.writeString(categorie != null ? categorie.name() : CategorieProdus.ALIMENTAR.name());
        dest.writeLong(dataExpirare != null ? dataExpirare.getTime() : -1);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Produs> CREATOR = new Creator<Produs>() {
        @Override
        public Produs createFromParcel(Parcel in) {
            return new Produs(in);
        }

        @Override
        public Produs[] newArray(int size) {
            return new Produs[size];
        }
    };

    public String getDenumire() {
        return denumire;
    }

    public int getCantitate() {
        return cantitate;
    }

    public boolean isDisponibil() {
        return disponibil;
    }

    public CategorieProdus getCategorie() {
        return categorie;
    }

    public Date getDataExpirare() {
        return dataExpirare;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault());
        String dataStr = dataExpirare != null ? sdf.format(dataExpirare) : "";
        return "Denumire: " + denumire +
                " | Cantitate: " + cantitate +
                " | Disponibil: " + disponibil +
                " | Categorie: " + categorie +
                " | Expirare: " + dataStr;
    }
}
