package com.geugeut.unguided;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Membuat daftar hasil eksperimen
        List<HasilEksperimen> daftarEksperimen = new ArrayList<>();

        daftarEksperimen.add(new HasilEksperimen("Logistic Regression", 0.82, 12));
        daftarEksperimen.add(new HasilEksperimen("Random Forest", 0.91, 45));
        daftarEksperimen.add(new HasilEksperimen("SVM", 0.87, 60));
        daftarEksperimen.add(new HasilEksperimen("KNN", 0.79, 5));
        daftarEksperimen.add(new HasilEksperimen("Decision Tree", 0.84, 8));

        // Menampilkan jumlah eksperimen
        System.out.println("Jumlah eksperimen: " + HasilEksperimen.getJumlahEksperimen());

        // Mengurutkan berdasarkan akurasi tertinggi
        Collections.sort(daftarEksperimen);

        System.out.println("\nSorted by akurasi");
        for (HasilEksperimen eksperimen : daftarEksperimen) {
            System.out.println(eksperimen);
        }

        // Mengurutkan berdasarkan waktu training tercepat
        Collections.sort(daftarEksperimen, new PengurutanWaktu());

        System.out.println("\nSorted by waktu training");
        for (HasilEksperimen eksperimen : daftarEksperimen) {
            System.out.println(eksperimen);
        }

        // Filtering model dengan akurasi minimal 0.85
        System.out.println("\nModel dengan akurasi minimal 0.85");

        daftarEksperimen.stream().filter(eksperimen -> eksperimen.getAkurasi() >= 0.85).forEach(eksperimen -> System.out.println(eksperimen));

        // Mencari model KNN
        System.out.println("\nPencarian model KNN");

        HasilEksperimen hasilKNN = daftarEksperimen.stream().filter(eksperimen -> eksperimen.getNamaModel().equals("KNN")).findFirst().orElse(null);

        System.out.println(hasilKNN);
    }
}