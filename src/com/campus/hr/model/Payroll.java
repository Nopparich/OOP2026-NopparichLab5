package com.campus.hr.model;

public class Payroll {
    private Employee[] staff = new Employee[10];
    private int count = 0;

    public boolean hire(Employee e){
        if (count == staff.length) {
            return false;
        }
        staff[count] = e;
        count++;
        return true;
    }
    public int getCount(){
        return count;
    }
    public double totalPay(){
    double total = 0;
    for (int i = 0;i<count;i++) {
        total += staff[i].monthlyPay();
        }
            return  total;
    }
    public void printAll(){
        for (int i = 0; i < count; i++) {
            System.out.println(staff[i] + " : " + staff[i].monthlyPay());
        }
    }
}

