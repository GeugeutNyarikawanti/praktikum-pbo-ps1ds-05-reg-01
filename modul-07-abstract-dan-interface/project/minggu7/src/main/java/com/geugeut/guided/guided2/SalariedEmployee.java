package com.geugeut.guided.guided2;

public class SalariedEmployee extends Employee {
    private double weeklySalary;

    public SalariedEmployee(String name, double weeklySalary){
        super(name);
        this.weeklySalary = weeklySalary;
    }

    // Mengimplementasikan method yang ada di abstract dgn override
    @Override
    public double earnings(){
        // Isi kode (milik sub class SalariedEmployee) untuk method earnings yang ada di kelas abstract Employee
        return weeklySalary;
    }
}
