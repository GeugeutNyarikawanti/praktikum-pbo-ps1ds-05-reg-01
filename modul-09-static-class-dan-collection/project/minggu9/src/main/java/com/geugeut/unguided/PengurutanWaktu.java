package com.geugeut.unguided;

import java.util.Comparator;

public class PengurutanWaktu implements Comparator<HasilEksperimen> {

    public int compare(HasilEksperimen eksperimen1, HasilEksperimen eksperimen2) {
        return Integer.compare(eksperimen1.getWaktuTraining(), eksperimen2.getWaktuTraining());
    }
}