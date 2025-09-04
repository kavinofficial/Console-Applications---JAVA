public class Loan {
    private String loanId;
    private String loanType;
    private String loanScheme;
    private double loanAmt;
    private double amtPaid;
    private double interest;
    private boolean loanSanctioned;
    private int yr;
    private double amountToBepaid;

    public Loan(String loanId, String loanType, String loanScheme, double loanAmt , int yr, double amtPaid, double interest) {
        this.loanType = loanType;
        this.loanId = loanId;
        this.loanScheme = loanScheme;
        this.loanAmt = loanAmt;
        this.amtPaid = amtPaid;
        this.interest = interest;
        this.yr = yr;
        this.amountToBepaid = loanAmt + (loanAmt * interest * yr)/100;
    }

    public String getLoanId() {
        return loanId;
    }
    public void setAmountToBepaid(double amnt)
    {
        amountToBepaid = amnt;
    }
    public double getAmountToBepaid()
    {
        return amountToBepaid;
    }
    public void setLoanId(String loanId) {
        this.loanId = loanId;
    }

    public boolean isLoanSanctioned() {
        return loanSanctioned;
    }

    public void setLoanSanctioned(boolean loanSanctioned) {
        this.loanSanctioned = loanSanctioned;
    }

    public double getInterest() {
        return interest;
    }

    public void setInterest(double interest) {
        this.interest = interest;
    }

    public double getAmtPaid() {
        return amtPaid;
    }

    public void setAmtPaid(double amtPaid) {
        this.amtPaid = amtPaid;
    }

    public double getLoanAmt() {
        return loanAmt;
    }

    public void setLoanAmt(double loanAmt) {
        this.loanAmt = loanAmt;
    }

    public String getLoanScheme() {
        return loanScheme;
    }

    public void setLoanScheme(String loanScheme) {
        this.loanScheme = loanScheme;
    }

    public String getLoanType() {
        return loanType;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }
}
