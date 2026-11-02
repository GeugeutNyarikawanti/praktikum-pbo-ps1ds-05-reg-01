package com.geugeut.unguided;

public class PaketSnack implements ItemTransaksi {
    private String namaPaket;
    private int jumlahPorsi;
    private double hargaPerPorsi;

    public PaketSnack(String namaPaket, int jumlahPorsi,
                      double hargaPerPorsi) {
        this.namaPaket = namaPaket;
        this.jumlahPorsi = jumlahPorsi;
        this.hargaPerPorsi = hargaPerPorsi;
    }

    public double getNominalBayar() {
        return this.jumlahPorsi * this.hargaPerPorsi;
    }

    public String getNamaTransaksi() {
        return "F&B Snack: " + this.namaPaket + " ("
                + this.jumlahPorsi + " x Rp"
                + this.hargaPerPorsi + ")";
    }
}