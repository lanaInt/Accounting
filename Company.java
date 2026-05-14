package org.example;

import taxes.TaxSystem;

public class Company {
    String title;
    int debit;
    int credit;
    TaxSystem taxSystem;

    public Company (String title, TaxSystem taxSystem) {
        this.title = title;
        this.taxSystem = taxSystem;
    }

    public void setTaxSystem(TaxSystem taxSystem) {
        this.taxSystem = taxSystem;
    }

    public void payTaxes() {
        int SumTaxes = taxSystem.calcTaxFor(debit,credit); ;
        System.out.println("Компания " + title + " уплатила налог в размере: " + SumTaxes + " руб.");
        debit = 0;
        credit = 0;
    }
    public void shiftMoney(int amount) {
        if (amount > 0) {
            debit += amount;
        } else if (amount < 0) {
            credit += Math.abs(amount);
        }
    }
}
