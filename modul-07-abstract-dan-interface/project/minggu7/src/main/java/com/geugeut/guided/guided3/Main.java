package com.geugeut.guided.guided3;

public class Main {
    public static void main(String[] args) {
        Payable.logTransaction("Sitem pembayaran diinisialisasi.");

        Payable[] items = new Payable[2];
        items[0] = new Invoice("Ram DDR 5 16GB", 2, 200000);
        items[1] = new SalariedEmployee("Budi", 500000);

        for (Payable item : items){
            item.printReceipt();
        }

        Payable.logTransaction("Transaksi selesai diproses.");
    }
}
