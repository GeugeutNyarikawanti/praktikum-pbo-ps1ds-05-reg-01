package com.geugeut.guided.guided3;

public abstract class Employee implements Payable{
    // Mengimplement Interface Payable

    private String name;

    public Employee(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public abstract double earnings();

    // Saat ada penagihan, alihkan langsung ke method earnings
    @Override
    public double getPaymentAmount(){
        return earnings();
    }
}
