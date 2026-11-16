package com.geugeut.unguided;

public class HasilEksperimen implements Comparable<HasilEksperimen> {
    private String namaModel;
    private double akurasi;
    private int waktuTraining;

    private static int jumlahEksperimen = 0;

    public HasilEksperimen(String namaModel, double akurasi, int waktuTraining) {
        this.namaModel = namaModel;
        this.akurasi = akurasi;
        this.waktuTraining = waktuTraining;

        jumlahEksperimen++;
    }

    public String getNamaModel() {
        return this.namaModel;
    }

    public double getAkurasi() {
        return this.akurasi;
    }

    public int getWaktuTraining() {
        return this.waktuTraining;
    }

    public static int getJumlahEksperimen() {
        return jumlahEksperimen;
    }

    public String toString() {
        return "Model = " + this.namaModel + ", akurasi = " + this.akurasi + ", waktu = " + this.waktuTraining + " detik";
    }

    public int compareTo(HasilEksperimen eksperimenLain) {
        return Double.compare(eksperimenLain.akurasi, this.akurasi);
    }
}