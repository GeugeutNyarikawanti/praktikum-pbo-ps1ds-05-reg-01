package com.geugeut.unguided;

public class TiketReguler extends TiketBioskop {
    private int nomorStudio;

    public TiketReguler(String judulFilm, double hargaDasar,
                        int jumlahKursi, int nomorStudio) {
        super(judulFilm, hargaDasar, jumlahKursi);
        this.nomorStudio = nomorStudio;
    }

    public double hitungTotalBayar() {
        return getHargaDasar() * getJumlahKursi();
    }

    public String getNamaTransaksi() {
        return "Tiket Reguler (Studio " + this.nomorStudio + ") - "
                + getJudulFilm() + " (" + getJumlahKursi()
                + " x Rp" + getHargaDasar() + ")";
    }
}