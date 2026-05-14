package taxes;

public class IncomeWithoutExpenses extends TaxSystem{
    @Override
    public int calcTaxFor(int debit, int credit) {
        int SumTaxes;
        if (debit - credit > 0) {
            SumTaxes = (debit - credit) * 15 /100;
        } else {
            SumTaxes = 0;
        }
        return SumTaxes;
    }
}
