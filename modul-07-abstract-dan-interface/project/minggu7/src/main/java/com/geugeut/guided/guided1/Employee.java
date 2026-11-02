package com.geugeut.guided.guided1;

public abstract class Employee {
    // Abstract belum punya peran spesifik jadi ga bisa diinstansiasi langsung

    private String name;

    public Employee(String name){
        this.name = name;
    }

    // Getter yang dipakai untuk mengakses atribut name
    public String getName(){
        return name;
    }

    // Hanya kerangka: Tidak diimplementasikan kodenya karena nanti bakal diimplementasikan di kelas turunannya
    // Setiap pegawai akan punya gaji dengan rumus dan ketentuan yang berbeda
    public abstract double earnings();
}
