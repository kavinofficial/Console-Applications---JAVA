public class Income {
    private String incomeId;
    private double incomeAmt;
    public Income(String incomeId , double incomeAmt)
    {
        this.incomeId = incomeId;
        this.incomeAmt = incomeAmt;
    }

    public String getIncomeId() {
        return incomeId;
    }

    public void setIncomeId(String incomeId) {
        this.incomeId = incomeId;
    }

    public double getIncomeAmt() {
        return incomeAmt;
    }

    public void setIncomeAmt(double incomeAmt) {
        this.incomeAmt = incomeAmt;
    }
}
