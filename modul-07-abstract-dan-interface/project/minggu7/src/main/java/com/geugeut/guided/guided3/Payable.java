package com.geugeut.guided.guided3;

public interface Payable {
    double getPaymentAmount();

    // Sub class nya ga wajib mengimplementasikan printReceipt
    default void printReceipt(){
        System.out.println("Struk resmi - Total : Rp" + getPaymentAmount());
    }

    static void logTransaction(String message){
        System.out.println("[AUDIT LOG] " + message);
    }
}
