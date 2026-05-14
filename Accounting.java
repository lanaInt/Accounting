package org.example;

import taxes.Income;
import taxes.IncomeWithoutExpenses;
import taxes.TaxSystem  ;

public class Accounting {
    public static void main(String[] args) {
        TaxSystem taxes = new Income();
        int[] accountOperations = {1000,600,-500,300,-400};

        Company company = new Company("Ромашка", taxes);
        for (int amount : accountOperations) {
            company.shiftMoney(amount);
        }
        company.payTaxes();
        TaxSystem taxes2 = new IncomeWithoutExpenses();
        Company company2 = new Company("Пион", taxes2);
        for (int amount : accountOperations) {
            company2.shiftMoney(amount);
        }
        company2.payTaxes();

    }
}
